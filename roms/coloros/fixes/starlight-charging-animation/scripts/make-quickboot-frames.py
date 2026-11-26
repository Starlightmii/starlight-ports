#!/usr/bin/env python3
"""Generate Starlight-branded quickboot (offline charging) frames.

Replaces the *normal wired* OPPO gauge set only:
  boot_charger_01..25.png, boot_charger_empty.png, boot_charger_full.png

The OPPO frames keep their exact canvas (1440x3168), ring centre, radius and
stroke so libquickboot composites the percentage digits exactly where it did
before. The original files are never touched by this script; it writes to an
output directory that is then copied over the tree after a backup exists.

Usage:
  ./make-quickboot-frames.py --src /tmp/opencode/qb/my --out out/
  ./make-quickboot-frames.py --src ... --out ... --preview 13

Requires Pillow + NumPy (host: 12.3 / 2.5.3).
"""
from __future__ import annotations

import argparse
import math
import random
from pathlib import Path

import numpy as np
from PIL import Image, ImageDraw, ImageFilter, ImageFont

# ------------------------------------------------------------------ constants
W, H = 1440, 3168                 # canvas of the OPPO normal set
CX, CY = W / 2.0, H / 2.0         # ring centre (OPPO: 719.5, 1581.5)
R = 218.0                         # ring centreline radius
STROKE = 12.0                     # ring stroke
FRAMES = 25                       # OPPO boot_charger_01..25

FONT_BOLD = "/usr/share/fonts/TTF/DejaVuSans-Bold.ttf"
FONT_MONO = "/usr/share/fonts/TTF/DejaVuSansMono.ttf"

GOLD_HI = np.array([255, 231, 150], np.float32)
GOLD_MID = np.array([255, 215, 106], np.float32)
GOLD_LO = np.array([255, 154, 61], np.float32)
CYAN = np.array([142, 241, 255], np.float32)
VIOLET = np.array([198, 148, 255], np.float32)
INK = (42, 26, 5)

SAFE = (CX - 170, CY - 105, CX + 170, CY + 105)   # keep % digits readable

rng = random.Random(20261101)
nrng = np.random.default_rng(20261101)


def font(path: str, size: int) -> ImageFont.FreeTypeFont:
    return ImageFont.truetype(path, size)


# ------------------------------------------------------------------ helpers
def four_point(d: ImageDraw.ImageDraw, x, y, long, short, fill):
    d.polygon([
        (x, y - long), (x + short * .30, y - short * .30), (x + long, y),
        (x + short * .30, y + short * .30), (x, y + long),
        (x - short * .30, y + short * .30), (x - long, y),
        (x - short * .30, y - short * .30)], fill=fill)


def bolt(d: ImageDraw.ImageDraw, x, y, scale, fill):
    pts = [(13, 0), (2, 21), (9.5, 21), (7.5, 38), (22, 15), (14, 15), (17, 0)]
    d.polygon([(x + px * scale, y + py * scale) for px, py in pts], fill=fill)


def spaced_mask(text, fnt, spacing, pad=32):
    probe = Image.new("L", (int(sum(fnt.getlength(c) for c in text)
                              + spacing * (len(text) - 1)) + pad * 2,
                            fnt.size * 2 + pad * 2), 0)
    d = ImageDraw.Draw(probe)
    x = pad
    for ch in text:
        d.text((x, pad), ch, font=fnt, fill=255)
        x += fnt.getlength(ch) + spacing
    bb = probe.getbbox()
    return probe.crop(bb)


def gradient_text(text, fnt, spacing, c0, c1, vertical=True, pad=32):
    mask = spaced_mask(text, fnt, spacing, pad)
    w, h = mask.size
    arr = np.zeros((h, w, 3), np.float32)
    t = np.linspace(0, 1, h if vertical else w, dtype=np.float32)
    if not vertical:
        t = t[None, :]
    else:
        t = t[:, None]
    for i in range(3):
        arr[..., i] = c0[i] * (1 - t) + c1[i] * t
    rgba = Image.new("RGBA", (w, h), (0, 0, 0, 0))
    rgba.paste(Image.fromarray(np.clip(arr, 0, 255).astype(np.uint8), "RGB"),
               (0, 0), mask)
    return rgba


