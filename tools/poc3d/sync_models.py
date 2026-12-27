#!/usr/bin/env python3
"""同步 Alpenglow 的 GLB 和透明缩略图，保留原珠峰 full_route 及其图标。

默认源为 ~/DSH-workzone/Model/Alpenglow。可用 --model-dir 指定另一份模型库。
--only first_steps,trail_camp 只处理指定资源。--check 检查差异，不写入工程。
对于旧模型的非透明棚拍图，仍支持原来的背景识别流程。
"""
import argparse
import re
import shutil
import sys
import tempfile
from collections import deque
from pathlib import Path

import numpy as np
from PIL import Image, ImageFilter

sys.path.insert(0, str(Path(__file__).resolve().parent))
from bake_emissive import bake  # noqa: E402  （自发光烘焙并入同步，两个脚本不会走散）

MODEL_DIR = Path.home() / "DSH-workzone" / "Model" / "Alpenglow"
MAIN = Path(__file__).resolve().parents[2] / "app" / "src" / "main"
ASSETS = MAIN / "assets" / "badges"
ICONS = MAIN / "res" / "drawable-nodpi"
ICON_SIZE = 256
BG_TOLERANCE = 26
PRESERVED = {"full_route"}  # 原珠峰 DTM 与灰底斜视图不参与浮雕同步。

# 目录名去掉 _vN 后仍与成就 id 不一致的
ALIAS = {
    "first_step": "first_steps",
    "crampon_graduation": "crampon_ready",
    "ascent_badge_self_arrest": "self_arrest",
}


def achievement_id(badge_id: str) -> str:
    base = re.sub(r"_v[0-9]+$", "", badge_id)
    return ALIAS.get(base, base)


