#!/usr/bin/env python3
from pathlib import Path
import math
import random

import numpy as np
from PIL import Image, ImageDraw, ImageFilter, ImageFont

W, H = 864, 576
OUT = Path(__file__).resolve().parent.parent / "module" / "banner.png"

FONT_BOLD = "/usr/share/fonts/TTF/DejaVuSans-Bold.ttf"
FONT_REGULAR = "/usr/share/fonts/TTF/DejaVuSans.ttf"
FONT_MONO = "/usr/share/fonts/TTF/JetBrainsMonoNerdFont-Bold.ttf"

random.seed(20261028)
rng = np.random.default_rng(20261028)

yy, xx = np.mgrid[0:H, 0:W].astype(np.float32)

bg = np.zeros((H, W, 3), dtype=np.float32)
top = np.array([3, 5, 14], dtype=np.float32)
bottom = np.array([11, 7, 26], dtype=np.float32)
t = (yy / (H - 1))[..., None]
bg = top * (1.0 - t) + bottom * t

def glow(cx, cy, radius, color, strength):
    d2 = (xx - cx) ** 2 + (yy - cy) ** 2
    g = np.exp(-d2 / (2.0 * radius * radius)) * strength
    return g[..., None] * np.array(color, dtype=np.float32)[None, None, :]

bg += glow(206, 282, 210, (0, 86, 165), 0.36)
bg += glow(206, 282, 120, (0, 182, 255), 0.34)
bg += glow(310, 360, 190, (91, 36, 180), 0.22)
bg += glow(700, 80, 240, (0, 54, 110), 0.15)
bg += glow(790, 520, 180, (70, 20, 120), 0.14)

for i in range(9):
    y0 = int(rng.integers(40, H - 40))
    amp = rng.uniform(4, 14)
    phase = rng.uniform(0, math.tau)
    alpha = rng.uniform(0.008, 0.022)
    curve = (np.sin(xx / W * math.tau * rng.uniform(0.7, 1.6) + phase) * amp + y0)
    band = np.exp(-((yy - curve) ** 2) / (2.0 * rng.uniform(24, 60) ** 2))
    color = np.array([20, 80, 130] if i % 2 else [60, 30, 110], dtype=np.float32)
    bg += band[..., None] * color[None, None, :] * alpha

for x in range(0, W, 48):
    bg[:, x:x + 1, :] += 2.2
for y in range(0, H, 48):
    bg[y:y + 1, :, :] += 2.2

img = Image.fromarray(np.clip(bg, 0, 255).astype(np.uint8), "RGB").convert("RGBA")

stars = Image.new("RGBA", (W, H), (0, 0, 0, 0))
sd = ImageDraw.Draw(stars)
for _ in range(230):
    x = rng.uniform(0, W)
    y = rng.uniform(0, H)
    edge = min(x / W, 1 - x / W, y / H, 1 - y / H)
    r = rng.uniform(0.35, 1.35)
    a = int(rng.uniform(28, 150) * (0.45 + edge))
    tint = random.choice([(190, 235, 255), (210, 205, 255), (255, 255, 255), (140, 225, 255)])
    sd.ellipse((x - r, y - r, x + r, y + r), fill=(*tint, a))

for _ in range(12):
    x = rng.uniform(30, 360)
    y = rng.uniform(30, H - 30)
    s = rng.uniform(2.0, 4.5)
    a = int(rng.uniform(80, 170))
    sd.line((x - s, y, x + s, y), fill=(170, 235, 255, a), width=1)
    sd.line((x, y - s, x, y + s), fill=(170, 235, 255, a), width=1)

stars = stars.filter(ImageFilter.GaussianBlur(0.25))
img = Image.alpha_composite(img, stars)

orb = Image.new("RGBA", (W, H), (0, 0, 0, 0))
od = ImageDraw.Draw(orb)
cx, cy = 206, 282

