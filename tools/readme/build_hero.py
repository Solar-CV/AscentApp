#!/usr/bin/env python3
"""生成 README 顶部横幅（1600×620，1.5x 截图 → 2400×930 PNG）。

两套构图，用 --mode 选：
  badge        右侧展示三枚 Alpenglow 徽章，用模型库的斜视图或 App 自带的缩略图
  typographic  不放图，纯排版 + 等高线底纹，居中

风格：Premium Alpine / Outdoor Technology —— 冷灰白底、留白、细线、等宽数字。

用法：python3 tools/readme/build_hero.py [--mode badge|typographic]
依赖：Chrome（headless 截图）。ASCENT_MODEL_DIR 可指向 Alpenglow 模型库。
"""
import os
import shutil
import subprocess
import sys
import tempfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
RES = ROOT / "app/src/main/res/drawable-nodpi"
CONTOUR = RES / "mtn_haba.webp"
MODELS = Path(os.getenv("ASCENT_MODEL_DIR", Path.home() / "DSH-workzone/Model/Alpenglow"))
MEDALS = ("first_steps", "streak_30", "trail_camp")
OUT = ROOT / "assets/readme"
CHROME = os.environ.get("CHROME", "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome")

W, H = 1600, 620
SCALE = 1.5

LIGHT = dict(
    bg_top="#FCFDFC", bg_bot="#E1EFF2",
    ink="#102D37", sub="#315764", mute="#496873", accent="#007AB6",
    rule="#C0D5D9", contour_op=0.065, contour_tint="multiply",
)
DARK = dict(
    bg_top="#102C38", bg_bot="#0A1A28",
    ink="#F4FBFC", sub="#CEE0E6", mute="#B4CBD4", accent="#70D7F3",
    rule="#345461", contour_op=0.125, contour_tint="screen",
)

STATS = [("91", "LESSONS"), ("1,563", "QUESTIONS"), ("88", "PEAKS"), ("40", "BADGES")]

FONT = '"Helvetica Neue",Helvetica,Arial,sans-serif'


def medal(key: str) -> str:
    """Prefer a camera render for the cover. A plain checkout works with WebP too."""
    renders = MODELS.glob(f"{key}_v[0-9]*/renders/hero.png")
    shot = max(renders, key=lambda f: int(f.parents[1].name.rsplit("_v", 1)[1]), default=None)
    return (shot or RES / f"badge_{key}.webp").resolve().as_uri()


def page_badge(t: dict, contour: Path) -> str:
    stats = "".join(
        f'<div><b>{value}</b><span>{label}</span></div>'
        for value, label in STATS
    )
    art = "".join(f'<img class="medal m{i}" src="{medal(k)}">' for i, k in enumerate(MEDALS))
    return f"""<!doctype html><meta charset="utf-8">
<style>
* {{box-sizing:border-box}}
body {{margin:0;position:relative;overflow:hidden;width:{W}px;height:{H}px;
       font-family:{FONT};color:{t["ink"]};
       background:linear-gradient(112deg,{t["bg_top"]} 16%,{t["bg_bot"]} 76%)}}
.terrain {{position:absolute;right:-246px;top:-348px;width:1910px;height:1260px;object-fit:cover;
       opacity:{t["contour_op"]};mix-blend-mode:{t["contour_tint"]};
       mask-image:linear-gradient(90deg,transparent 3%,#000 49%)}}
main {{position:absolute;left:90px;top:119px}}
header {{display:flex;gap:22px;align-items:center;font-weight:650;letter-spacing:4.1px;
        color:{t["sub"]};font-size:20px}}
h1 {{font-size:111px;line-height:1.06;letter-spacing:-5.1px;margin:25px 0 13px;font-weight:780}}
p {{font-size:32px;line-height:1.25;color:{t["sub"]};margin:0;letter-spacing:.15px}}
footer {{display:flex;gap:62px;align-items:center;border-top:1.5px solid {t["rule"]};
        margin-top:51px;padding-top:23px;width:650px}}
footer b {{display:block;line-height:1.1;font-size:42px;font-weight:680;letter-spacing:-1.1px;
        font-variant-numeric:tabular-nums}}
footer span {{display:block;letter-spacing:2.1px;font-size:16px;font-weight:550;margin-top:8px;color:{t["mute"]}}}
.medal {{position:absolute;object-fit:contain;filter:drop-shadow(0 21px 18px #01193433) drop-shadow(0 4px 4px #051F3322)}}
.m0 {{left:766px;top:61px;width:507px;transform:rotate(-8deg);z-index:2}}
.m1 {{left:1206px;top:8px;width:338px;transform:rotate(10deg);z-index:1}}
.m2 {{left:1212px;top:310px;width:285px;transform:rotate(13deg);z-index:3}}
</style><body>
<img class="terrain" src="{contour.as_uri()}">
<main><header><svg width="52" height="49" viewBox="0 0 44 42" fill="none">
<path d="M20 19V3" stroke="#DE9522" stroke-width="2.4" stroke-linecap="round"/>
<path d="M21 3 35 7 21 11Z" fill="#FFB327"/><path d="M1 38 20 9 40 38Z" fill="#1F98FB"/>
<path d="M20 9V38H40Z" fill="#0565C3"/><path d="M20 9 11.7 22 20 18 29 22Z" fill="white"/>
</svg> MOUNTAINEERING &amp; TREKKING</header>
<h1>AscentRoam</h1>
<p>From the trailhead to 8,000 metres.</p>
<footer>{stats}</footer></main>{art}</body>"""


