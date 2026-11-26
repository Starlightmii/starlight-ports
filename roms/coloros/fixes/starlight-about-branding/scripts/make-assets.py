#!/usr/bin/env python3
from pathlib import Path
import math, random, subprocess
import numpy as np
from PIL import Image, ImageDraw, ImageFilter, ImageFont

OUT = Path(__file__).resolve().parent.parent / "assets"
OUT.mkdir(parents=True, exist_ok=True)
GIRL_GIF = OUT / "huiyeji.gif"
GIRL_SIZE = (320, 339)
GIRL_X = 760
GIRL_Y = 715
GIRL_FPS = 10.0
W = H = 1080
random.seed(20261028)
rng = np.random.default_rng(20261028)

FONT_BOLD = "/usr/share/fonts/TTF/DejaVuSans-Bold.ttf"
FONT_MONO = "/usr/share/fonts/TTF/JetBrainsMonoNerdFont-Bold.ttf"

yy, xx = np.mgrid[0:H, 0:W].astype(np.float32)

def glow_arr(cx, cy, radius, color, strength):
    d2 = (xx - cx) ** 2 + (yy - cy) ** 2
    return (np.exp(-d2 / (2.0 * radius * radius)) * strength)[..., None] * np.array(color, dtype=np.float32)[None, None, :]

# base gradient
bg = np.zeros((H, W, 3), dtype=np.float32)
top = np.array([2, 4, 12], dtype=np.float32)
bottom = np.array([10, 6, 24], dtype=np.float32)
t = (yy / (H - 1))[..., None]
bg = top * (1.0 - t) + bottom * t
bg += glow_arr(190, 800, 440, (0, 62, 145), 0.38)
bg += glow_arr(190, 800, 240, (0, 165, 255), 0.30)
bg += glow_arr(930, 260, 380, (80, 20, 155), 0.27)
bg += glow_arr(980, 940, 300, (120, 25, 135), 0.16)
bg += glow_arr(20, 120, 300, (0, 110, 190), 0.13)

# far nebula bands
for i in range(14):
    y0 = int(rng.integers(50, H - 50))
    amp = rng.uniform(18, 52)
    phase = rng.uniform(0, math.tau)
    alpha = rng.uniform(0.008, 0.022)
    curve = (np.sin(xx / W * math.tau * rng.uniform(0.45, 1.1) + phase) * amp + y0)
    band = np.exp(-((yy - curve) ** 2) / (2.0 * rng.uniform(55, 150) ** 2))
    color = np.array([18, 75, 135] if i % 2 else [62, 25, 120], dtype=np.float32)
    bg += band[..., None] * color[None, None, :] * alpha

# radial light rays from upper right
rays = Image.new("RGBA", (W, H), (0, 0, 0, 0))
rd = ImageDraw.Draw(rays)
for i in range(8):
    x0 = rng.uniform(800, 1120); y0 = rng.uniform(-80, 120)
    rd.polygon([(x0, y0), (x0 - rng.uniform(30, 90), y0), (x0 - rng.uniform(500, 900), H), (x0 - rng.uniform(560, 1000), H)], fill=(58, 180, 255, random.randint(4, 12)))
rays = rays.filter(ImageFilter.GaussianBlur(28))
bg_img = Image.fromarray(np.clip(bg, 0, 255).astype(np.uint8), "RGB").convert("RGBA")
bg_img = Image.alpha_composite(bg_img, rays)

# faint grid
grid = Image.new("RGBA", (W, H), (0, 0, 0, 0))
gd = ImageDraw.Draw(grid)
for x in range(0, W, 60): gd.line((x, 0, x, H), fill=(80, 160, 220, 5), width=1)
for y in range(0, H, 60): gd.line((0, y, W, y), fill=(80, 160, 220, 5), width=1)
gd.line((0, 90, W, 10), fill=(51, 183, 255, 22), width=1)
gd.line((0, 140, W, 60), fill=(51, 183, 255, 12), width=1)
gd.line((0, H-70, W, H-150), fill=(146, 95, 255, 18), width=1)
bg_img = Image.alpha_composite(bg_img, grid)