for radius, color, width, start, end in [
    (168, (31, 145, 210, 40), 1, 0, 360),
    (151, (90, 218, 255, 90), 2, 205, 335),
    (151, (134, 89, 255, 85), 2, 15, 150),
    (134, (63, 198, 255, 125), 4, 192, 318),
    (134, (150, 91, 255, 120), 4, 8, 142),
    (117, (152, 232, 255, 100), 1, 0, 360),
    (104, (116, 83, 218, 70), 1, 0, 360),
]:
    od.arc((cx - radius, cy - radius, cx + radius, cy + radius), start, end, fill=color, width=width)

for angle in range(0, 360, 30):
    a = math.radians(angle)
    r0, r1 = 151, 166 if angle % 60 == 0 else 158
    x0, y0 = cx + math.cos(a) * r0, cy + math.sin(a) * r0
    x1, y1 = cx + math.cos(a) * r1, cy + math.sin(a) * r1
    od.line((x0, y0, x1, y1), fill=(124, 222, 255, 95), width=1)

for angle in (18, 102, 198, 286):
    a = math.radians(angle)
    r = 139
    px, py = cx + math.cos(a) * r, cy + math.sin(a) * r
    od.ellipse((px - 3, py - 3, px + 3, py + 3), fill=(180, 242, 255, 220))
    od.ellipse((px - 7, py - 7, px + 7, py + 7), outline=(90, 210, 255, 90), width=1)

def four_point_star(draw, x, y, long, short, fill):
    pts = [
        (x, y - long), (x + short * 0.38, y - short * 0.38),
        (x + long, y), (x + short * 0.38, y + short * 0.38),
        (x, y + long), (x - short * 0.38, y + short * 0.38),
        (x - long, y), (x - short * 0.38, y - short * 0.38),
    ]
    draw.polygon(pts, fill=fill)

four_point_star(od, cx, cy, 84, 18, (135, 232, 255, 255))
four_point_star(od, cx, cy, 52, 11, (235, 252, 255, 255))
four_point_star(od, cx, cy, 26, 6, (255, 255, 255, 255))

for x, y, s in [(92, 176, 5), (315, 222, 4), (265, 390, 3), (138, 427, 3), (342, 344, 2)]:
    four_point_star(od, x, y, s * 2.4, s * 0.7, (170, 236, 255, 190))

for p0, p1 in [((92, 176), (138, 427)), ((138, 427), (265, 390)), ((265, 390), (315, 222)), ((315, 222), (342, 344))]:
    od.line((*p0, *p1), fill=(105, 205, 255, 42), width=1)

glow_orb = orb.filter(ImageFilter.GaussianBlur(12))
img = Image.alpha_composite(img, glow_orb)
img = Image.alpha_composite(img, orb.filter(ImageFilter.GaussianBlur(1.1)))

panel = Image.new("RGBA", (W, H), (0, 0, 0, 0))
pd = ImageDraw.Draw(panel)
pd.rounded_rectangle((372, 76, 824, 500), radius=22, fill=(4, 9, 22, 150), outline=(83, 200, 255, 38), width=1)
pd.line((386, 108, 386, 442), fill=(77, 213, 255, 70), width=1)
pd.line((386, 108, 438, 108), fill=(77, 213, 255, 150), width=2)
pd.line((386, 442, 470, 442), fill=(148, 91, 255, 130), width=1)
pd.line((700, 0, 864, 142), fill=(51, 183, 255, 55), width=1)
pd.line((756, 0, 864, 90), fill=(51, 183, 255, 30), width=1)
pd.line((0, 520, 206, 576), fill=(122, 72, 220, 38), width=1)
img = Image.alpha_composite(img, panel)

def font(path, size):
    return ImageFont.truetype(path, size)

def spaced_width(draw, text, fnt, spacing):
    return sum(draw.textlength(ch, font=fnt) for ch in text) + spacing * (len(text) - 1)

def draw_spaced(draw, xy, text, fnt, fill, spacing):
    x, y = xy
    for ch in text:
        draw.text((x, y), ch, font=fnt, fill=fill)
        x += draw.textlength(ch, font=fnt) + spacing