def page_typo(t: dict, contour: Path) -> str:
    stats = "".join(
        f'<div class="stat"><div class="num" style="color:{t["ink"]}">{n}</div>'
        f'<div class="lab" style="color:{t["mute"]}">{lab}</div></div>'
        for n, lab in STATS
    )
    return f"""<!DOCTYPE html>
<html><head><meta charset="utf-8"><style>
  html,body{{margin:0;padding:0;width:{W}px;height:{H}px;overflow:hidden;}}
  .wrap{{position:relative;width:{W}px;height:{H}px;
        background:linear-gradient(180deg,{t["bg_top"]} 0%,{t["bg_bot"]} 100%);}}
  .contour{{position:absolute;left:-260px;top:-300px;width:2100px;
           opacity:{t["contour_op"] * 1.15:.3f};mix-blend-mode:{t["contour_tint"]};}}
  .c{{position:absolute;left:0;width:{W}px;text-align:center;font-family:{FONT};}}
  .kicker{{top:158px;font-size:16px;letter-spacing:7px;font-weight:500;color:{t["mute"]};}}
  .mark{{top:206px;font-size:92px;line-height:1;letter-spacing:8px;font-weight:700;color:{t["ink"]};}}
  .tag{{top:326px;font-size:28px;letter-spacing:0.6px;font-weight:400;color:{t["sub"]};}}
  .stats{{position:absolute;left:0;top:424px;width:{W}px;text-align:center;font-family:{FONT};
         font-size:0;}}
  .stat{{display:inline-block;width:190px;vertical-align:top;}}
  .num{{font-size:38px;line-height:44px;letter-spacing:0.5px;font-weight:700;
       font-variant-numeric:tabular-nums;}}
  .lab{{font-size:13px;letter-spacing:3.2px;font-weight:500;margin-top:6px;}}
</style></head><body><div class="wrap">
  <img class="contour" src="{contour.as_uri()}">
  <div class="c kicker">HIGH-ALTITUDE TRAINING · ANDROID</div>
  <div class="c mark">ASCENTROAM</div>
  <div class="c tag">From your first crampon to 8,000 metres.</div>
  <div class="stats">{stats}</div>
</div></body></html>
"""


def shoot(html: Path, out: Path, width: int = W, height: int = H, scale: float = SCALE) -> None:
    profile = html.parent / ("chrome-" + out.stem)
    subprocess.run(
        [CHROME, "--headless=new", "--disable-background-networking", "--disable-gpu", "--hide-scrollbars",
         "--allow-file-access-from-files", "--virtual-time-budget=1500",
         f"--force-device-scale-factor={scale}", f"--user-data-dir={profile}",
         f"--window-size={width},{height}", "--default-background-color=00000000", f"--screenshot={out}", html.as_uri()],
        check=True, capture_output=True,
    )


def main() -> None:
    mode = "badge"
    if "--mode" in sys.argv:
        mode = sys.argv[sys.argv.index("--mode") + 1]
    if mode not in ("badge", "typographic"):
        raise SystemExit("mode must be badge or typographic")

    OUT.mkdir(parents=True, exist_ok=True)
    tmp = Path(tempfile.mkdtemp(prefix="ascent-hero-"))
    try:
        for name, theme in (("hero", LIGHT), ("hero-dark", DARK)):
            html = tmp / f"{name}.html"
            html.write_text(
                page_badge(theme, CONTOUR) if mode == "badge"
                else page_typo(theme, CONTOUR),
                encoding="utf-8")
            shot = tmp / f"{name}.png"
            shoot(html, shot)
            final = OUT / f"{name}.png"
            shutil.copyfile(shot, final)
            print(f"wrote {final.relative_to(ROOT)} ({final.stat().st_size / 1024:.0f} KB)")
    finally:
        shutil.rmtree(tmp, ignore_errors=True)


if __name__ == "__main__":
    main()