# static stars
stars = Image.new("RGBA", (W, H), (0, 0, 0, 0))
sd = ImageDraw.Draw(stars)
for _ in range(780):
    x = rng.uniform(0, W); y = rng.uniform(0, H)
    edge = min(x / W, 1 - x / W, y / H, 1 - y / H)
    r = rng.uniform(0.35, 1.8)
    a = int(rng.uniform(20, 155) * (0.30 + edge * 1.2))
    tint = random.choice([(190, 235, 255), (210, 205, 255), (255, 255, 255), (140, 225, 255), (255, 210, 250)])
    sd.ellipse((x-r, y-r, x+r, y+r), fill=(*tint, a))
# constellation network, left/top
pts = [(90, 260), (175, 320), (250, 230), (330, 300), (410, 200), (120, 460), (235, 500), (365, 430), (470, 380), (55, 620)]
for i, p in enumerate(pts):
    for q in pts[i+1:i+3]:
        sd.line((*p, *q), fill=(76, 200, 255, 18), width=1)
for x, y in pts:
    sd.ellipse((x-2.4, y-2.4, x+2.4, y+2.4), fill=(190, 245, 255, 190))
    sd.ellipse((x-7, y-7, x+7, y+7), outline=(80, 210, 255, 45), width=1)
# four point sparkles
def four_point(draw, x, y, long, short, fill):
    draw.polygon([(x, y-long), (x+short*.34, y-short*.34), (x+long, y), (x+short*.34, y+short*.34),
                  (x, y+long), (x-short*.34, y+short*.34), (x-long, y), (x-short*.34, y-short*.34)], fill=fill)
for x, y, s in [(80, 115, 9), (450, 110, 5), (760, 90, 4), (990, 360, 6), (960, 700, 4), (530, 940, 4), (95, 950, 5), (300, 780, 3)]:
    four_point(sd, x, y, s*2.2, s*.6, (180, 240, 255, 140))
stars = stars.filter(ImageFilter.GaussianBlur(0.25))
bg_img = Image.alpha_composite(bg_img, stars)

# aurora ribbons layer (animated later)
aur = Image.new("RGBA", (W, H), (0, 0, 0, 0))
ad = ImageDraw.Draw(aur)
for i in range(7):
    y0 = rng.uniform(40, H-40); amp = rng.uniform(30, 80); phase = rng.uniform(0, math.tau)
    color = [(0, 170, 255, 20), (130, 70, 255, 18), (0, 220, 255, 14), (255, 80, 200, 9)][i % 4]
    points = [(x, y0 + math.sin(x/W*math.tau*rng.uniform(.6,1.4)+phase)*amp) for x in range(-40, W+80, 20)]
    ad.line(points, fill=color, width=random.randint(28, 70), joint="curve")
aur = aur.filter(ImageFilter.GaussianBlur(48))
# mask aurora away from the central text/logo area a bit
mask = Image.new("L", (W, H), 255)
md = ImageDraw.Draw(mask)
md.ellipse((200, 120, 880, 700), fill=90)
mask = mask.filter(ImageFilter.GaussianBlur(90))
aur.putalpha(Image.composite(aur.getchannel("A"), Image.new("L", (W, H), 0), mask))
bg_img = Image.alpha_composite(bg_img, aur)

# orb
orb = Image.new("RGBA", (W, H), (0, 0, 0, 0))
od = ImageDraw.Draw(orb)
cx, cy = 205, 785
for radius, color, width, start, end in [
    (285, (31, 145, 210, 25), 1, 0, 360),
    (255, (90, 218, 255, 65), 2, 195, 340),
    (255, (134, 89, 255, 60), 2, 10, 155),
    (226, (63, 198, 255, 100), 4, 188, 320),
    (226, (150, 91, 255, 90), 4, 5, 145),
    (196, (152, 232, 255, 75), 1, 0, 360),
    (170, (116, 83, 218, 55), 1, 0, 360),
    (145, (90, 210, 255, 40), 1, 0, 360),
]:
    od.arc((cx-radius, cy-radius, cx+radius, cy+radius), start, end, fill=color, width=width)
for angle in range(0, 360, 20):
    a = math.radians(angle); r0, r1 = 255, (282 if angle % 60 == 0 else 268)
    od.line((cx+math.cos(a)*r0, cy+math.sin(a)*r0, cx+math.cos(a)*r1, cy+math.sin(a)*r1), fill=(124, 222, 255, 65), width=1)
