package com.starlight.fallingstar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;

import java.util.Random;

/**
 * Starlight galaxy layer for the ColorOS partial-screen AOD.
 *
 * Quality design:
 *  - The static universe is pre-rendered once per size change into two
 *    half-resolution ARGB textures: a nebula/galaxy band (hundreds of
 *    overlapping soft radial gradients + dust stars) and a dense star field.
 *    Both are drawn by HWUI, i.e. composited on the GPU, and upscaled with
 *    bilinear filtering: cheap in CPU and pleasantly soft, like a real sky.
 *  - 44 bright stars twinkle individually at full resolution on top.
 *  - 14 tapered comets fall with slight gravity/drift.
 *  - Slow parallax drift of the two textures keeps the sky alive without
 *    calling attention to itself.
 *
 * Why Canvas rather than GLSurfaceView:
 *  The ColorOS AOD is a single secure window composited while the panel is in
 *  DOZE_SUSPEND. A child SurfaceView/GLSurfaceView gets its own SurfaceFlinger
 *  layer: with setZOrderOnTop it covers the AOD clock and icons, and without it
 *  it sits behind the (opaque) AOD window and is invisible. An off-screen GL
 *  target would have to be copied into a bitmap every frame, which is slower
 *  than this pre-rendered HWUI path. This view is still GPU-composited; only
 *  the per-frame geometry is CPU-side.
 *
 * Why a Handler ticker:
 *  In DOZE_SUSPEND the vsync callbacks are throttled, so postInvalidateOnAnimation
 *  freezes. A plain invalidate() walks up to AodRootLayout.onInvalidated(),
 *  which calls requestScreenState() and keeps the panel composing - the same
 *  mechanism the stock AOD clock animation uses.
 */
final class StarFieldView extends View {
    private static final int COMETS = 14;
    private static final int BRIGHT_STARS = 44;
    private static final long FRAME_MS = 16L;
    private static final int COMET_COLOR = 0xFFE8F2FF;
    private static final int[] STAR_TINTS = {
            0xFFE8F0FF, 0xFFD7E7FF, 0xFFFFF1D6, 0xFFC9E2FF, 0xFFFFFFFF
    };
    private static final int[] NEBULA_TINTS = {
            0x0C6E8BFF, 0x0A6B4FA8, 0x08C8E6FF, 0x069B7BFF, 0x086F5BC4
    };

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint texturePaint = new Paint(Paint.FILTER_BITMAP_FLAG | Paint.DITHER_FLAG);
    private final RectF dst = new RectF();
    private final Comet[] comets = new Comet[COMETS];
    private final BrightStar[] bright = new BrightStar[BRIGHT_STARS];
    private final Random random = new Random(0x5A17C0DEL);
    private final float density;