def glow_of(layer, radius):
    return layer.filter(ImageFilter.GaussianBlur(radius))


# ------------------------------------------------------------------ background
def build_background() -> Image.Image:
    """Half-res nebula, bicubic upscale: smooth and cheap."""
    h, w = H // 2, W // 2
    yy, xx = np.mgrid[0:h, 0:w].astype(np.float32)
    t = (yy / (h - 1))[..., None]
    top = np.array([3, 5, 12], np.float32)
    mid = np.array([9, 13, 30], np.float32)
    bot = np.array([22, 14, 48], np.float32)
    a = np.clip(t / 0.55, 0, 1)
    b = np.clip((t - 0.55) / 0.45, 0, 1)
    bg = top * (1 - a) + mid * a
    bg = bg * (1 - b) + bot * b

    def add(cx, cy, rad, col, s):
        d2 = (xx - cx) ** 2 + (yy - cy) ** 2
        bg[:] += (np.exp(-d2 / (2 * rad * rad)) * s)[..., None] * \
            np.array(col, np.float32)[None, None, :]

    add(0.12 * w, 0.62 * h, 0.55 * h, (0, 60, 155), 0.13)     # blue
    add(0.88 * w, 0.22 * h, 0.55 * h, (95, 40, 165), 0.11)    # violet
    add(0.82 * w, 0.92 * h, 0.42 * h, (130, 30, 120), 0.06)   # magenta
    add(0.50 * w, 0.50 * h, 0.30 * h, (255, 170, 70), 0.035)  # gold halo
    add(0.50 * w, 0.50 * h, 0.52 * h, (0, 150, 220), 0.02)    # cyan wash

    # faint milky-way diagonal
    m = -0.55
    b0 = 0.72 * h - m * (0.1 * w)
    dist = np.abs(yy - (m * xx + b0)) / math.sqrt(1 + m * m)
    bg += np.exp(-(dist ** 2) / (2 * (0.13 * h) ** 2))[..., None] * \
        np.array([48, 60, 120], np.float32) * 0.05

    # vignette
    nx = (xx - w / 2) / (w / 2)
    ny = (yy - h / 2) / (h / 2)
    v = np.clip(1.0 - 0.55 * (nx ** 2 + ny ** 2), 0.35, 1.0)
    bg *= v[..., None]
    bg = np.clip(bg, 0, 255).astype(np.uint8)
    return Image.fromarray(bg, "RGB").resize((W, H), Image.BICUBIC)


# ------------------------------------------------------------------ stars
def make_stars(n=190):
    stars = []
    for _ in range(n):
        while True:
            x, y = rng.uniform(20, W - 20), rng.uniform(20, H - 20)
            if not (SAFE[0] < x < SAFE[2] and SAFE[1] < y < SAFE[3]):
                break
        roll = rng.random()
        col = (255, 255, 255) if roll < .62 else \
              ((170, 220, 255) if roll < .86 else (255, 216, 140))
        stars.append(dict(x=x, y=y, r=rng.uniform(.8, 2.6),
                          a=rng.randint(55, 225), ph=rng.uniform(0, 1),
                          sp=rng.uniform(.7, 1.6), col=col, glint=False))
    for _ in range(7):                                    # 4-point sparkles
        while True:
            x, y = rng.uniform(60, W - 60), rng.uniform(60, H - 60)
            if not (SAFE[0] < x < SAFE[2] and SAFE[1] < y < SAFE[3]):
                break
        stars.append(dict(x=x, y=y, r=rng.uniform(6, 14), a=rng.randint(120, 210),
                          ph=rng.uniform(0, 1), sp=rng.uniform(.4, .9),
                          col=(255, 236, 190), glint=True))
    return stars