for angle in (18, 102, 198, 286):
    a = math.radians(angle); r = 238
    px, py = cx+math.cos(a)*r, cy+math.sin(a)*r
    od.ellipse((px-4, py-4, px+4, py+4), fill=(180, 242, 255, 220))
    od.ellipse((px-11, py-11, px+11, py+11), outline=(90, 210, 255, 65), width=1)
four_point(od, cx, cy, 132, 30, (135, 232, 255, 255))
four_point(od, cx, cy, 84, 18, (235, 252, 255, 255))
four_point(od, cx, cy, 40, 9, (255, 255, 255, 255))
# flare
od.line((cx-190, cy, cx-42, cy), fill=(160, 240, 255, 100), width=2)
od.line((cx+42, cy, cx+190, cy), fill=(160, 240, 255, 100), width=2)
od.line((cx, cy-190, cx, cy-42), fill=(160, 240, 255, 75), width=2)
od.line((cx, cy+42, cx, cy+190), fill=(160, 240, 255, 75), width=2)
orb_glow = orb.filter(ImageFilter.GaussianBlur(18))
bg_img = Image.alpha_composite(bg_img, orb_glow)
bg_img = Image.alpha_composite(bg_img, orb.filter(ImageFilter.GaussianBlur(1.0)))

# inner halo behind wordmark
halo = Image.new("RGBA", (W, H), (0, 0, 0, 0))
hd = ImageDraw.Draw(halo)
for r, color, w in [(245, (110, 215, 255, 26), 1), (278, (166, 110, 255, 20), 1), (315, (90, 180, 255, 12), 1)]:
    hd.ellipse((540-r, 360-r, 540+r, 360+r), outline=color, width=w)
hd.line((255, 360, 825, 360), fill=(110, 220, 255, 24), width=1)
hd.line((540, 70, 540, 650), fill=(166, 110, 255, 18), width=1)
bg_img = Image.alpha_composite(bg_img, halo.filter(ImageFilter.GaussianBlur(2)))

# vignette
vig = Image.new("L", (W, H), 0)
vd = ImageDraw.Draw(vig)
vd.ellipse((-220, -180, W+220, H+180), fill=255)
vig = vig.filter(ImageFilter.GaussianBlur(150))
black = Image.new("RGBA", (W, H), (0, 0, 0, 255))
bg_img = Image.composite(bg_img, black, vig)

FMONO = ImageFont.truetype(FONT_MONO, 21)
FMONO_SM = ImageFont.truetype(FONT_MONO, 14)
FMONO_XS = ImageFont.truetype(FONT_MONO, 12)
FBOLD_SM = ImageFont.truetype(FONT_BOLD, 17)

hud = Image.new("RGBA", (W, H), (0, 0, 0, 0))
hd = ImageDraw.Draw(hud)

hd.rounded_rectangle((52, 46, 476, 172), radius=24,
                     fill=(3, 10, 24, 176), outline=(72, 214, 255, 126), width=2)
hd.rounded_rectangle((59, 53, 469, 165), radius=19,
                     outline=(126, 112, 255, 54), width=1)
hd.line((76, 160, 452, 160), fill=(65, 205, 255, 70), width=1)
hd.text((70, 62), "</>", font=ImageFont.truetype(FONT_MONO, 30), fill=(121, 240, 255, 255))
hd.text((132, 62), "STARLIGHT // DEVELOPER", font=FMONO, fill=(190, 244, 255, 255))
hd.text((132, 94), "github.com/starlightmii", font=FMONO, fill=(231, 194, 255, 255))
hd.line((70, 126, 452, 126), fill=(65, 205, 255, 70), width=1)
hd.text((70, 132), "TAP DEVELOPER TO CONNECT", font=FMONO_XS, fill=(135, 216, 241, 218))
hd.ellipse((450, 64, 458, 72), fill=(112, 255, 193, 232))
hd.ellipse((447, 61, 461, 75), outline=(112, 255, 193, 60), width=1)

hd.rounded_rectangle((W - 338, 46, W - 52, 120), radius=22,
                     fill=(5, 8, 22, 150), outline=(170, 112, 255, 100), width=1)
