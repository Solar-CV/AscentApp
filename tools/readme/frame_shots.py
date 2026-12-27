#!/usr/bin/env python3
"""将正式包的原生截图排入 README 展示框，图片内容和比例保持原样。

    python3 tools/readme/frame_shots.py <原始目录>

默认生成四张首页配图。也可在目录后指定文件名，如 badge-wall badge-front badge-back。
需要 Chrome 和 Pillow。输出至 assets/readme/screen-<name>.png。
"""
import argparse
import tempfile
from pathlib import Path

from PIL import Image

from build_hero import shoot

ROOT = Path(__file__).resolve().parents[2]
OUT = ROOT / "assets/readme"
PAD = 24
NAMES = ["path", "quiz", "handbook", "training"]


def frame(src: Path, dst: Path) -> None:
    with Image.open(src) as image:
        w, h = image.size
    with tempfile.TemporaryDirectory(prefix="ascent-screen-") as tmp:
        html = Path(tmp) / "frame.html"
        html.write_text(
            f"""<!doctype html><meta charset="utf-8"><style>
            body {{ margin:{PAD}px }}
            img {{ display:block; width:{w}px; height:{h}px; border-radius:46px;
                outline:2px solid #ced9e5be; outline-offset:-2px;
                box-shadow:0 8px 15px #18344b21, 0 2px 5px #18344b12 }}
            </style><img src="{src.resolve().as_uri()}">""",
            encoding="utf-8",
        )
        shoot(html, dst, width=w + 2 * PAD, height=h + 2 * PAD, scale=1)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("folder", type=Path)
    parser.add_argument("names", nargs="*", default=NAMES)
    args = parser.parse_args()
    OUT.mkdir(parents=True, exist_ok=True)
    for name in args.names:
        if not name.replace("-", "").isalnum():
            parser.error(f"invalid screenshot name: {name}")
        src = args.folder / f"{name}.png"
        if not src.is_file():
            parser.error(f"missing {src}")
        target = OUT / f"screen-{name}.png"
        frame(src, target)
        print(f"wrote {target.relative_to(ROOT)} ({target.stat().st_size / 1024:.0f} KB)")


if __name__ == "__main__":
    main()