def star_layer(stars, frame: int, nframes: int) -> Image.Image:
    layer = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(layer)
    phase = frame / nframes
    for s in stars:
        tw = .62 + .38 * math.sin(math.tau * (s["ph"] + phase * s["sp"]))
        a = int(np.clip(s["a"] * tw, 0, 255))
        r, g, b = s["col"]
        if s["glint"]:
            L = s["r"]
            d.line((s["x"] - L, s["y"], s["x"] + L, s["y"]), fill=(r, g, b, a // 3), width=1)
            d.line((s["x"], s["y"] - L * 1.5, s["x"], s["y"] + L * 1.5), fill=(r, g, b, a // 3), width=1)
            four_point(d, s["x"], s["y"], L, L * .22, (r, g, b, a))
        else:
            d.ellipse((s["x"] - s["r"], s["y"] - s["r"],
                       s["x"] + s["r"], s["y"] + s["r"]), fill=(r, g, b, a))
    return layer


# ------------------------------------------------------------------ ring
def ring_layer(progress: float, full: bool = False) -> Image.Image:
    """Supersampled ring tile, returned at final resolution."""
    half = 268
    size = half * 2
    S = 3
    n = size * S
    yy, xx = np.mgrid[0:n, 0:n].astype(np.float32)
    cx = cy = n / 2.0
    rr = np.hypot(xx - cx, yy - cy) / S
    ang = (np.degrees(np.arctan2(yy - cy, xx - cx)) + 90.0) % 360.0

    # stroke mask with ~1px AA
    d = np.abs(rr - R)
    stroke = np.clip((STROKE / 2 + 0.55 - d) / 1.1, 0, 1)

    p = 0.0 if progress <= 0 else (1.0 if progress >= 1 else progress)
    head = p * 360.0
    if p <= 0:
        arc = np.zeros_like(stroke)
    elif p >= 1:
        arc = np.ones_like(stroke)
    else:
        arc = np.clip((head - ang) / 1.2, 0, 1)
    arc *= stroke                      # keep the arc on the stroke only
    track = stroke * (1 - arc)

    rgb = np.zeros((n, n, 3), np.float32)
    # dim track with a cool tint
    for i, c in enumerate((33, 39, 60)):
        rgb[..., i] += track * c

    # gold gradient along the arc
    t = (ang / 360.0)[..., None]
    gold = GOLD_HI * (1 - t) + GOLD_LO * t
    arc_rgb = gold * arc[..., None]
    # comet head: white-gold bloom at the leading edge
    if 0 < p < 1:
        hx = cx + (R * S) * math.sin(math.radians(head))
        hy = cy - (R * S) * math.cos(math.radians(head))
        hd2 = (xx - hx) ** 2 + (yy - hy) ** 2
        bloom = np.exp(-hd2 / (2 * (16 * S) ** 2))[..., None]
        arc_rgb = np.clip(arc_rgb + bloom * np.array([255, 246, 214], np.float32) * 0.9, 0, 255)
        # a soft head halo on the ring
        ring_glow = np.exp(-((rr - R) ** 2) / (2 * 14 ** 2)) * \
            np.exp(-((ang - head + 180) % 360 - 180) ** 2 / (2 * 9 ** 2))
        arc_rgb = np.clip(arc_rgb + ring_glow[..., None] *
                          np.array([255, 190, 90], np.float32) * 0.55, 0, 255)

    if full:
        arc_rgb = np.clip(arc_rgb * 1.06 + 8, 0, 255)

    rgb += arc_rgb

    # outer breathing glow, stronger as the gauge fills
    glow_strength = 0.20 + 0.45 * p
    glow = np.exp(-((rr - R) ** 2) / (2 * 26 ** 2)) * stroke * glow_strength * \
        (0.25 + 0.75 * arc)
    rgb = np.clip(rgb + glow[..., None] * np.array([255, 175, 80], np.float32), 0, 255)

    alpha = np.clip((track + arc) * 255.0, 0, 255)
    # glow needs alpha too
    alpha = np.clip(np.maximum(alpha, glow * 255.0 * 0.7), 0, 255)

    rgba = np.dstack([rgb, alpha]).astype(np.uint8)
    tile = Image.fromarray(rgba, "RGBA").resize((size, size), Image.LANCZOS)
    return tile


# ------------------------------------------------------------------ static UI
def build_static() -> Image.Image:
    layer = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(layer)

    # ---- top brand
    f_top = font(FONT_BOLD, 36)
    brand = gradient_text("STARLIGHT", f_top, 16, CYAN, VIOLET, vertical=False)
    bx = int(CX - brand.width / 2)
    by = 286
    layer.alpha_composite(brand, (bx, by))
    d = ImageDraw.Draw(layer)
    four_point(d, bx - 42, by + 25, 13, 3.4, (255, 215, 120, 220))
    four_point(d, bx + brand.width + 42, by + 25, 13, 3.4, (255, 215, 120, 220))
    # hairline
    line = Image.new("RGBA", (320, 3), (0, 0, 0, 0))
    ld = ImageDraw.Draw(line)
    for i in range(320):
        k = i / 319
        c = (int(140 * (1 - k) + 200 * k), int(226 * (1 - k) + 150 * k),
             int(255 * (1 - k) + 255 * k), int(120 * (1 - k) + 40 * k))
        ld.line((i, 0, i, 2), fill=c)
    layer.alpha_composite(line, (int(CX - 160), by + 70))

    # ---- 33W pill
    pw, ph = 486, 94
    px, py = int(CX - pw / 2), 1212
    rad = ph // 2
    glow = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    gd = ImageDraw.Draw(glow)
    gd.rounded_rectangle((px - 10, py - 10, px + pw + 10, py + ph + 10),
                         radius=rad + 10, fill=(255, 194, 78, 72))
    layer.alpha_composite(glow.filter(ImageFilter.GaussianBlur(24)))
    d = ImageDraw.Draw(layer)

    arr = np.zeros((ph, pw, 3), np.float32)
    gy = np.linspace(0, 1, ph)[:, None]
    a = np.clip(gy / .45, 0, 1)
    b = np.clip((gy - .45) / .55, 0, 1)
    rgb = np.array([255, 243, 195], np.float32) * (1 - a)[..., None] + \
        np.array([247, 205, 104], np.float32) * a[..., None]
    rgb = rgb * (1 - b)[..., None] + np.array([226, 158, 52], np.float32) * b[..., None]
    arr[:] = rgb
    grad = Image.fromarray(arr.astype(np.uint8), "RGB")
    mask = Image.new("L", (pw, ph), 0)
    ImageDraw.Draw(mask).rounded_rectangle((0, 0, pw - 1, ph - 1), radius=rad, fill=255)
    pill = Image.new("RGBA", (pw, ph), (0, 0, 0, 0))
    pill.paste(grad, (0, 0), mask)
    pd = ImageDraw.Draw(pill)
    pd.rounded_rectangle((1, 1, pw - 2, ph - 2), radius=rad - 1,
                         outline=(255, 249, 214, 235), width=2)
    pd.rounded_rectangle((5, 5, pw - 6, ph - 6), radius=rad - 5,
                         outline=(150, 96, 22, 70), width=1)
    # bolt + text
    f_pill = font(FONT_BOLD, 37)
    txt = "33W FAST CHARGE"
    tw = sum(f_pill.getlength(c) for c in txt) + 1.2 * (len(txt) - 1)
    total = 25 + 16 + tw
    sx = (pw - total) / 2
    bolt(pd, sx, (ph - 38) / 2, 1.0, INK)
    tx = sx + 25 + 16
    for ch in txt:
        pd.text((tx, ph / 2), ch, font=f_pill, fill=INK, anchor="lm")
        tx += f_pill.getlength(ch) + 1.2
    layer.alpha_composite(pill, (px, py))

    # ---- wordmark below the ring
    f_word = font(FONT_BOLD, 72)
    word = gradient_text("Starlight", f_word, 1.5, (255, 250, 236), (255, 199, 92))
    wx = int(CX - word.width / 2)
    wy = 1888
    wglow = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    wglow.alpha_composite(word, (wx, wy))
    layer.alpha_composite(wglow.filter(ImageFilter.GaussianBlur(12)))
    layer.alpha_composite(word, (wx, wy))
    d = ImageDraw.Draw(layer)
    four_point(d, wx - 34, wy + word.height // 2, 12, 3.2, (255, 215, 120, 210))
    four_point(d, wx + word.width + 34, wy + word.height // 2, 12, 3.2, (255, 215, 120, 210))

    # ---- footer
    f_foot = font(FONT_MONO, 21)
    foot = "STARLIGHT PORTS  //  SWEETIN  //  SM7150"
    fw = sum(f_foot.getlength(c) for c in foot) + 2.0 * (len(foot) - 1)
    fx = int(CX - fw / 2)
    fy = 2908
    for ch in foot:
        d.text((fx, fy), ch, font=f_foot, fill=(148, 190, 232, 150))
        fx += f_foot.getlength(ch) + 2.0
    four_point(d, CX - fw / 2 - 26, fy + 14, 8, 2.2, (255, 215, 120, 160))
    four_point(d, CX + fw / 2 + 26, fy + 14, 8, 2.2, (255, 215, 120, 160))
    return layer


# ------------------------------------------------------------------ render
def render(i: int, progress: float, bg, stars, static, full=False) -> Image.Image:
    frame = bg.copy()
    frame = Image.alpha_composite(frame.convert("RGBA"),
                                  star_layer(stars, i, FRAMES))
    tile = ring_layer(progress, full=full)
    frame.alpha_composite(tile, (int(CX - tile.width / 2), int(CY - tile.height / 2)))
    frame.alpha_composite(static)
    return frame


def save_png(im: Image.Image, path: Path):
    # Keep RGBA like the OPPO originals. Palette PNGs are smaller but 256
    # colours either band the nebula or drop the cyan/violet brand text.
    im.convert("RGBA").save(path, optimize=True)


def main():
    ap = argparse.ArgumentParser(description=__doc__,
                                 formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--src", required=True, help="OPPO normal-set directory (originals)")
    ap.add_argument("--out", required=True, help="output directory")
    ap.add_argument("--preview", type=int, default=0,
                    help="also write preview frame N (0 = none) as preview.png")
    args = ap.parse_args()

    src, out = Path(args.src), Path(args.out)
    out.mkdir(parents=True, exist_ok=True)

    names = [f"boot_charger_{i:02d}.png" for i in range(1, FRAMES + 1)]
    names += ["boot_charger_empty.png", "boot_charger_full.png"]
    for n in names:
        p = src / n
        if not p.exists():
            raise SystemExit(f"missing source frame: {p}")
        with Image.open(p) as im:
            if im.size != (W, H):
                raise SystemExit(f"{p} is {im.size}, expected {(W, H)}")

    bg = build_background()
    stars = make_stars()
    static = build_static()

    for i in range(1, FRAMES + 1):
        p = 0.0 if i == 1 else i / FRAMES
        im = render(i, p, bg, stars, static)
        save_png(im, out / f"boot_charger_{i:02d}.png")
        if args.preview == i:
            im.save(out / "preview.png")
        print(f"frame {i:02d}  arc={p*360:5.1f} deg  -> {out/f'boot_charger_{i:02d}.png'}")

    empty = render(0, 0.0, bg, stars, static)
    save_png(empty, out / "boot_charger_empty.png")
    if args.preview == 26:
        empty.save(out / "preview.png")
    full = render(FRAMES, 1.0, bg, stars, static, full=True)
    save_png(full, out / "boot_charger_full.png")
    if args.preview == 27:
        full.save(out / "preview.png")
    print(f"wrote {len(names)} frames to {out}")


if __name__ == "__main__":
    main()