hd.text((W - 318, 61), "SWEETIN // COS 17", font=FBOLD_SM, fill=(193, 220, 255, 245))
hd.text((W - 318, 86), "STARLINK BUILD 2.0", font=FMONO_XS, fill=(160, 224, 255, 205))
hd.ellipse((W - 78, 70, W - 66, 82), fill=(112, 255, 193, 210))

hd.line((478, 108, 536, 108), fill=(80, 220, 255, 75), width=1)
hd.ellipse((533, 105, 539, 111), fill=(150, 245, 255, 190))
bg_img = Image.alpha_composite(bg_img, hud)
scene = bg_img

girl_gif = None
girl_n = 0
girl_dur = 0.0
if GIRL_GIF.exists():
    girl_gif = Image.open(GIRL_GIF)
    girl_n = getattr(girl_gif, "n_frames", 1)
    girl_dur = girl_n / GIRL_FPS


def girl_layer(index):
    """Compose one transparent GIF frame at the banner's right side."""
    girl_gif.seek(index % girl_n)
    src = girl_gif.convert("RGBA").resize(GIRL_SIZE, Image.Resampling.LANCZOS)
    layer = Image.new("RGBA", (W, H), (0, 0, 0, 0))

    shadow = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    sd = ImageDraw.Draw(shadow)
    sd.ellipse((GIRL_X + 24, GIRL_Y + GIRL_SIZE[1] - 18,
                GIRL_X + GIRL_SIZE[0] - 24, GIRL_Y + GIRL_SIZE[1] + 20),
               fill=(0, 0, 0, 120))
    layer.alpha_composite(shadow.filter(ImageFilter.GaussianBlur(18)))

    aura = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    mask = src.getchannel("A").filter(ImageFilter.GaussianBlur(15))
    aura.paste(Image.new("RGBA", GIRL_SIZE, (65, 205, 255, 105)),
               (GIRL_X, GIRL_Y), mask)
    mask_warm = src.getchannel("A").filter(ImageFilter.GaussianBlur(27))
    aura.paste(Image.new("RGBA", GIRL_SIZE, (255, 140, 95, 48)),
               (GIRL_X, GIRL_Y), mask_warm)
    layer.alpha_composite(aura)

    sparkles = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    spd = ImageDraw.Draw(sparkles)
    for x, y, s in [(732, 900, 5), (1062, 870, 4), (792, 1038, 3), (1042, 1058, 3)]:
        four_point(spd, x, y, s * 2.2, s * 0.6, (180, 240, 255, 115))
    layer.alpha_composite(sparkles.filter(ImageFilter.GaussianBlur(0.3)))

    layer.alpha_composite(src, (GIRL_X, GIRL_Y))
    return layer


if girl_n:
    background = Image.alpha_composite(scene, girl_layer(girl_n - 1))
else:
    background = scene
background.convert("RGB").save(OUT / "background.png", "PNG", optimize=True)

# placeholder
background.convert("RGB").resize((328, 328), Image.Resampling.LANCZOS).save(OUT / "placeholder.png", "PNG", optimize=True)

# logo
LW, LH = 663, 183
def font(path, size): return ImageFont.truetype(path, size)
def draw_spaced(draw, xy, text, fnt, fill, spacing):
    x, y = xy
    for c in text:
        draw.text((x, y), c, font=fnt, fill=fill)
        x += draw.textlength(c, font=fnt) + spacing