def gradient_mask(text, fnt, spacing, size, start, end):
    tmp = Image.new("RGBA", size, (0, 0, 0, 0))
    td = ImageDraw.Draw(tmp)
    draw_spaced(td, (0, 0), text, fnt, (255, 255, 255, 255), spacing)
    bbox = tmp.getbbox()
    if bbox is None:
        return tmp
    tmp = tmp.crop(bbox)
    mask = tmp.getchannel("A")
    grad = Image.new("RGBA", tmp.size, (0, 0, 0, 0))
    ga = np.zeros((tmp.size[1], tmp.size[0], 4), dtype=np.uint8)
    gx = np.linspace(0, 1, tmp.size[0])[None, :]
    for i in range(3):
        ga[..., i] = (start[i] * (1 - gx) + end[i] * gx).astype(np.uint8)
    ga[..., 3] = 255
    grad = Image.fromarray(ga, "RGBA")
    out = Image.new("RGBA", tmp.size, (0, 0, 0, 0))
    out.paste(grad, (0, 0), mask)
    return out

text = Image.new("RGBA", (W, H), (0, 0, 0, 0))
td = ImageDraw.Draw(text)

eyebrow = font(FONT_MONO, 17)
draw_spaced(td, (398, 122), "STARLIGHT PORTS", eyebrow, (113, 230, 255, 245), 2.2)
td.text((398, 154), "//", font=font(FONT_MONO, 13), fill=(130, 96, 255, 180))
td.text((424, 154), "SWEETIN PORT", font=font(FONT_MONO, 13), fill=(145, 170, 196, 200))

title_font = font(FONT_BOLD, 66)
title = gradient_mask("STARLIGHT", title_font, 1.2, (W, H), (142, 241, 255), (196, 148, 255))
title_glow = title.filter(ImageFilter.GaussianBlur(9))
tg = Image.new("RGBA", title_glow.size, (0, 0, 0, 0))
tg.paste((76, 208, 255, 95), (0, 0), title_glow.getchannel("A"))
text.alpha_composite(tg, (396, 186))
text.alpha_composite(title, (396, 186))

sub_font = font(FONT_BOLD, 39)
td.text((398, 288), "ColorOS 17", font=sub_font, fill=(236, 243, 255, 255))

ims_font = font(FONT_BOLD, 32)
ims = gradient_mask("IMS / VoLTE", ims_font, 1.0, (W, H), (104, 227, 255), (167, 132, 255))
text.alpha_composite(ims, (398, 340))

body = font(FONT_REGULAR, 17)
td.text((398, 394), "HIDL fallback  ·  dual-SIM  ·  KSU Next", font=body, fill=(151, 172, 195, 235))
td.text((398, 420), "SM7150  ·  Android 17  ·  2026", font=body, fill=(115, 137, 166, 210))

chip_font = font(FONT_MONO, 13)
pd = ImageDraw.Draw(text)
pd.rounded_rectangle((398, 455, 533, 484), radius=14, fill=(18, 46, 70, 150), outline=(74, 211, 255, 100), width=1)
td.text((414, 463), "IMS RADIO / HIDL", font=chip_font, fill=(132, 231, 255, 235))
pd.rounded_rectangle((543, 455, 640, 484), radius=14, fill=(33, 24, 62, 160), outline=(146, 95, 255, 90), width=1)
td.text((559, 463), "v1.3", font=chip_font, fill=(195, 169, 255, 235))

td.text((398, 516), "by starlight", font=font(FONT_REGULAR, 15), fill=(124, 145, 174, 190))
td.text((740, 516), "sweetin", font=font(FONT_MONO, 13), fill=(124, 145, 174, 180))

img = Image.alpha_composite(img, text)

corner = Image.new("L", (W, H), 0)
cd = ImageDraw.Draw(corner)
cd.rounded_rectangle((0, 0, W - 1, H - 1), radius=22, fill=255)
black = Image.new("RGBA", (W, H), (0, 0, 0, 255))
img = Image.composite(img, black, corner).convert("RGB")

OUT.parent.mkdir(parents=True, exist_ok=True)
img.save(OUT, "PNG", optimize=True)
print(f"wrote {OUT} ({OUT.stat().st_size} bytes, {img.size[0]}x{img.size[1]})")
