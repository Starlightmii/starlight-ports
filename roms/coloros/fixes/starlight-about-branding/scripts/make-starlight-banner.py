#!/usr/bin/env python3
"""Generate the Starlight Ports About-screen banner.

Outputs (in ../assets relative to this script):
  starlight_banner.mp4   1080x1080 30 fps H.264, 27.5 s (275 GIF frames x3)
  starlight_banner.png   poster frame at t = 4.0 s
  starlight_banner.svg   vector/clickable reproduction, button links to GitHub
  starlight_banner_tapregion.txt  exact tap rectangle

Everything is procedural (Pillow + NumPy); ffmpeg receives raw RGB frames.
"""
from pathlib import Path
import base64
import io
import math
import random
import subprocess
import sys

import numpy as np
from PIL import Image, ImageDraw, ImageFilter, ImageFont

# ---------------------------------------------------------------- constants
W = H = 1080
FPS = 30
GIF_FPS = 10.0
N = 825                      # 275 GIF frames * 3 video frames each
DUR = N / FPS                # 27.5 s, seamless with the GIF loop

OUT = Path(__file__).resolve().parent.parent / "assets"
OUT.mkdir(parents=True, exist_ok=True)
GIRL_GIF = OUT / "huiyeji.gif"

FONT_BOLD = "/usr/share/fonts/TTF/DejaVuSans-Bold.ttf"
FONT_REG = "/usr/share/fonts/TTF/DejaVuSans.ttf"
FONT_MONO = "/usr/share/fonts/TTF/JetBrainsMonoNerdFont-Bold.ttf"
FONT_MONO_REG = "/usr/share/fonts/TTF/JetBrainsMonoNerdFont-Regular.ttf"

URL = "https://github.com/starlightmii"
BTN = (96, 898, 552, 100)             # x, y, w, h  (pill)
BTN_PAD = (86, 888, 572, 120)         # padded hit rect
GIRL_X, GIRL_Y = 730, 676
GIRL_SIZE = (312, 330)
CORE = (300, 660)

random.seed(20261101)
rng = np.random.default_rng(20261101)


def font(path, size):
    return ImageFont.truetype(path, size)


def four_point(draw, x, y, long, short, fill, width=0):
    draw.polygon([
        (x, y - long), (x + short * .32, y - short * .32), (x + long, y),
        (x + short * .32, y + short * .32), (x, y + long),
        (x - short * .32, y + short * .32), (x - long, y),
        (x - short * .32, y - short * .32)], fill=fill)


def spaced(draw, xy, text, fnt, fill, spacing):
    x, y = xy
    for ch in text:
        draw.text((x, y), ch, font=fnt, fill=fill)
        x += draw.textlength(ch, font=fnt) + spacing


def colorize(mask, color):
    return Image.new("RGBA", mask.size, color)


def gradient_mask_text(text, fnt, c0, c1, pad=48):
    """Return (rgba gradient text, alpha mask) cropped to the ink."""
    probe = Image.new("L", (int(fnt.getlength(text)) + pad * 2, fnt.size * 2 + pad * 2), 0)
    pd = ImageDraw.Draw(probe)
    pd.text((pad, pad), text, font=fnt, fill=255)
    bbox = probe.getbbox()
    mask = probe.crop(bbox)
    w, h = mask.size
    gx = np.linspace(0.0, 1.0, w, dtype=np.float32)[None, :]
    arr = np.zeros((h, w, 3), dtype=np.float32)
    for i in range(3):
        arr[..., i] = c0[i] * (1 - gx) + c1[i] * gx
    rgba = Image.new("RGBA", (w, h), (0, 0, 0, 0))
    rgba.paste(Image.fromarray(np.clip(arr, 0, 255).astype(np.uint8), "RGB"), (0, 0), mask)
    return rgba, mask


# ---------------------------------------------------------------- background
yy, xx = np.mgrid[0:H, 0:W].astype(np.float32)


def glow(cx, cy, radius, color, strength):
    d2 = (xx - cx) ** 2 + (yy - cy) ** 2
    return (np.exp(-d2 / (2.0 * radius * radius)) * strength)[..., None] * \
        np.array(color, dtype=np.float32)[None, None, :]


def build_background():
    t = (yy / (H - 1))[..., None]
    top = np.array([2, 4, 13], np.float32)
    mid = np.array([7, 15, 40], np.float32)
    bot = np.array([13, 6, 30], np.float32)
    a = np.clip(t / 0.58, 0, 1)
    b = np.clip((t - 0.58) / 0.42, 0, 1)
    bg = top * (1 - a) + mid * a
    bg = bg * (1 - b) + bot * b

    # nebulae: cyan-blue lower left, violet upper right, magenta lower right
    bg += glow(170, 735, 440, (0, 70, 168), 0.42)
    bg += glow(170, 735, 230, (0, 170, 255), 0.24)
    bg += glow(915, 250, 440, (96, 30, 165), 0.31)
    bg += glow(1015, 935, 350, (145, 25, 135), 0.20)
    bg += glow(540, 95, 400, (22, 42, 125), 0.17)
    bg += glow(520, 610, 300, (40, 20, 95), 0.10)

    # diagonal Milky Way band + dust lanes
    m = -0.906
    b0 = 1120 - m * (-100)
    dist = np.abs(yy - (m * xx + b0)) / math.sqrt(1 + m * m)
    band = np.exp(-(dist ** 2) / (2 * 125 ** 2))
    core = np.exp(-(dist ** 2) / (2 * 52 ** 2))
    bg += band[..., None] * np.array([58, 84, 152], np.float32) * 0.24
    bg += core[..., None] * np.array([120, 108, 205], np.float32) * 0.10
    bg *= (1 - 0.34 * np.exp(-((dist - 27) ** 2) / (2 * 17 ** 2)))[..., None]
    bg *= (1 - 0.24 * np.exp(-((dist + 41) ** 2) / (2 * 13 ** 2)))[..., None]

    # faint aurora clouds baked into the base
    for i in range(11):
        y0 = rng.uniform(40, H - 40)
        amp = rng.uniform(20, 55)
        ph = rng.uniform(0, math.tau)
        alpha = rng.uniform(0.006, 0.018)
        curve = y0 + np.sin(xx / W * math.tau * rng.uniform(0.4, 1.05) + ph) * amp
        bandw = np.exp(-((yy - curve) ** 2) / (2 * rng.uniform(45, 120) ** 2))
        col = np.array([20, 78, 140] if i % 3 else [72, 28, 135], np.float32)
        bg += bandw[..., None] * col[None, None, :] * alpha

    # vignette
    r = np.sqrt(((xx - W * .5) / (W * .62)) ** 2 + ((yy - H * .5) / (H * .62)) ** 2)
    vig = np.clip(1.0 - 0.40 * np.clip(r - 0.62, 0, 1) ** 1.5, 0.55, 1.0)
    bg *= vig[..., None]

    img = Image.fromarray(np.clip(bg, 0, 255).astype(np.uint8), "RGB").convert("RGBA")

    # very faint technical grid + concentric survey arcs
    g = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    gd = ImageDraw.Draw(g)
    for x in range(0, W, 90):
        gd.line((x, 0, x, H), fill=(90, 160, 225, 5), width=1)
    for y in range(0, H, 90):
        gd.line((0, y, W, y), fill=(90, 160, 225, 5), width=1)
    for i in range(-H, W + H, 180):
        gd.line((i, 0, i + H, H), fill=(130, 120, 230, 4), width=1)
    for rr in (250, 330, 410, 490):
        gd.arc((CORE[0] - rr, CORE[1] - rr, CORE[0] + rr, CORE[1] + rr),
               -165, 25, fill=(90, 200, 255, 9), width=1)
        gd.arc((CORE[0] - rr, CORE[1] - rr, CORE[0] + rr, CORE[1] + rr),
               40, 150, fill=(170, 110, 255, 7), width=1)

    # corner brackets
    c = (94, 222, 255, 42)
    for (x0, y0, sx, sy) in [(34, 34, 1, 1), (W - 34, 34, -1, 1),
                             (34, H - 34, 1, -1), (W - 34, H - 34, -1, -1)]:
        gd.line((x0, y0, x0 + 58 * sx, y0), fill=c, width=2)
        gd.line((x0, y0, x0, y0 + 58 * sy), fill=c, width=2)
        gd.line((x0 + 10 * sx, y0 + 10 * sy, x0 + 40 * sx, y0 + 10 * sy),
                fill=(200, 170, 255, 34), width=1)

    img = Image.alpha_composite(img, g)
    return img