def knockout(src: Path, dst: Path, tol: int = BG_TOLERANCE) -> tuple[int, int]:
    """把纯色背景抠成透明，裁到内容框后居中放到方形画布上。

    背景色不写死成黑：取四角像素的中位数为参考（徽章是纯黑棚拍），再把「与参考色的通道差 ≤ 容差」判为背景。

    做法：缩到 1/4 后从画布边缘做四邻域 flood fill，只吃掉与边缘连通的背景色，
    徽章内部的深色区域不会被打孔；再把蒙版放大回去，边缘羽化一点点。

    第二轮处理「被边框围住的背景」：卡扣（safety_first）的中心孔、冲孔卡片
    （runs_20）的通孔，与画布外背景同色但被包住，第一轮够不到。判据是
    **整块均匀**（标准差 ≤ 2、与角点背景均值差 ≤ 3）——设计里的深色区域
    总有渐变或噪点，标准差不达标，不会被误挖。
    """
    with Image.open(src) as render:
        if "A" in render.getbands() and render.getextrema()[-1][0] == 0:
            # 新模型由 Cycles 直接输出透明底，保留镂空和抗锯齿边缘。
            return write_icon(render.convert("RGBA"), dst, src)
        im = render.convert("RGB")
    w, h = im.size
    small = im.resize((w // 4, h // 4), Image.LANCZOS)
    arr = np.asarray(small, dtype=np.uint8)
    corner = np.array([arr[2, 2], arr[2, -3], arr[-3, 2], arr[-3, -3]], dtype=np.int16)
    bg0 = np.median(corner, axis=0)
    dist = np.abs(arr.astype(np.int16) - bg0).max(axis=2)
    dark = dist <= tol
    sw, sh = small.size

    seen = np.zeros((sh, sw), dtype=bool)
    queue = deque()
    for x in range(sw):
        queue.append((x, 0)); queue.append((x, sh - 1))
    for y in range(sh):
        queue.append((0, y)); queue.append((sw - 1, y))
    while queue:
        x, y = queue.popleft()
        if seen[y, x] or not dark[y, x]:
            continue
        seen[y, x] = True
        if x + 1 < sw: queue.append((x + 1, y))
        if x: queue.append((x - 1, y))
        if y + 1 < sh: queue.append((x, y + 1))
        if y: queue.append((x, y - 1))

    bg = bg0
    near = dist <= 6
    visited = np.zeros((sh, sw), dtype=bool)
    for y0 in range(sh):
        for x0 in range(sw):
            if seen[y0, x0] or visited[y0, x0] or not near[y0, x0]:
                continue
            comp = []
            stack = [(x0, y0)]
            visited[y0, x0] = True
            while stack:
                x, y = stack.pop()
                comp.append((x, y))
                for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                    nx, ny = x + dx, y + dy
                    if 0 <= nx < sw and 0 <= ny < sh and not visited[ny, nx] and near[ny, nx]:
                        visited[ny, nx] = True
                        stack.append((nx, ny))
            # 太小的多半是描线之间的缝，不动它
            if len(comp) < 60:
                continue
            pix = np.array([arr[y, x] for x, y in comp], dtype=np.int16)
            if pix.std(axis=0).max() <= 2.0 and np.abs(pix.mean(axis=0) - bg).max() <= 3.0:
                for x, y in comp:
                    seen[y, x] = True

    mask = Image.fromarray(np.where(seen, 0, 255).astype(np.uint8), "L").resize((w, h), Image.LANCZOS)
    mask = mask.filter(ImageFilter.MaxFilter(3)).filter(ImageFilter.GaussianBlur(0.9))

    out = im.convert("RGBA")
    out.putalpha(mask)
    return write_icon(out, dst, src)


def write_icon(out: Image.Image, dst: Path, src: Path) -> tuple[int, int]:
    bbox = out.getbbox()
    if not bbox:
        raise SystemExit(f"空图：{src}")
    out = out.crop(bbox)

    size = ICON_SIZE
    content = int(size * 0.92)
    cw, ch = out.size
    scale = content / max(cw, ch)
    out = out.resize((max(1, round(cw * scale)), max(1, round(ch * scale))), Image.LANCZOS)
    canvas = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    canvas.alpha_composite(out, ((size - out.width) // 2, (size - out.height) // 2))
    canvas.save(dst, "WEBP", quality=95, method=6)
    return out.size


def collect(directory: Path) -> dict[str, Path]:
    """选最高版本号，复制文件和 git checkout 后不受时间戳影响。"""
    by_id: dict[str, tuple[int, Path]] = {}
    for folder in sorted(directory.iterdir()):
        version = re.fullmatch(r"[a-z0-9_]+_v([0-9]+)", folder.name)
        if not folder.is_dir() or not version:
            continue
        aid = achievement_id(folder.name)
        if aid in PRESERVED:
            continue
        files = list(folder.glob("*.glb"))
        if len(files) != 1:
            raise SystemExit(f"{folder} 应有且仅有一个 GLB")
        key = int(version[1])
        if aid not in by_id or key > by_id[aid][0]:
            by_id[aid] = (key, files[0])
    return {aid: path for aid, (_, path) in by_id.items()}


def changed(src: Path, dst: Path) -> bool:
    return not dst.is_file() or src.read_bytes() != dst.read_bytes()


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--model-dir", type=Path, default=MODEL_DIR)
    parser.add_argument("--only", help="逗号分隔的成就 ID")
    parser.add_argument("--check", action="store_true", help="只核对，有差异时退出码为 1")
    parser.add_argument("--force", action="store_true", help="也重新写入内容相同的图标")
    args = parser.parse_args()
    if not args.model_dir.is_dir():
        parser.error(f"未找到模型库 {args.model_dir}，请用 --model-dir 指定")
    models = collect(args.model_dir)
    definitions = (MAIN / "java/com/ascent/climb/data/Achievements.kt").read_text(encoding="utf-8")
    ids = set(re.findall(r'Achievement\(\s*"([a-z0-9_]+)"', definitions))
    requested = {s.strip() for s in args.only.split(",")} if args.only else ids
    if not ids or requested - ids:
        parser.error(f"检查成就 ID 失败 {sorted(requested - ids)}")
    wanted = requested - PRESERVED
    if missing := wanted - models.keys():
        parser.error(f"缺少模型 {sorted(missing)}，同步部分资源请使用 --only")
    if requested & PRESERVED:
        print("保留原珠峰 full_route.glb 和 badge_full_route.webp")
    # 整批先校验、转换，源资产不完整时不写入一半。
    changes = []
    with tempfile.TemporaryDirectory() as temp:
        work = Path(temp)
        for aid in sorted(wanted):
            glb = models[aid]
            render = glb.parent / "renders" / "top.png"
            if not render.is_file():
                parser.error(f"{aid} 缺少 {render}")
            model = work / f"{aid}.glb"
            icon = work / f"badge_{aid}.webp"
            shutil.copyfile(glb, model)
            bake(model)
            knockout(render, icon)
            for src, dst in ((model, ASSETS / model.name), (icon, ICONS / icon.name)):
                if changed(src, dst) or (src == icon and args.force and not args.check):
                    changes.append((src, dst))
        for src, dst in changes:
            print(("差异 " if args.check else "更新 ") + dst.name)
            if not args.check:
                dst.parent.mkdir(parents=True, exist_ok=True)
                shutil.copyfile(src, dst)
        print(f"核对 {len(wanted)} 枚浮雕，{len(changes)} 个文件有变化")
    return int(args.check and bool(changes))


if __name__ == "__main__":
    sys.exit(main())