logo = Image.new("RGBA", (LW, LH), (0, 0, 0, 0))
size = 100
f = font(FONT_BOLD, size)
tmp = Image.new("L", (LW+40, LH+40), 0); d = ImageDraw.Draw(tmp)
draw_spaced(d, (0, 0), "STARLIGHT", f, 255, 1.5)
bbox = tmp.getbbox(); mask = tmp.crop(bbox)
grad = np.zeros((mask.height, mask.width, 4), dtype=np.uint8)
gx = np.linspace(0, 1, mask.width)[None, :]
start = np.array([142, 241, 255]); end = np.array([198, 148, 255])
for i in range(3): grad[..., i] = (start[i]*(1-gx) + end[i]*gx).astype(np.uint8)
grad[..., 3] = 255
word = Image.new("RGBA", mask.size, (0, 0, 0, 0)); word.paste(Image.fromarray(grad, "RGBA"), (0, 0), mask)
x = (LW - word.width)//2; y = (LH - word.height)//2
glow_word = word.filter(ImageFilter.GaussianBlur(13))
glow_layer = Image.new("RGBA", (LW, LH), (0, 0, 0, 0))
glow_layer.paste(Image.new("RGBA", word.size, (76, 208, 255, 120)), (x, y), glow_word.getchannel("A"))
logo = Image.alpha_composite(logo, glow_layer)
logo.alpha_composite(word, (x, y))
# underline
line = Image.new("RGBA", (LW, LH), (0, 0, 0, 0)); ld = ImageDraw.Draw(line)
ld.line((LW//2-210, 146, LW//2+210, 146), fill=(125, 224, 255, 95), width=1)
ld.line((LW//2-90, 149, LW//2+90, 149), fill=(180, 140, 255, 65), width=1)
logo = Image.alpha_composite(logo, line)
logo.save(OUT / "logo.png", "PNG", optimize=True)

print("static done", (OUT/'background.png').stat().st_size, (OUT/'logo.png').stat().st_size, "girl_frames", girl_n)

# ---------------- animated video ----------------
FPS = 30
DUR = max(5.0, girl_dur * 2.0) if girl_n else 5.0
N = int(FPS*DUR)
base = bg_img.convert("RGBA")
base_final = background.convert("RGBA")
base_rgb = base.convert("RGB")
# star animation data
anim_stars = []
for _ in range(650):
    x = rng.uniform(0, W); y = rng.uniform(0, H)
    base_a = rng.uniform(25, 165); phase = rng.uniform(0, math.tau); speed = rng.uniform(1.0, 4.4)
    r = rng.uniform(0.5, 1.8)
    anim_stars.append((x, y, base_a, phase, speed, r))
streaks = []
for i in range(26):
    streaks.append((rng.uniform(0, W), rng.uniform(0, H), rng.uniform(14, 44),
                    rng.uniform(0.5, 1.6), rng.uniform(0.2, 1.0)))
# aurora shift
aur_np = np.asarray(aur)
girl_idx = -1
girl_current = None

# shooting star function
def shooting(frame, t, x0, y0, vx, vy, life=0.45):
    ov = Image.new("RGBA", (W, H), (0, 0, 0, 0)); d = ImageDraw.Draw(ov)
    for k in range(26):
        f = k / 25.0
        x = x0 + vx*t - vx*0.035*k
        y = y0 + vy*t - vy*0.035*k
        a = int(140 * (1-f) * max(0, 1 - abs(t-0.15)/life))
        d.line((x, y, x - vx*0.012, y - vy*0.012), fill=(190, 245, 255, a), width=max(1, int(3*(1-f))))
    d.ellipse((x0+vx*t-3, y0+vy*t-3, x0+vx*t+3, y0+vy*t+3), fill=(255, 255, 255, 220))
    return ov.filter(ImageFilter.GaussianBlur(1.2))


def hud_motion(t):
    ov = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(ov)
    pulse = int(35 + 30 * (0.5 + 0.5 * math.sin(t * math.tau / 2.6)))
    d.rounded_rectangle((52, 46, 476, 172), radius=24,
                        outline=(90, 226, 255, pulse), width=1)
    d.rounded_rectangle((W - 338, 46, W - 52, 120), radius=22,
                        outline=(176, 124, 255, pulse), width=1)
    sy = 52 + int((t * 36.0) % 114)
    d.line((64, sy, 464, sy), fill=(140, 244, 255, 28), width=1)
    shx = 52 + int((t * 82.0) % 424)
    d.rectangle((shx - 24, 54, shx + 24, 164), fill=(94, 220, 255, 8))
    ux = 132 + int((t * 48.0) % 310)
    d.line((ux - 30, 123, ux + 30, 123), fill=(151, 244, 255, 82), width=1)
    d.line((132, 123, 438, 123), fill=(90, 210, 255, 22), width=1)
    blink = 0.5 + 0.5 * math.sin(t * math.tau / 1.4)
    d.ellipse((450, 64, 458, 72), fill=(112, 255, 193, int(145 + 80 * blink)))
    return ov


def orb_motion(t):
    ov = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(ov)
    cx, cy = 205, 785

    for i in range(64):
        a = math.radians(i * 5.625 + t * 11.0)
        long_tick = i % 8 == 0
        r0 = 287
        r1 = 300 if long_tick else 293
        alpha = int((28 if not long_tick else 58) + 16 * math.sin(t * 2.0 + i))
        d.line((cx + math.cos(a) * r0, cy + math.sin(a) * r0,
                cx + math.cos(a) * r1, cy + math.sin(a) * r1),
               fill=(130, 232, 255, max(8, alpha)), width=1)

    satellites = [(214, 0.62, 0.4, (170, 244, 255)),
                  (262, -0.44, 2.1, (147, 177, 255)),
                  (300, 0.29, 4.2, (255, 166, 232))]
    for radius, speed, phase, color in satellites:
        a = t * speed + phase
        for trail in range(11):
            aa = a - trail * 0.028
            alpha = int(105 * (1.0 - trail / 11.0))
            rr = radius - trail * 0.7
            px = cx + math.cos(aa) * rr
            py = cy + math.sin(aa) * rr
            d.ellipse((px - 1.3, py - 1.3, px + 1.3, py + 1.3),
                      fill=(*color, max(4, alpha)))
        px = cx + math.cos(a) * radius
        py = cy + math.sin(a) * radius
        d.ellipse((px - 4.2, py - 4.2, px + 4.2, py + 4.2), fill=(*color, 212))
        d.ellipse((px - 10, py - 10, px + 10, py + 10), outline=(*color, 58), width=1)

    for k in range(3):
        phase = (t / 3.4 + k / 3.0) % 1.0
        rr = 142 + phase * 188
        alpha = int(64 * (1.0 - phase))
        d.arc((cx - rr, cy - rr, cx + rr, cy + rr), 0, 360,
              fill=(112, 225, 255, alpha), width=1)

    for i in range(46):
        a = t * 0.44 + i * math.tau / 46.0
        rr = 118 + (i % 9) * 17 + 9 * math.sin(t * 1.5 + i * 0.7)
        px = cx + math.cos(a) * rr
        py = cy + math.sin(a) * rr * 0.72
        alpha = int(45 + 36 * (0.5 + 0.5 * math.sin(t * 3.0 + i)))
        d.ellipse((px - 1.2, py - 1.2, px + 1.2, py + 1.2),
                  fill=(155, 237, 255, alpha))
    return ov


def girl_motion(t):
    ov = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(ov)
    phase = (t / 3.0) % 1.0
    rr = 24 + phase * 78
    alpha = int(34 * (1.0 - phase))
    d.ellipse((GIRL_X + 80 - rr, GIRL_Y + 292 - rr * 0.2,
               GIRL_X + 238 + rr, GIRL_Y + 316 + rr * 0.2),
              fill=(52, 205, 255, alpha))
    gx = GIRL_X + GIRL_SIZE[0] * 0.5
    gy = GIRL_Y + GIRL_SIZE[1] * 0.46
    for i, (rad, speed, phase0, color) in enumerate([
        (196, 0.34, 0.2, (156, 242, 255)),
        (224, -0.25, 2.3, (205, 156, 255)),
        (246, 0.19, 4.4, (255, 184, 236)),
    ]):
        a = t * speed + phase0
        px = gx + math.cos(a) * rad
        py = gy + math.sin(a) * rad * 0.72
        d.ellipse((px - 2.4, py - 2.4, px + 2.4, py + 2.4), fill=(*color, 175))
        d.ellipse((px - 7, py - 7, px + 7, py + 7), outline=(*color, 45), width=1)
    return ov


proc = subprocess.Popen([
    "ffmpeg", "-y", "-f", "rawvideo", "-pix_fmt", "rgb24", "-s", f"{W}x{H}", "-r", str(FPS), "-i", "-",
    "-an", "-c:v", "libx264", "-profile:v", "high", "-level", "4.0", "-preset", "veryfast", "-crf", "21",
    "-pix_fmt", "yuv420p", "-movflags", "+faststart", str(OUT / "ColorOS1506.mp4")
], stdin=subprocess.PIPE, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)

for n in range(N):
    t = n / FPS
    # animated stars
    st = Image.new("RGBA", (W, H), (0, 0, 0, 0)); sd = ImageDraw.Draw(st)
    for x, y, base_a, phase, speed, r in anim_stars:
        tw = 0.55 + 0.45*math.sin(phase + speed*t*math.tau/2.0)
        a = int(base_a * max(0.08, tw))
        sd.ellipse((x-r, y-r, x+r, y+r), fill=(210, 245, 255, a))
    for sx0, sy0, length, speed, scale in streaks:
        px = (sx0 + t*9.0*speed) % (W + 80) - 40
        py = (sy0 - t*3.0*speed) % (H + 80) - 40
        a = int(42 * scale * (0.55 + 0.45*math.sin(t*0.8 + sx0*0.01)))
        sd.line((px, py, px-2.0, py-length), fill=(174, 232, 255, max(4, a)), width=1)
    for i in range(40):
        px = (i*197 + 67 + 18*t) % W
        py = (i*311 + 131 - 11*t) % H
        sd.ellipse((px, py, px+1.4, py+1.4), fill=(150, 225, 255, 55))
    st = st.filter(ImageFilter.GaussianBlur(0.2))
    frame = Image.alpha_composite(base, st)
    # aurora drift/pulse
    shift = int(34*math.sin(t*math.tau/7.0))
    aur_np2 = np.roll(aur_np, shift, axis=1)
    aur_np2 = np.roll(aur_np2, int(4*math.sin(t*math.tau/5.3)), axis=0)
    alpha = (0.50 + 0.22*math.sin(t*math.tau/2.8) + 0.06*math.sin(t*math.tau/0.9))
    aur2 = Image.fromarray(aur_np2, "RGBA")
    aur2.putalpha(aur2.getchannel("A").point(lambda a: int(a*alpha)))
    frame = Image.alpha_composite(frame, aur2)
    # orb pulse
    factor = 0.78 + 0.22*math.sin(t*math.tau/2.2)
    orb2 = orb.copy()
    orb2.putalpha(orb2.getchannel("A").point(lambda a: int(a*factor)))
    frame = Image.alpha_composite(frame, orb2.filter(ImageFilter.GaussianBlur(1.0)))
    frame = Image.alpha_composite(frame, orb_motion(t))
    # sweeping light
    sx = int(-500 + (W+1000)*((t % 6.0)/6.0))
    # simple low-alpha sweeping band
    sw2 = Image.new("RGBA", (W, H), (0, 0, 0, 0)); swd = ImageDraw.Draw(sw2)
    swd.polygon([(sx-140, H), (sx+20, H), (sx+640, 0), (sx+480, 0)], fill=(90, 215, 255, 10))
    swd.polygon([(sx-70, H), (sx+10, H), (sx+560, 0), (sx+480, 0)], fill=(210, 170, 255, 7))
    frame = Image.alpha_composite(frame, sw2.filter(ImageFilter.GaussianBlur(20)))
    frame = Image.alpha_composite(frame, hud_motion(t))
    # dancing girl, sampled at the GIF's native 10 fps
    if girl_n:
        frame = Image.alpha_composite(frame, girl_motion(t))
        gi = int(t*GIRL_FPS) % girl_n
        if gi != girl_idx:
            girl_idx = gi
            girl_current = girl_layer(gi)
        frame = Image.alpha_composite(frame, girl_current)
    # shooting stars (recurring passes)
    for (start, x0, y0, vx, vy) in [(0.8, 760, 80, -620, 820), (5.9, 900, 180, -720, 780),
                                    (11.2, 820, 70, -640, 800), (16.6, 950, 210, -700, 760),
                                    (22.1, 780, 120, -600, 840), (27.6, 900, 90, -680, 800),
                                    (33.2, 840, 160, -650, 810), (38.7, 940, 100, -690, 790),
                                    (44.1, 800, 190, -610, 830), (49.6, 920, 70, -710, 800)]:
        dt = t - start
        if 0 <= dt <= 0.65:
            frame = Image.alpha_composite(frame, shooting(frame, dt, x0, y0, vx, vy))
    # end on the same frame as background.png
    if t > DUR-0.5:
        k = (t-(DUR-0.5))/0.5
        frame = Image.blend(frame, base_final, min(1.0, max(0.0, k)))
    proc.stdin.write(frame.convert("RGB").tobytes())

proc.stdin.close(); proc.wait()
print("video done", (OUT/'ColorOS1506.mp4').stat().st_size)