# ---------------------------------------------------------------- girl frames
GIRL = Image.open(GIRL_GIF) if GIRL_GIF.exists() else None
GIRL_N = getattr(GIRL, "n_frames", 1) if GIRL else 0
GIRL_CACHE = {}
GIRL_SRC = []


def _premultiplied_resize(src, size):
    arr = np.asarray(src.convert("RGBA"), dtype=np.float32)
    a = arr[..., 3:4] / 255.0
    pm = np.concatenate([arr[..., :3] * a, arr[..., 3:4]], axis=2)
    chans = []
    for c in range(4):
        im = Image.fromarray(pm[..., c], "F")
        chans.append(im.resize(size, Image.Resampling.LANCZOS))
    out = np.stack([np.asarray(c, dtype=np.float32) for c in chans], axis=2)
    aa = np.clip(out[..., 3:4] / 255.0, 0, 1)
    out[..., :3] = np.clip(out[..., :3] / np.maximum(aa, 1e-6), 0, 255)
    out[..., 3] = np.clip(out[..., 3], 0, 255)
    return Image.fromarray(out.astype(np.uint8), "RGBA")


def load_girl_sources():
    if not GIRL:
        return
    for i in range(GIRL_N):
        GIRL.seek(i)
        GIRL_SRC.append(GIRL.convert("RGBA").copy())


def girl_sprite(index):
    """Scaled dancing-girl sprite with cyan rim light, at (0,0) size GIRL_SIZE."""
    if not GIRL_N or not GIRL_SRC:
        return None
    key = index % GIRL_N
    if key in GIRL_CACHE:
        return GIRL_CACHE[key]
    src = _premultiplied_resize(GIRL_SRC[key], GIRL_SIZE)
    sprite = Image.new("RGBA", GIRL_SIZE, (0, 0, 0, 0))

    def tint(mask, rgb, strength=255):
        im = Image.new("RGBA", GIRL_SIZE, (*rgb, 0))
        im.putalpha(mask.point(lambda v: int(v * strength / 255)))
        return im

    alpha = src.getchannel("A")
    # soft cyan aura, then a warm under-glow
    a1 = alpha.filter(ImageFilter.GaussianBlur(16))
    a2 = alpha.filter(ImageFilter.GaussianBlur(30))
    sprite = Image.alpha_composite(sprite, tint(a1, (54, 198, 255), 96))
    sprite = Image.alpha_composite(sprite, tint(a2, (255, 138, 92), 38))

    # rim light from the alpha edge
    edge = Image.fromarray(np.clip(
        np.asarray(alpha, np.int16) - np.asarray(alpha.filter(ImageFilter.GaussianBlur(4)), np.int16),
        0, 255).astype(np.uint8), "L")
    sprite = Image.alpha_composite(sprite, tint(edge.filter(ImageFilter.GaussianBlur(1.2)),
                                                 (150, 244, 255), 120))
    sprite = Image.alpha_composite(sprite, src)
    GIRL_CACHE[key] = sprite
    return sprite


# ---------------------------------------------------------------- HUD + text
FMONO = font(FONT_MONO, 20)
FMONO_SM = font(FONT_MONO_REG, 14)
FMONO_XS = font(FONT_MONO_REG, 12)
FMONO_13 = font(FONT_MONO, 13)
FBOLD_SM = font(FONT_BOLD, 17)


def build_hud():
    hud = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(hud)

    # top-left glass panel
    d.rounded_rectangle((52, 46, 476, 172), radius=24,
                        fill=(3, 10, 24, 182), outline=(72, 214, 255, 138), width=2)
    d.rounded_rectangle((59, 53, 469, 165), radius=19,
                        outline=(126, 112, 255, 56), width=1)
    d.line((76, 160, 452, 160), fill=(65, 205, 255, 66), width=1)
    d.text((70, 62), "</>", font=font(FONT_MONO, 30), fill=(121, 240, 255, 255))
    d.text((132, 62), "STARLIGHT // DEVELOPER", font=FMONO, fill=(194, 246, 255, 255))
    d.text((132, 94), "github.com/starlightmii", font=FMONO, fill=(231, 194, 255, 255))
    d.line((70, 126, 452, 126), fill=(65, 205, 255, 66), width=1)
    d.text((70, 132), "TAP DEVELOPER TO CONNECT", font=FMONO_XS, fill=(140, 218, 242, 224))
    d.ellipse((450, 64, 458, 72), fill=(112, 255, 193, 232))
    d.ellipse((447, 61, 461, 75), outline=(112, 255, 193, 60), width=1)

    # top-right telemetry
    d.rounded_rectangle((742, 46, 1028, 120), radius=22,
                        fill=(5, 8, 22, 156), outline=(170, 112, 255, 104), width=1)
    d.text((762, 60), "SWEETIN // COS 17", font=FBOLD_SM, fill=(196, 222, 255, 248))
    d.text((762, 86), "STARLINK BUILD 3.0", font=FMONO_XS, fill=(164, 226, 255, 208))
    d.ellipse((988, 70, 1000, 82), fill=(112, 255, 193, 212))
    d.ellipse((1012, 70, 1020, 78), fill=(255, 196, 92, 180))

    # connector hairline
    d.line((478, 108, 536, 108), fill=(80, 220, 255, 72), width=1)
    d.ellipse((533, 105, 539, 111), fill=(150, 245, 255, 190))
    d.line((716, 108, 738, 108), fill=(170, 120, 255, 60), width=1)
    return hud


def build_title():
    layer = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(layer)

    spaced(d, (86, 194), "// DEEP SPACE OTA", font(FONT_MONO, 16),
           (110, 228, 255, 225), 3.0)
    d.line((86, 218, 306, 218), fill=(84, 200, 255, 60), width=1)
    d.ellipse((312, 215, 318, 221), fill=(160, 240, 255, 180))

    f_title = font(FONT_BOLD, 82)
    word, mask = gradient_mask_text("Starlight Ports", f_title,
                                    (132, 238, 255), (206, 154, 255))
    tx, ty = 84, 224
    # bloom
    bloom = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    for blur, col in [(22, (58, 178, 255, 78)), (9, (150, 130, 255, 64))]:
        m = mask.filter(ImageFilter.GaussianBlur(blur))
        bloom.paste(colorize(m, col), (tx, ty), m)
    layer = Image.alpha_composite(layer, bloom)
    layer.alpha_composite(word, (tx, ty))

    # underline + nodes
    d = ImageDraw.Draw(layer)
    y = 326
    for i in range(430):
        k = i / 429
        col = (int(120 * (1 - k) + 200 * k), int(226 * (1 - k) + 150 * k),
               int(255 * (1 - k) + 255 * k), int(150 * (1 - k) + 70 * k))
        d.line((86 + i, y, 87 + i, y), fill=col, width=1)
    d.ellipse((514, y - 3, 520, y + 3), fill=(210, 180, 255, 210))
    d.ellipse((527, y - 1, 531, y + 3), fill=(255, 214, 140, 170))

    d.text((86, 338), "ColorOS 17 · Redmi Note 10 Pro Max (sweetin)",
           font=font(FONT_REG, 27), fill=(174, 208, 238, 245))
    spaced(d, (86, 380), "SM7150 // STARLIGHT PORTS // SWEETIN", font(FONT_MONO_REG, 12),
           (120, 190, 230, 150), 1.6)
    return layer


