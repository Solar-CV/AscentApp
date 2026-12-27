#!/usr/bin/env python3
"""生成 README 里的两条真实素材带：山峰地形图、3D 徽章。

peaks.png   1600×430   四座山的地形图 + 名称 / 海拔 / 画法（relief 或 contour）
badges.png  1600×1000  按 App 定义顺序排列全套 40 枚徽章，透明背景

素材直接取自 App 自己的 drawable-nodpi / assets，不另画。
用法：python3 tools/readme/build_strips.py [--badges-only]，需 Pillow 与 Chrome。
"""
import re
import sys
import tempfile
from pathlib import Path

from PIL import Image, ImageDraw, ImageFont

from build_hero import shoot

ROOT = Path(__file__).resolve().parents[2]
RES = ROOT / "app/src/main/res/drawable-nodpi"
OUT = ROOT / "assets/readme"

INK = (13, 22, 34)
MUTE = (122, 138, 155)
LINE = (232, 238, 244)
BG = (251, 252, 254)

PEAKS = [
    ("k2", "K2", "8,611 M", "RELIEF"),
    ("matterhorn", "Matterhorn", "4,478 M", "RELIEF"),
    ("denali", "Denali", "6,190 M", "CONTOUR"),
    ("kilimanjaro", "Kilimanjaro", "5,895 M", "CONTOUR"),
]

DEFINITIONS = ROOT / "app/src/main/java/com/ascent/climb/data/Achievements.kt"


def font(size: int, bold: bool = False) -> ImageFont.FreeTypeFont:
    return ImageFont.truetype("/System/Library/Fonts/HelveticaNeue.ttc", size,
                              index=1 if bold else 0)


def tracked(draw: ImageDraw.ImageDraw, xy, text, fnt, fill, tracking=0.0, anchor_right=None):
    """逐字绘制以支持字距（PIL 没有 letter-spacing）。"""
    widths = [draw.textlength(ch, font=fnt) for ch in text]
    total = sum(widths) + tracking * (len(text) - 1)
    x = (anchor_right - total) if anchor_right is not None else xy[0]
    for ch, w in zip(text, widths):
        draw.text((x, xy[1]), ch, font=fnt, fill=fill)
        x += w + tracking
    return total


def peaks_strip(dst: Path) -> None:
    W, H = 1600, 430
    cell = W // len(PEAKS)
    img = Image.new("RGB", (W, H), BG)
    d = ImageDraw.Draw(img)

    for i, (key, name, alt, kind) in enumerate(PEAKS):
        x0 = i * cell
        if i:
            d.line([(x0, 40), (x0, H - 40)], fill=LINE, width=1)

        m = Image.open(RES / f"mtn_{key}.webp").convert("RGBA")
        m = m.crop(m.getbbox())
        box_w, box_h = cell - 96, 240
        m.thumbnail((box_w, box_h), Image.LANCZOS)
        img.paste(m, (x0 + (cell - m.width) // 2, 40 + (box_h - m.height) // 2), m)

        tracked(d, (x0 + 48, 322), name, font(26, True), INK, tracking=0.2)
        tracked(d, (x0 + 48, 360), alt, font(15), MUTE, tracking=2.2)
        tracked(d, (0, 362), kind, font(12), (150, 168, 186), tracking=2.4,
                anchor_right=x0 + cell - 48)

    img.save(dst, optimize=True)


def badges_strip(dst: Path) -> None:
    ids = re.findall(r'Achievement\(\s*"([a-z0-9_]+)"', DEFINITIONS.read_text(encoding="utf-8"))
    if not ids or len(ids) != len(set(ids)):
        raise ValueError("Check achievement IDs in Achievements.kt")
    paths = [RES / f"badge_{key}.webp" for key in ids]
    for path in paths:
        if not path.is_file():
            raise FileNotFoundError(path)
    with tempfile.TemporaryDirectory(prefix="ascent-badges-") as tmp:
        html = Path(tmp) / "badges.html"
        html.write_text(
            """<!doctype html><meta charset="utf-8">
            <style>
            body { display:grid; grid-template-columns:repeat(8, 200px);
                   grid-auto-rows:200px; margin:0; place-items:center }
            img { display:block; width:186px; height:186px; object-fit:contain;
                  filter:drop-shadow(0 5px 4px #071c3328) }
            </style>""" + "".join(f'<img src="{path.as_uri()}">' for path in paths),
            encoding="utf-8",
        )
        shoot(html, dst, width=1600, height=200 * ((len(ids) + 7) // 8), scale=1)


def main() -> None:
    OUT.mkdir(parents=True, exist_ok=True)
    strips = [("badges.png", badges_strip)]
    if "--badges-only" not in sys.argv:
        strips.append(("peaks.png", peaks_strip))
    for name, fn in strips:
        p = OUT / name
        fn(p)
        print(f"wrote {p.relative_to(ROOT)} ({p.stat().st_size / 1024:.0f} KB)")


if __name__ == "__main__":
    main()