    private final Handler tickerHandler = new Handler(Looper.getMainLooper());
    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            if (!active || !isAttachedToWindow()) {
                return;
            }
            invalidate();
            tickerHandler.postDelayed(this, FRAME_MS);
        }
    };

    private Bitmap galaxyLayer;
    private Bitmap starLayer;
    private float widthPx;
    private float heightPx;
    private boolean active;
    private long lastFrameMs;
    private long startMs;

    StarFieldView(Context context) {
        super(context);
        density = getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.FILL);
        for (int i = 0; i < COMETS; i++) {
            comets[i] = new Comet();
        }
        for (int i = 0; i < BRIGHT_STARS; i++) {
            bright[i] = new BrightStar();
        }
    }

    private float dp(float v) {
        return v * density;
    }

    void setActive(boolean active) {
        if (this.active == active) {
            return;
        }
        this.active = active;
        lastFrameMs = 0L;
        startMs = 0L;
        setVisibility(active ? VISIBLE : GONE);
        tickerHandler.removeCallbacks(ticker);
        if (active) {
            tickerHandler.post(ticker);
        }
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (active) {
            tickerHandler.removeCallbacks(ticker);
            tickerHandler.post(ticker);
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        tickerHandler.removeCallbacks(ticker);
        super.onDetachedFromWindow();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        widthPx = w;
        heightPx = h;
        buildTextures(w, h);
        randomizeBright();
        for (Comet c : comets) {
            randomizeComet(c, true);
        }
        lastFrameMs = 0L;
        startMs = 0L;
    }

    // ---------------------------------------------------------------- textures

    private void buildTextures(int w, int h) {
        if (w <= 0 || h <= 0) {
            return;
        }
        if (galaxyLayer != null) {
            galaxyLayer.recycle();
            galaxyLayer = null;
        }
        if (starLayer != null) {
            starLayer.recycle();
            starLayer = null;
        }
        float margin = dp(28f);
        int tw = Math.max(1, (int) ((w + margin * 2f) * 0.5f));
        int th = Math.max(1, (int) ((h + margin * 2f) * 0.5f));

        galaxyLayer = Bitmap.createBitmap(tw, th, Bitmap.Config.ARGB_8888);
        Canvas gc = new Canvas(galaxyLayer);
        gc.scale(0.5f, 0.5f);
        gc.translate(margin, margin);
        drawGalaxy(gc, w, h);
        gc.setBitmap(null);

        starLayer = Bitmap.createBitmap(tw, th, Bitmap.Config.ARGB_8888);
        Canvas sc = new Canvas(starLayer);
        sc.scale(0.5f, 0.5f);
        sc.translate(margin, margin);
        drawStarField(sc, w, h);
        sc.setBitmap(null);
    }

    private void drawGalaxy(Canvas c, int w, int h) {
        Random r = new Random(0x00C0FFEEL);
        // Diagonal band, roughly lower-left to upper-right.
        float x0 = -0.18f * w;
        float y0 = 0.72f * h;
        float x1 = 1.18f * w;
        float y1 = 0.24f * h;
        float nx = -(y1 - y0);
        float ny = x1 - x0;
        float nlen = (float) Math.hypot(nx, ny);
        nx /= nlen;
        ny /= nlen;

        int blobs = 160;
        for (int i = 0; i < blobs; i++) {
            float t = r.nextFloat();
            float spread = gauss(r) * 0.075f * h;
            float cx = x0 + (x1 - x0) * t + nx * spread;
            float cy = y0 + (y1 - y0) * t + ny * spread;
            float radius = dp(34f + r.nextFloat() * 150f);
            int color = NEBULA_TINTS[r.nextInt(NEBULA_TINTS.length)];
            paint.setShader(new RadialGradient(cx, cy, radius,
                    new int[]{color, color & 0x00FFFFFF},
                    new float[]{0f, 1f}, Shader.TileMode.CLAMP));
            paint.setAlpha(255);
            paint.setStyle(Paint.Style.FILL);
            c.drawCircle(cx, cy, radius, paint);
        }
        paint.setShader(null);

        // Dust stars concentrated inside the band.
        for (int i = 0; i < 620; i++) {
            float t = r.nextFloat();
            float spread = gauss(r) * 0.055f * h;
            float cx = x0 + (x1 - x0) * t + nx * spread;
            float cy = y0 + (y1 - y0) * t + ny * spread;
            float radius = dp(0.5f + r.nextFloat() * 1.4f);
            int tint = STAR_TINTS[r.nextInt(STAR_TINTS.length)];
            paint.setColor(tint);
            paint.setAlpha(12 + r.nextInt(84));
            c.drawCircle(cx, cy, radius, paint);
        }
    }

    private void drawStarField(Canvas c, int w, int h) {
        Random r = new Random(0x5EED5EEDL);
        paint.setStyle(Paint.Style.FILL);
        for (int i = 0; i < 460; i++) {
            float x = r.nextFloat() * w;
            float y = r.nextFloat() * h;
            float radius = dp(0.55f + r.nextFloat() * 1.55f);
            int tint = STAR_TINTS[r.nextInt(STAR_TINTS.length)];
            paint.setColor(tint);
            paint.setAlpha(22 + r.nextInt(120));
            c.drawCircle(x, y, radius, paint);
        }
        // A handful of soft halos so the texture does not look like noise.
        for (int i = 0; i < 16; i++) {
            float x = r.nextFloat() * w;
            float y = r.nextFloat() * h;
            float radius = dp(4f + r.nextFloat() * 7f);
            paint.setShader(new RadialGradient(x, y, radius,
                    new int[]{0x55E4F0FF, 0x00E4F0FF},
                    new float[]{0f, 1f}, Shader.TileMode.CLAMP));
            paint.setAlpha(90);
            c.drawCircle(x, y, radius, paint);
        }
        paint.setShader(null);
    }

    private static float gauss(Random r) {
        // Box-Muller without allocation; clamped to keep blobs on screen.
        double u1 = Math.max(1e-6, r.nextDouble());
        double u2 = r.nextDouble();
        return (float) (Math.sqrt(-2.0 * Math.log(u1)) * Math.cos(6.283185307179586 * u2));
    }

    // ------------------------------------------------------------------ stars

    private void randomizeBright() {
        for (BrightStar s : bright) {
            s.x = random.nextFloat();
            s.y = random.nextFloat();
            s.radius = dp(0.7f + random.nextFloat() * 1.6f);
            s.baseAlpha = 120 + random.nextInt(136);
            s.phase = random.nextFloat() * 6.2831855f;
            s.speed = 0.35f + random.nextFloat() * 1.35f;
            s.tint = STAR_TINTS[random.nextInt(STAR_TINTS.length)];
        }
    }

    private void randomizeComet(Comet s, boolean anywhere) {
        s.baseAlpha = 55 + random.nextInt(96);
        s.radius = dp(0.95f + random.nextFloat() * 0.8f);
        s.lengthDp = 10f + random.nextFloat() * 22f;
        s.speedDp = 22f + random.nextFloat() * 36f;
        s.driftDp = -10f + random.nextFloat() * 20f;
        s.gravityDp = 2f + random.nextFloat() * 5f;
        s.twinklePhase = random.nextFloat() * 6.2831855f;
        s.twinkleSpeed = 0.35f + random.nextFloat() * 1.15f;
        s.x = random.nextFloat() * Math.max(1f, widthPx);
        if (anywhere && heightPx > 0f) {
            s.y = random.nextFloat() * heightPx;
        } else {
            s.y = -dp(s.lengthDp) - random.nextFloat() * heightPx * 0.45f;
        }
        s.vy = dp(s.speedDp);
        s.vx = dp(s.driftDp);
        s.length = dp(s.lengthDp);
        s.shader = new LinearGradient(0f, -s.length, 0f, 0f,
                new int[]{0x00FFFFFF, 0x55E4F0FF, COMET_COLOR},
                new float[]{0f, 0.55f, 1f}, Shader.TileMode.CLAMP);
        float glowR = s.radius * 4.4f;
        s.glowShader = new RadialGradient(0f, 0f, glowR,
                new int[]{0x99E4F0FF, 0x00E4F0FF},
                new float[]{0f, 1f}, Shader.TileMode.CLAMP);
        float hw = s.radius * 0.95f;
        float tw = s.radius * 0.14f;
        s.tailPath = new Path();
        s.tailPath.moveTo(-hw, 0f);
        s.tailPath.lineTo(-tw, -s.length);
        s.tailPath.lineTo(tw, -s.length);
        s.tailPath.lineTo(hw, 0f);
        s.tailPath.close();
    }

    // ------------------------------------------------------------------- draw

    @Override
    protected void onDraw(Canvas canvas) {
        if (!active || widthPx <= 0f || heightPx <= 0f) {
            return;
        }
        long now = SystemClock.uptimeMillis();
        if (startMs == 0L) {
            startMs = now;
        }
        float dt = lastFrameMs == 0L ? 0.016f : (now - lastFrameMs) / 1000f;
        if (dt > 0.05f) {
            dt = 0.05f;
        }
        if (dt < 0f) {
            dt = 0f;
        }
        lastFrameMs = now;
        float t = (now - startMs) / 1000f;

        if (galaxyLayer != null && starLayer != null) {
            float dx = (float) Math.sin(t * 0.07f) * dp(9f);
            float dy = (float) Math.cos(t * 0.05f) * dp(5f);
            float margin = dp(28f);
            dst.set(-margin + dx, -margin + dy, widthPx + margin + dx, heightPx + margin + dy);
            texturePaint.setAlpha(255);
            canvas.drawBitmap(galaxyLayer, null, dst, texturePaint);

            dst.set(-margin * 0.4f + dx * 0.55f, -margin * 0.4f + dy * 0.55f,
                    widthPx + margin * 0.4f + dx * 0.55f,
                    heightPx + margin * 0.4f + dy * 0.55f);
            texturePaint.setAlpha(232 + (int) (23f * (float) Math.sin(t * 1.1f)));
            canvas.drawBitmap(starLayer, null, dst, texturePaint);
        }

        // Bright stars: individual twinkle + soft halo.
        for (BrightStar s : bright) {
            float k = 0.55f + 0.45f * (float) Math.sin(s.phase + t * s.speed);
            int alpha = (int) (s.baseAlpha * k);
            float x = s.x * widthPx;
            float y = s.y * heightPx;
            paint.setShader(null);
            paint.setColor(s.tint);
            paint.setAlpha(Math.max(0, alpha / 6));
            canvas.drawCircle(x, y, s.radius * 3.4f, paint);
            paint.setAlpha(alpha);
            canvas.drawCircle(x, y, s.radius, paint);
        }

        // Comets.
        for (Comet s : comets) {
            float twinkle = 0.72f + 0.28f * (float) Math.sin(
                    s.twinklePhase + t * s.twinkleSpeed);
            int alpha = (int) (s.baseAlpha * twinkle);

            s.vx = dp(s.driftDp);
            s.vy = Math.min(dp(s.speedDp + s.gravityDp * 2.2f),
                    s.vy + dp(s.gravityDp) * dt);

            float angle = (float) Math.toDegrees(Math.atan2(s.vx, s.vy));
            canvas.save();
            canvas.translate(s.x, s.y);
            canvas.rotate(-angle);

            paint.setShader(s.shader);
            paint.setAlpha(alpha);
            canvas.drawPath(s.tailPath, paint);

            paint.setShader(s.glowShader);
            paint.setAlpha(alpha);
            canvas.drawCircle(0f, 0f, s.radius * 4.4f, paint);
            paint.setShader(null);
            paint.setAlpha(Math.min(255, alpha + 46));
            canvas.drawCircle(0f, 0f, s.radius, paint);
            canvas.restore();

            s.x += s.vx * dt;
            s.y += s.vy * dt;
            if (s.y - s.length > heightPx || s.x < -dp(30f) || s.x > widthPx + dp(30f)) {
                randomizeComet(s, false);
                s.y = -s.length - random.nextFloat() * dp(80f);
            }
        }
    }

    private static final class BrightStar {
        float x;
        float y;
        float radius;
        int baseAlpha;
        float phase;
        float speed;
        int tint;
    }

    private static final class Comet {
        float x;
        float y;
        float vx;
        float vy;
        float speedDp;
        float driftDp;
        float gravityDp;
        float lengthDp;
        float length;
        float radius;
        int baseAlpha;
        float twinklePhase;
        float twinkleSpeed;
        LinearGradient shader;
        RadialGradient glowShader;
        Path tailPath;
    }
}