def build_button():
    """Static gold pill. Cropped layer + full-canvas glow so it can be composited last."""
    bx, by, bw, bh = BTN
    rad = bh // 2
    plate = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    pd = ImageDraw.Draw(plate)
    # dark socket plate (keeps the whole tap zone visually stable)
    px, py, pw, ph = BTN_PAD
    pd.rounded_rectangle((px, py, px + pw, py + ph), radius=60,
                         fill=(7, 11, 25, 168), outline=(255, 205, 110, 46), width=1)
    pd.rounded_rectangle((px + 6, py + 6, px + pw - 6, py + ph - 6),
                         radius=54, outline=(120, 180, 255, 26), width=1)

    # outer gold glow (outside the pill; static)
    glow_layer = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    gd = ImageDraw.Draw(glow_layer)
    gd.rounded_rectangle((bx - 8, by - 8, bx + bw + 8, by + bh + 8), radius=rad + 8,
                         fill=(255, 194, 78, 66))
    plate = Image.alpha_composite(plate, glow_layer.filter(ImageFilter.GaussianBlur(22)))

    # pill gradient
    arr = np.zeros((bh, bw, 4), np.float32)
    gy = np.linspace(0, 1, bh)[:, None]
    c_top = np.array([255, 240, 182]); c_mid = np.array([247, 205, 104]); c_bot = np.array([226, 158, 52])
    a = np.clip(gy / 0.45, 0, 1); b = np.clip((gy - 0.45) / 0.55, 0, 1)
    rgb = c_top * (1 - a)[..., None] + c_mid * a[..., None]
    rgb = rgb * (1 - b)[..., None] + c_bot * b[..., None]
    arr[..., :3] = rgb
    arr[..., 3] = 255
    grad = Image.fromarray(arr.astype(np.uint8), "RGBA")
    mask = Image.new("L", (bw, bh), 0)
    ImageDraw.Draw(mask).rounded_rectangle((0, 0, bw - 1, bh - 1), radius=rad, fill=255)
    pill = Image.new("RGBA", (bw, bh), (0, 0, 0, 0))
    pill.paste(grad, (0, 0), mask)

    # gloss band + inner borders
    gl = Image.new("RGBA", (bw, bh), (0, 0, 0, 0))
    gld = ImageDraw.Draw(gl)
    gld.rounded_rectangle((2, 2, bw - 3, int(bh * 0.52)), radius=rad - 2,
                          fill=(255, 255, 255, 44))
    gl = gl.filter(ImageFilter.GaussianBlur(6))
    pill = Image.alpha_composite(pill, Image.composite(
        gl, Image.new("RGBA", (bw, bh), (0, 0, 0, 0)), mask))
    bd = ImageDraw.Draw(pill)
    bd.rounded_rectangle((1, 1, bw - 2, bh - 2), radius=rad - 1,
                         outline=(255, 249, 214, 230), width=2)
    bd.rounded_rectangle((5, 5, bw - 6, bh - 6), radius=rad - 5,
                         outline=(150, 96, 22, 80), width=1)

    # glyphs
    bd.text((42, bh // 2), "★", font=font(FONT_BOLD, 36), fill=(64, 38, 6, 255), anchor="mm")
    bd.text((90, bh // 2), "Developer: Starlight", font=font(FONT_BOLD, 34),
            fill=(52, 30, 5, 255), anchor="lm")
    bd.text((bw - 34, bh // 2), "→", font=font(FONT_BOLD, 30), fill=(74, 44, 6, 255), anchor="rm")
    bd.ellipse((bw - 62, 16, bw - 56, 22), fill=(255, 255, 255, 120))

    plate.alpha_composite(pill, (bx, by))

    # "tap" eyebrow above the socket
    ed = ImageDraw.Draw(plate)
    ed.line((bx + 2, 874, bx + 58, 874), fill=(255, 205, 110, 150), width=1)
    spaced(ed, (bx + 70, 866), "TAP TO CONNECT", font(FONT_MONO, 14), (255, 220, 152, 205), 2.4)
    ed.text((bx + 254, 864), "◆", font=font(FONT_REG, 12), fill=(255, 210, 120, 160))

    # bottom-left build stamp
    spaced(ed, (86, 1038), "STARLIGHT PORTS // SWEETIN // COS 17", font(FONT_MONO_REG, 12),
           (120, 185, 225, 130), 1.4)
    return plate, pill


# ---------------------------------------------------------------- aurora
def build_aurora():
    aur = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    ad = ImageDraw.Draw(aur)
    for i in range(9):
        y0 = rng.uniform(60, H - 60)
        amp = rng.uniform(26, 76)
        ph = rng.uniform(0, math.tau)
        freq = rng.uniform(0.5, 1.3)
        col = [(0, 176, 255, 24), (128, 76, 255, 22), (0, 226, 255, 17),
               (255, 82, 206, 11), (70, 120, 255, 15)][i % 5]
        pts = [(x, y0 + math.sin(x / W * math.tau * freq + ph) * amp)
               for x in range(-40, W + 80, 18)]
        ad.line(pts, fill=col, width=random.randint(30, 74), joint="curve")
    aur = aur.filter(ImageFilter.GaussianBlur(46))

    # keep the title legible: damp aurora behind it
    keep = Image.new("L", (W, H), 255)
    kd = ImageDraw.Draw(keep)
    kd.rounded_rectangle((50, 176, 800, 410), radius=90, fill=86)
    keep = keep.filter(ImageFilter.GaussianBlur(80))
    aur.putalpha(Image.composite(aur.getchannel("A"), Image.new("L", (W, H), 0), keep))
    return aur


# ---------------------------------------------------------------- star data
STAR_TINTS = [(210, 238, 255), (225, 215, 255), (255, 255, 255),
              (150, 232, 255), (255, 214, 250), (255, 238, 200)]
STARS = []
MW_M = -0.906
MW_B = 1120 - MW_M * (-100)
for i in range(870):
    if i < 250:
        x = rng.uniform(-10, W + 10)
        y = MW_M * x + MW_B + rng.normal(0, 118)
    else:
        x = rng.uniform(0, W); y = rng.uniform(0, H)
    r = rng.uniform(0.4, 1.9) if i > 26 else rng.uniform(2.0, 2.8)
    base = rng.uniform(26, 165) if i > 26 else rng.uniform(170, 245)
    ph = rng.uniform(0, math.tau)
    cyc = rng.integers(4, 17)
    STARS.append((x, y, r, base, ph, int(cyc), random.randrange(len(STAR_TINTS))))

STREAKS = []
for _ in range(24):
    STREAKS.append((rng.uniform(0, W), rng.uniform(0, H), rng.uniform(14, 46),
                    rng.uniform(24, 60), rng.uniform(0, math.tau), int(rng.integers(1, 4))))

SHOOTERS = [
    (0.6, 980, 100, -780, 620, 0.60),
    (2.0, 930, 120, -820, 640, 0.62),
    (3.4, 900, 80, -820, 650, 0.60),
    (6.5, 1010, 190, -900, 600, 0.55),
    (11.0, 860, 70, -780, 690, 0.60),
    (15.5, 960, 230, -860, 590, 0.58),
    (20.0, 900, 90, -800, 660, 0.62),
    (24.6, 980, 160, -880, 610, 0.55),
]


def star_layer(p):
    ov = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(ov)
    for x, y, r, base, ph, cyc, ti in STARS:
        tw = 0.55 + 0.45 * math.sin(ph + math.tau * cyc * p)
        a = int(base * max(0.10, tw))
        tint = STAR_TINTS[ti]
        px = x + 2.6 * math.sin(math.tau * p + ph)
        py = y + 2.0 * math.cos(math.tau * p + ph * 0.7)
        d.ellipse((px - r, py - r, px + r, py + r), fill=(*tint, a))
        if r > 2.0 and tw > 0.84:
            k = 5.0 + 6.0 * tw
            four_point(d, px, py, k * 2.0, k * 0.55, (*tint, int(70 * tw)))
    for x, y, ln, a0, ph, cyc in STREAKS:
        px = x + 26 * math.sin(math.tau * cyc * p + ph)
        py = y + 16 * math.cos(math.tau * cyc * p + ph)
        a = int(a0 * (0.55 + 0.45 * math.sin(math.tau * 3 * p + ph)))
        d.line((px, py, px - 1.5, py - ln), fill=(176, 232, 255, max(5, a)), width=1)
    return ov.filter(ImageFilter.GaussianBlur(0.25))


# ---------------------------------------------------------------- core
CORE_S = 640
CORE_C = CORE_S // 2


def core_layer(t, p):
    cx, cy = CORE
    L = Image.new("RGBA", (CORE_S, CORE_S), (0, 0, 0, 0))
    c = CORE_C

    # soft halo (pulses)
    halo = Image.new("RGBA", (CORE_S, CORE_S), (0, 0, 0, 0))
    hd = ImageDraw.Draw(halo)
    pulse = 0.85 + 0.15 * math.sin(math.tau * 2 * p)
    for rad, col in [(120, (0, 120, 220, 80)), (78, (30, 190, 255, 90)),
                     (44, (150, 120, 255, 80))]:
        rr = int(rad * pulse)
        hd.ellipse((c - rr, c - rr, c + rr, c + rr), fill=col)
    L = Image.alpha_composite(L, halo.filter(ImageFilter.GaussianBlur(30)))

    # tilted orbital rings
    orb = Image.new("RGBA", (CORE_S, CORE_S), (0, 0, 0, 0))
    od = ImageDraw.Draw(orb)
    for rx, col, wd in [(196, (70, 205, 255, 70), 2), (172, (150, 100, 255, 60), 2),
                        (146, (90, 225, 255, 44), 1), (120, (255, 120, 220, 36), 1)]:
        ry = int(rx * 0.46)
        od.ellipse((c - rx, c - ry, c + rx, c + ry), outline=col, width=wd)
    for rx, start, end, col in [(196, 200, 320, (160, 245, 255, 175)),
                                (172, 20, 140, (190, 160, 255, 150)),
                                (146, 250, 340, (120, 235, 255, 120))]:
        ry = int(rx * 0.46)
        od.arc((c - rx, c - ry, c + rx, c + ry), start, end, fill=col, width=3)
    orb = orb.rotate(-20, resample=Image.Resampling.BICUBIC, center=(c, c))
    L = Image.alpha_composite(L, orb)

    # satellites on the tilted plane
    d = ImageDraw.Draw(L)
    tilt = math.radians(-20)
    for R, speed, phase, col in [(196, 1.0, 0.3, (176, 246, 255)),
                                 (172, -2.0, 2.1, (160, 178, 255)),
                                 (146, 3.0, 4.2, (255, 174, 236))]:
        a = math.tau * (speed * p) + phase
        for tr in range(12):
            aa = a - tr * 0.035
            ox, oy = math.cos(aa) * R, math.sin(aa) * R * 0.46
            xr = ox * math.cos(tilt) - oy * math.sin(tilt)
            yr = ox * math.sin(tilt) + oy * math.cos(tilt)
            al = int(115 * (1 - tr / 12))
            d.ellipse((c + xr - 1.6, c + yr - 1.6, c + xr + 1.6, c + yr + 1.6),
                      fill=(*col, max(4, al)))
        ox, oy = math.cos(a) * R, math.sin(a) * R * 0.46
        xr = ox * math.cos(tilt) - oy * math.sin(tilt)
        yr = ox * math.sin(tilt) + oy * math.cos(tilt)
        px, py = c + xr, c + yr
        d.ellipse((px - 4.6, py - 4.6, px + 4.6, py + 4.6), fill=(*col, 235))
        d.ellipse((px - 12, py - 12, px + 12, py + 12), outline=(*col, 62), width=1)

    # rotating tick ring
    for i in range(72):
        ang = math.tau * (i / 72 + p) - math.pi / 2
        long_tick = i % 6 == 0
        r0 = 212
        r1 = 228 if long_tick else 220
        al = int((64 if long_tick else 30) + 14 * math.sin(math.tau * 3 * p + i))
        d.line((c + math.cos(ang) * r0, c + math.sin(ang) * r0,
                c + math.cos(ang) * r1, c + math.sin(ang) * r1),
               fill=(140, 234, 255, max(8, al)), width=1)

    # expanding pulse rings
    for k in range(3):
        ph = (p * 2 + k / 3.0) % 1.0
        rr = 112 + ph * 118
        al = int(74 * (1 - ph))
        d.ellipse((c - rr, c - rr, c + rr, c + rr),
                  outline=(120, 228, 255, max(4, al)), width=1)

    # particle vortex (two spiral arms)
    for i in range(68):
        u = (i / 68 + p * 2) % 1.0
        ang = math.tau * (u * 2.0) + i * 0.55 + math.tau * 2 * p
        rr = 96 + u * 104
        px = c + math.cos(ang) * rr
        py = c + math.sin(ang) * rr * 0.62
        al = int(38 + 46 * (0.5 + 0.5 * math.sin(math.tau * 5 * p + i)))
        col = (155, 237, 255) if i % 3 else (210, 170, 255)
        d.ellipse((px - 1.5, py - 1.5, px + 1.5, py + 1.5), fill=(*col, max(10, al)))

    # central star: breathing four-point flare + white kernel
    br = 0.88 + 0.12 * math.sin(math.tau * 3 * p)
    four_point(d, c, c, 148 * br, 22, (120, 225, 255, 210))
    four_point(d, c, c, 112 * br, 15, (215, 250, 255, 235))
    four_point(d, c, c, 74 * br, 10, (255, 255, 255, 245))
    d.ellipse((c - 9, c - 9, c + 9, c + 9), fill=(255, 255, 255, 255))
    d.ellipse((c - 20, c - 20, c + 20, c + 20), outline=(190, 244, 255, 150), width=2)
    for dx, dy in [(-1, 0), (1, 0), (0, -1), (0, 1)]:
        d.line((c + dx * 22, c + dy * 22, c + dx * 112, c + dy * 112),
               fill=(190, 242, 255, 62), width=1)

    full = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    full.alpha_composite(L, (cx - CORE_C, cy - CORE_C))
    return full


# ---------------------------------------------------------------- misc motion
def hud_motion(t, p):
    ov = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(ov)
    pulse = int(38 + 28 * (0.5 + 0.5 * math.sin(math.tau * 3 * p)))
    d.rounded_rectangle((52, 46, 476, 172), radius=24, outline=(90, 226, 255, pulse), width=1)
    d.rounded_rectangle((742, 46, 1028, 120), radius=22, outline=(176, 124, 255, pulse), width=1)
    sy = 52 + 56 * (0.5 + 0.5 * math.sin(math.tau * 8 * p - math.pi / 2))
    d.line((64, sy, 464, sy), fill=(140, 244, 255, 30), width=1)
    shx = 52 + 212 * (1 + math.sin(math.tau * 16 * p))
    d.rectangle((shx - 24, 54, shx + 24, 164), fill=(94, 220, 255, 9))
    ux = 132 + 154 * (1 + math.sin(math.tau * 11 * p + 1.2))
    d.line((ux - 34, 123, ux + 34, 123), fill=(151, 244, 255, 88), width=1)
    d.line((132, 123, 438, 123), fill=(90, 210, 255, 22), width=1)
    blink = 0.5 + 0.5 * math.sin(math.tau * 4 * p)
    d.ellipse((450, 64, 458, 72), fill=(112, 255, 193, int(140 + 85 * blink)))
    d.ellipse((988, 70, 1000, 82), fill=(112, 255, 193, int(150 + 70 * blink)))
    return ov


def sweep_layer(p):
    ov = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(ov)
    sx = int(-620 + (W + 1240) * ((p * 4) % 1.0))
    d.polygon([(sx - 150, H), (sx + 20, H), (sx + 660, 0), (sx + 480, 0)],
              fill=(90, 215, 255, 11))
    d.polygon([(sx - 64, H), (sx + 14, H), (sx + 574, 0), (sx + 490, 0)],
              fill=(212, 172, 255, 8))
    return ov.filter(ImageFilter.GaussianBlur(22))


def girl_motion(t, p):
    ov = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(ov)
    for k in range(2):
        ph = (p * 3 + k / 2) % 1.0
        rw = 150 + ph * 46
        rh = 20 + ph * 12
        al = int(58 * (1 - ph))
        d.ellipse((GIRL_X + 156 - rw, GIRL_Y + 322 - rh,
                   GIRL_X + 156 + rw, GIRL_Y + 322 + rh),
                  fill=(48, 200, 255, max(3, al)))
    d.ellipse((GIRL_X + 96, GIRL_Y + 300, GIRL_X + 216, GIRL_Y + 338),
              fill=(0, 0, 0, 90))
    gx = GIRL_X + GIRL_SIZE[0] * 0.5
    gy = GIRL_Y + GIRL_SIZE[1] * 0.44
    for rad, speed, ph0, col in [(188, 1.0, 0.2, (156, 242, 255)),
                                 (216, -2.0, 2.3, (205, 156, 255)),
                                 (240, 3.0, 4.4, (255, 184, 236))]:
        a = math.tau * speed * p + ph0
        px = gx + math.cos(a) * rad
        py = gy + math.sin(a) * rad * 0.72
        d.ellipse((px - 2.6, py - 2.6, px + 2.6, py + 2.6), fill=(*col, 185))
        d.ellipse((px - 8, py - 8, px + 8, py + 8), outline=(*col, 48), width=1)
    return ov.filter(ImageFilter.GaussianBlur(7))


def shooting(dt, x0, y0, vx, vy, life):
    ov = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    glow = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(ov)
    gd = ImageDraw.Draw(glow)
    x = x0 + vx * dt
    y = y0 + vy * dt
    fade = max(0.0, 1.0 - abs(dt - life * 0.3) / life)
    for k in range(40):
        f = k / 39.0
        tx = x - vx * 0.020 * k
        ty = y - vy * 0.020 * k
        al = int(225 * (1 - f) * fade)
        if al <= 0:
            continue
        d.line((tx, ty, tx - vx * 0.024, ty - vy * 0.024),
               fill=(214, 250, 255, al), width=max(1, int(4 * (1 - f))))
        gd.line((tx, ty, tx - vx * 0.024, ty - vy * 0.024),
                fill=(70, 200, 255, int(al * 0.25)), width=max(2, int(12 * (1 - f))))
    for rr, aa in [(14, 70), (9, 120), (4, 230)]:
        d.ellipse((x - rr, y - rr, x + rr, y + rr), fill=(120, 230, 255, aa))
        gd.ellipse((x - rr, y - rr, x + rr, y + rr), fill=(90, 210, 255, int(aa * 0.5)))
    d.ellipse((x - 2, y - 2, x + 2, y + 2), fill=(255, 255, 255, 255))
    return Image.alpha_composite(glow.filter(ImageFilter.GaussianBlur(5)),
                                 ov.filter(ImageFilter.GaussianBlur(0.8)))


# ---------------------------------------------------------------- compose
BASE = AUR = AUR_NP = HUD = TITLE = BUTTON = None


def init_scene():
    global BASE, AUR, AUR_NP, HUD, TITLE, BUTTON
    load_girl_sources()
    BASE = build_background()
    AUR = build_aurora()
    AUR_NP = np.asarray(AUR).copy()
    HUD = build_hud()
    TITLE = build_title()
    BUTTON, _ = build_button()


def compose(n):
    t = n / FPS
    p = n / N
    frame = BASE.copy()

    # drifting aurora
    arr = np.roll(AUR_NP, int(30 * math.sin(math.tau * p)), axis=1)
    arr = np.roll(arr, int(9 * math.sin(math.tau * 2 * p)), axis=0)
    af = 0.54 + 0.24 * math.sin(math.tau * 2 * p) + 0.06 * math.sin(math.tau * 5 * p)
    arr[..., 3] = np.clip(arr[..., 3].astype(np.float32) * af, 0, 255).astype(np.uint8)
    frame = Image.alpha_composite(frame, Image.fromarray(arr, "RGBA"))

    frame = Image.alpha_composite(frame, star_layer(p))
    frame = Image.alpha_composite(frame, core_layer(t, p))
    frame = Image.alpha_composite(frame, sweep_layer(p))
    frame = Image.alpha_composite(frame, hud_motion(t, p))

    # dancing girl (GIF plays 1:1 across the 27.5 s loop)
    if GIRL_N:
        frame = Image.alpha_composite(frame, girl_motion(t, p))
        sprite = girl_sprite(n // 3)
        if sprite is not None:
            frame.alpha_composite(sprite, (GIRL_X, GIRL_Y))

    # recurring shooting stars
    for start, x0, y0, vx, vy, life in SHOOTERS:
        dt = t - start
        if 0 <= dt <= life:
            frame = Image.alpha_composite(frame, shooting(dt, x0, y0, vx, vy, life))

    frame = Image.alpha_composite(frame, TITLE)
    frame = Image.alpha_composite(frame, HUD)
    # static gold button is composited last -> pixel-identical in every frame
    frame = Image.alpha_composite(frame, BUTTON)
    return frame


# ---------------------------------------------------------------- svg
def svg_escape(s):
    return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")


def build_svg():
    # embed one girl sprite (poster frame)
    sprite = girl_sprite(40)
    buf = io.BytesIO()
    sprite.save(buf, "PNG", optimize=True)
    girl_b64 = base64.b64encode(buf.getvalue()).decode("ascii")

    # star field for SVG: deterministic subset of the same field
    star_groups = {i: [] for i in range(5)}
    for idx, (x, y, r, base_a, ph, cyc, ti) in enumerate(STARS[:520]):
        tint = "#%02x%02x%02x" % STAR_TINTS[ti]
        rr = max(0.6, round(float(r), 2))
        op = round(min(0.95, 0.18 + base_a / 255.0 * 0.72), 2)
        star_groups[idx % 5].append(
            f'<circle cx="{x:.1f}" cy="{y:.1f}" r="{rr}" fill="{tint}" opacity="{op}"/>')
    stars_svg = []
    delays = [-0.4, -1.7, -2.9, -0.9, -2.3]
    for g in range(5):
        stars_svg.append(
            f'<g class="tw{g + 1}" style="animation-delay:{delays[g]}s">' +
            "".join(star_groups[g]) + "</g>")
    stars_svg = "\n".join(stars_svg)

    # bright sparkles
    sparks = []
    for x, y, s in [(95, 232, 8), (700, 150, 5), (980, 300, 6), (845, 560, 5),
                    (120, 950, 4), (690, 1015, 4), (1000, 620, 4), (470, 120, 4)]:
        sparks.append(
            f'<path d="M{x} {y - s * 2.4} L{x + s * .34} {y - s * .34} L{x + s * 2.4} {y} '
            f'L{x + s * .34} {y + s * .34} L{x} {y + s * 2.4} L{x - s * .34} {y + s * .34} '
            f'L{x - s * 2.4} {y} L{x - s * .34} {y - s * .34} Z" '
            f'fill="#d8f6ff" opacity="{0.35 + (s % 3) * 0.12:.2f}"/>')
    sparks = "\n".join(sparks)

    # constellation in the mid-right gap
    cpts = [(742, 470), (812, 430), (884, 486), (952, 448), (1008, 512),
            (900, 566), (806, 552), (760, 606)]
    clines = []
    for a, b in [(0, 1), (1, 2), (2, 3), (3, 4), (2, 5), (5, 6), (6, 7), (1, 6)]:
        clines.append(f'<line x1="{cpts[a][0]}" y1="{cpts[a][1]}" '
                      f'x2="{cpts[b][0]}" y2="{cpts[b][1]}" '
                      f'stroke="#58cfff" stroke-width="1" opacity=".16"/>')
    cnodes = "".join(
        f'<circle cx="{x}" cy="{y}" r="2.5" fill="#c8f4ff" opacity=".8"/>'
        f'<circle cx="{x}" cy="{y}" r="7" fill="none" stroke="#62d4ff" stroke-width=".8" opacity=".25"/>'
        for x, y in cpts)
    constellation = "\n".join(clines) + cnodes

    # core satellites (static positions, group rotates)
    sat = []
    for R, phase, col in [(196, 20, "#b0f6ff"), (172, 145, "#a0b2ff"), (146, 265, "#ffaeec")]:
        a = math.radians(phase)
        x = math.cos(a) * R
        y = math.sin(a) * R * 0.46
        sat.append(f'<circle cx="{x:.1f}" cy="{y:.1f}" r="4.6" fill="{col}"/>'
                   f'<circle cx="{x:.1f}" cy="{y:.1f}" r="12" fill="none" stroke="{col}" '
                   f'stroke-width="1" opacity=".28"/>')
    sat = "\n".join(sat)

    # 4-point core star path
    def spark_path(long, short):
        return (f"M0 {-long} L{short * .32:.1f} {-short * .32:.1f} L{long} 0 "
                f"L{short * .32:.1f} {short * .32:.1f} L0 {long} "
                f"L{-short * .32:.1f} {short * .32:.1f} L{-long} 0 "
                f"L{-short * .32:.1f} {-short * .32:.1f} Z")

    svg = f'''<?xml version="1.0" encoding="UTF-8"?>
<svg xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink"
     width="1080" height="1080" viewBox="0 0 1080 1080" role="img"
     aria-labelledby="bannerTitle bannerDesc">
  <title id="bannerTitle">Starlight Ports — ColorOS 17 for Redmi Note 10 Pro Max (sweetin)</title>
  <desc id="bannerDesc">Animated space banner. The gold Developer button opens https://github.com/starlightmii</desc>
  <defs>
    <linearGradient id="bg" x1="0" y1="0" x2="0" y2="1">
      <stop offset="0" stop-color="#02040d"/><stop offset=".58" stop-color="#070f28"/>
      <stop offset="1" stop-color="#0d061e"/>
    </linearGradient>
    <radialGradient id="neb1"><stop offset="0" stop-color="#00aaff" stop-opacity=".40"/>
      <stop offset="1" stop-color="#004a9e" stop-opacity="0"/></radialGradient>
    <radialGradient id="neb2"><stop offset="0" stop-color="#7a2cff" stop-opacity=".36"/>
      <stop offset="1" stop-color="#3a126e" stop-opacity="0"/></radialGradient>
    <radialGradient id="neb3"><stop offset="0" stop-color="#ff2c9a" stop-opacity=".22"/>
      <stop offset="1" stop-color="#6a125e" stop-opacity="0"/></radialGradient>
    <linearGradient id="mw" x1="0" x2="1">
      <stop offset="0" stop-color="#3a5a9a" stop-opacity="0"/>
      <stop offset=".35" stop-color="#6a78c8" stop-opacity=".24"/>
      <stop offset=".55" stop-color="#c0a8ff" stop-opacity=".18"/>
      <stop offset="1" stop-color="#3a5a9a" stop-opacity="0"/></linearGradient>
    <linearGradient id="aur1" x1="0" x2="1">
      <stop offset="0" stop-color="#00b4ff" stop-opacity="0"/>
      <stop offset=".45" stop-color="#00d4ff" stop-opacity=".20"/>
      <stop offset="1" stop-color="#8a50ff" stop-opacity="0"/></linearGradient>
    <linearGradient id="aur2" x1="0" x2="1">
      <stop offset="0" stop-color="#8a50ff" stop-opacity="0"/>
      <stop offset=".5" stop-color="#ff50cc" stop-opacity=".13"/>
      <stop offset="1" stop-color="#00b4ff" stop-opacity="0"/></linearGradient>
    <linearGradient id="titleGrad" x1="84" y1="0" x2="764" y2="0"
        gradientUnits="userSpaceOnUse">
      <stop offset="0" stop-color="#84eeff"/><stop offset=".55" stop-color="#b6c8ff"/>
      <stop offset="1" stop-color="#ce9aff"/></linearGradient>
    <linearGradient id="gold" x1="0" y1="898" x2="0" y2="998"
        gradientUnits="userSpaceOnUse">
      <stop offset="0" stop-color="#fff0b6"/><stop offset=".45" stop-color="#f7cd68"/>
      <stop offset="1" stop-color="#e29e34"/></linearGradient>
    <linearGradient id="glass" x1="0" y1="0" x2="0" y2="1">
      <stop offset="0" stop-color="#06101f" stop-opacity=".86"/>
      <stop offset="1" stop-color="#030914" stop-opacity=".70"/></linearGradient>
    <radialGradient id="aura"><stop offset="0" stop-color="#36c6ff" stop-opacity=".44"/>
      <stop offset="1" stop-color="#36c6ff" stop-opacity="0"/></radialGradient>
    <radialGradient id="vig" cx=".5" cy=".5" r=".72">
      <stop offset=".62" stop-color="#000" stop-opacity="0"/>
      <stop offset="1" stop-color="#000" stop-opacity=".52"/></radialGradient>
    <filter id="soft" x="-40%" y="-40%" width="180%" height="180%">
      <feGaussianBlur stdDeviation="34"/></filter>
    <filter id="soft2" x="-40%" y="-40%" width="180%" height="180%">
      <feGaussianBlur stdDeviation="10"/></filter>
    <filter id="glow" x="-30%" y="-60%" width="160%" height="220%">
      <feGaussianBlur stdDeviation="18"/></filter>
    <style>
      .tw1,.tw2,.tw3,.tw4,.tw5 {{ animation: tw 3.2s ease-in-out infinite; }}
      @keyframes tw {{ 0%,100% {{ opacity:.32 }} 50% {{ opacity:1 }} }}
      .orbit {{ animation: spin 27.5s linear infinite; transform-origin: 300px 660px; }}
      .orbitr {{ animation: spin 27.5s linear infinite reverse; transform-origin: 300px 660px; }}
      @keyframes spin {{ to {{ transform: rotate(360deg) }} }}
      a:hover .pill {{ filter: brightness(1.12); }}
      a:active .pill {{ filter: brightness(.94); }}
      a {{ cursor: pointer; }}
    </style>
  </defs>

  <rect width="1080" height="1080" fill="url(#bg)"/>
  <ellipse cx="170" cy="735" rx="500" ry="480" fill="url(#neb1)" filter="url(#soft)"/>
  <ellipse cx="915" cy="250" rx="480" ry="430" fill="url(#neb2)" filter="url(#soft)"/>
  <ellipse cx="1015" cy="935" rx="330" ry="300" fill="url(#neb3)" filter="url(#soft)"/>
  <rect x="-310" y="420" width="1700" height="250" fill="url(#mw)"
        transform="rotate(-42 540 540)" filter="url(#soft)"/>
  <path d="M-80 760 C 220 620, 520 560, 760 470 S 1080 360, 1160 300"
        fill="none" stroke="url(#aur1)" stroke-width="46" opacity=".55" filter="url(#soft)"/>
  <path d="M-80 560 C 240 640, 560 470, 820 520 S 1060 610, 1160 560"
        fill="none" stroke="url(#aur2)" stroke-width="38" opacity=".5" filter="url(#soft)"/>

  <g opacity=".05" stroke="#8ab4e8" stroke-width="1">
    <path d="M0 90H1080M0 180H1080M0 270H1080M0 360H1080M0 450H1080M0 540H1080M0 630H1080M0 720H1080M0 810H1080M0 900H1080M0 990H1080"/>
    <path d="M90 0V1080M180 0V1080M270 0V1080M360 0V1080M450 0V1080M540 0V1080M630 0V1080M720 0V1080M810 0V1080M900 0V1080M990 0V1080"/>
  </g>
  <g fill="none" stroke="#5ac8ff" opacity=".10">
    <ellipse cx="300" cy="660" rx="250" ry="250"/>
    <ellipse cx="300" cy="660" rx="330" ry="330"/>
    <ellipse cx="300" cy="660" rx="410" ry="410"/>
  </g>

  {stars_svg}
  {sparks}
  {constellation}

  <g transform="translate(300 660)">
    <circle r="150" fill="#2fc8ff" opacity=".07" filter="url(#soft2)"/>
    <g class="orbit">
      <g transform="rotate(-20)">
        <ellipse rx="196" ry="90" fill="none" stroke="#46cdff" stroke-width="2" opacity=".28"/>
        <ellipse rx="172" ry="79" fill="none" stroke="#9664ff" stroke-width="2" opacity=".24"/>
        <ellipse rx="146" ry="67" fill="none" stroke="#5ae1ff" stroke-width="1" opacity=".18"/>
        <path d="M-190 -24 A 196 90 0 0 1 -110 -74" fill="none" stroke="#a0f5ff" stroke-width="3" opacity=".7"/>
        <path d="M120 68 A 172 79 0 0 0 168 18" fill="none" stroke="#bea0ff" stroke-width="3" opacity=".6"/>
      </g>
      {sat}
    </g>
    <g class="orbitr" opacity=".8">
      {"".join(f'<line x1="0" y1="-212" x2="0" y2="-{228 if i % 6 == 0 else 220}" stroke="#8ceaff" stroke-width="1" opacity="{0.32 if i % 6 == 0 else 0.14}" transform="rotate({i * 5})"/>' for i in range(72))}
    </g>
    <circle r="128" fill="none" stroke="#78e4ff" stroke-width="1" opacity=".3">
      <animate attributeName="r" values="112;236" dur="4.58s" repeatCount="indefinite"/>
      <animate attributeName="opacity" values=".38;0" dur="4.58s" repeatCount="indefinite"/>
    </circle>
    <circle r="112" fill="none" stroke="#78e4ff" stroke-width="1" opacity=".25">
      <animate attributeName="r" values="112;236" dur="4.58s" begin="1.53s" repeatCount="indefinite"/>
      <animate attributeName="opacity" values=".38;0" dur="4.58s" begin="1.53s" repeatCount="indefinite"/>
    </circle>
    <g>
      <animateTransform attributeName="transform" type="rotate" from="0" to="360" dur="27.5s" repeatCount="indefinite"/>
      {"".join(f'<circle cx="{math.cos(math.radians(i * 5.3)) * (96 + (i % 9) * 11):.1f}" cy="{math.sin(math.radians(i * 5.3)) * (96 + (i % 9) * 11) * 0.62:.1f}" r="1.5" fill="{"#d2aaff" if i % 3 else "#9bedff"}" opacity=".55"/>' for i in range(68))}
    </g>
    <path d="{spark_path(148, 22)}" fill="#78e1ff" opacity=".82"/>
    <path d="{spark_path(112, 15)}" fill="#d7faff" opacity=".92"/>
    <path d="{spark_path(74, 10)}" fill="#ffffff"/>
    <circle r="9" fill="#fff"/>
    <circle r="20" fill="none" stroke="#bef4ff" stroke-width="2" opacity=".6"/>
    <g stroke="#bef2ff" stroke-width="1" opacity=".24">
      <path d="M22 0H112M-22 0H-112M0 22V112M0 -22V-112"/>
    </g>
  </g>

  <g transform="translate(730 676)">
    <ellipse cx="156" cy="330" rx="160" ry="34" fill="url(#aura)">
      <animate attributeName="rx" values="150;196;150" dur="9.17s" repeatCount="indefinite"/>
    </ellipse>
    <ellipse cx="156" cy="330" rx="70" ry="12" fill="#000" opacity=".35"/>
    <image x="0" y="0" width="312" height="330" href="data:image/png;base64,{girl_b64}"
           xlink:href="data:image/png;base64,{girl_b64}"/>
  </g>

  <!-- glass HUD -->
  <g font-family="JetBrains Mono, DejaVu Sans Mono, monospace">
    <rect x="52" y="46" width="424" height="126" rx="24" fill="url(#glass)"
          stroke="#48d6ff" stroke-opacity=".55" stroke-width="2"/>
    <rect x="59" y="53" width="410" height="112" rx="19" fill="none"
          stroke="#7e70ff" stroke-opacity=".22"/>
    <path d="M76 160H452" stroke="#41cdff" stroke-opacity=".26"/>
    <text x="70" y="86" font-size="30" fill="#79f0ff">&lt;/&gt;</text>
    <text x="132" y="82" font-size="20" fill="#c2f6ff" letter-spacing="1">STARLIGHT // DEVELOPER</text>
    <text x="132" y="114" font-size="20" fill="#e7c2ff" letter-spacing="1">github.com/starlightmii</text>
    <path d="M70 126H452" stroke="#41cdff" stroke-opacity=".26"/>
    <text x="70" y="146" font-size="12" fill="#8cdaf2" letter-spacing="2">TAP DEVELOPER TO CONNECT</text>
    <circle cx="454" cy="68" r="4" fill="#70ffc1">
      <animate attributeName="opacity" values="1;.35;1" dur="1.4s" repeatCount="indefinite"/>
    </circle>
    <circle cx="454" cy="68" r="8" fill="none" stroke="#70ffc1" stroke-opacity=".25"/>

    <rect x="742" y="46" width="286" height="74" rx="22" fill="url(#glass)"
          stroke="#aa70ff" stroke-opacity=".42"/>
    <text x="762" y="78" font-size="17" font-weight="700" fill="#c4deff">SWEETIN // COS 17</text>
    <text x="762" y="101" font-size="12" fill="#a4e2ff">STARLINK BUILD 3.0</text>
    <circle cx="994" cy="76" r="6" fill="#70ffc1"/>
    <circle cx="1016" cy="74" r="4" fill="#ffc45c"/>
  </g>

  <!-- title block -->
  <g font-family="DejaVu Sans, Inter, sans-serif">
    <text x="86" y="210" font-family="JetBrains Mono, monospace" font-size="16"
          fill="#6ee4ff" letter-spacing="3">// DEEP SPACE OTA</text>
    <path d="M86 218H306" stroke="#54c8ff" stroke-opacity=".24"/>
    <text x="84" y="300" font-size="82" font-weight="700" fill="url(#titleGrad)"
          filter="url(#soft2)">Starlight Ports</text>
    <text x="84" y="300" font-size="82" font-weight="700" fill="url(#titleGrad)">Starlight Ports</text>
    <path d="M86 326H516" stroke="#78e2ff" stroke-opacity=".42"/>
    <circle cx="517" cy="326" r="3" fill="#d2b4ff"/>
    <text x="86" y="366" font-size="27" fill="#aed0ee">ColorOS 17 · Redmi Note 10 Pro Max (sweetin)</text>
    <text x="86" y="394" font-family="JetBrains Mono, monospace" font-size="12"
          fill="#78bee6" letter-spacing="1.6">SM7150 // STARLIGHT PORTS // SWEETIN</text>
  </g>

  <!-- clickable Developer button -->
  <a href="https://github.com/starlightmii" xlink:href="https://github.com/starlightmii"
     target="_blank" rel="noopener noreferrer">
    <title>Developer: Starlight — open https://github.com/starlightmii</title>
    <rect x="86" y="888" width="572" height="120" rx="60" fill="#070b19" opacity=".74"
          stroke="#ffcd6e" stroke-opacity=".22"/>
    <rect x="96" y="898" width="552" height="100" rx="50" fill="#ffc24e"
          opacity=".45" filter="url(#glow)"/>
    <rect class="pill" x="96" y="898" width="552" height="100" rx="50"
          fill="url(#gold)" stroke="#fff9d6" stroke-width="2"/>
    <path d="M146 898 H598 A50 50 0 0 1 598 950 H146 A50 50 0 0 1 146 898 Z"
          fill="#ffffff" opacity=".16"/>
    <rect x="101" y="903" width="542" height="90" rx="45" fill="none"
          stroke="#966016" stroke-opacity=".32"/>
    <text x="138" y="950" font-size="36" font-weight="700" fill="#402606"
          text-anchor="middle" dominant-baseline="middle">★</text>
    <text x="186" y="950" font-size="34" font-weight="700" fill="#341e05"
          dominant-baseline="middle">Developer: Starlight</text>
    <text x="614" y="950" font-size="30" font-weight="700" fill="#4a2c06"
          text-anchor="end" dominant-baseline="middle">→</text>
    <text x="98" y="878" font-family="JetBrains Mono, monospace" font-size="14"
          fill="#ffdc98" letter-spacing="2.4">TAP TO CONNECT</text>
    <rect x="96" y="898" width="552" height="100" rx="50" fill="transparent"/>
  </a>

  <text x="86" y="1052" font-family="JetBrains Mono, monospace" font-size="12"
        fill="#78b9e1" opacity=".55" letter-spacing="1.4">STARLIGHT PORTS // SWEETIN // COS 17</text>
  <rect width="1080" height="1080" fill="url(#vig)" pointer-events="none"/>
  <g fill="none" stroke="#5edeff" stroke-opacity=".4" stroke-width="2" pointer-events="none">
    <path d="M34 92V34H92M988 34H1046V92M1046 988V1046H988M92 1046H34V988"/>
  </g>
</svg>
'''
    (OUT / "starlight_banner.svg").write_text(svg, encoding="utf-8")
    return len(svg)


TAP_NOTE = f"""Starlight banner — Developer button tap region
================================================
Canvas: 1080 x 1080 (starlight_banner.mp4 and starlight_banner.png)

Primary pill (gold, visible):
  x = {BTN[0]}
  y = {BTN[1]}
  w = {BTN[2]}
  h = {BTN[3]}
  => left {BTN[0]}, top {BTN[1]}, right {BTN[0] + BTN[2]}, bottom {BTN[1] + BTN[3]}

Padded touch target (dark socket, recommended for Android hit-testing / a11y 48dp+):
  x = {BTN_PAD[0]}
  y = {BTN_PAD[1]}
  w = {BTN_PAD[2]}
  h = {BTN_PAD[3]}

URL: {URL}
SVG: <a href="{URL}" target="_blank"> wraps the button group.

The button layer is composited last and is static in every video frame, so the
gold pixel mask does not move.
"""


def main():
    preview = "--preview" in sys.argv
    print("loading scene ...", flush=True)
    init_scene()
    tmp = Path("/tmp/slb"); tmp.mkdir(parents=True, exist_ok=True)
    if preview:
        compose(120).convert("RGB").save(tmp / "preview.png")
        print("preview ->", tmp / "preview.png")
        return

    (OUT / "starlight_banner_tapregion.txt").write_text(TAP_NOTE, encoding="utf-8")
    n_svg = build_svg()
    print("svg bytes", n_svg, flush=True)

    mp4 = OUT / "starlight_banner.mp4"
    log = tmp / "ffmpeg.log"
    proc = subprocess.Popen([
        "ffmpeg", "-y", "-f", "rawvideo", "-pix_fmt", "rgb24", "-s", f"{W}x{H}",
        "-r", str(FPS), "-i", "-", "-an", "-c:v", "libx264", "-profile:v", "high",
        "-level", "4.0", "-preset", "slow", "-crf", "16", "-g", "60",
        "-pix_fmt", "yuv420p", "-movflags", "+faststart", str(mp4)],
        stdin=subprocess.PIPE, stdout=subprocess.DEVNULL,
        stderr=open(log, "wb"))
    for n in range(N):
        frame = compose(n)
        if n == 120:
            frame.convert("RGB").save(OUT / "starlight_banner.png", "PNG", optimize=True)
        proc.stdin.write(frame.convert("RGB").tobytes())
        if n % 50 == 0:
            print(f"frame {n}/{N}", flush=True)
    proc.stdin.close()
    rc = proc.wait()
    print("ffmpeg rc", rc, "log", log)
    if rc != 0:
        raise SystemExit(f"ffmpeg failed, see {log}")


if __name__ == "__main__":
    main()
