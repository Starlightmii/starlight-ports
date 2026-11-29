package com.oplus.systemui.plugins.shared.template.component.view;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Drawable {
    public final boolean A;
    public boolean B;
    public float C;
    public final long D;
    public long E;
    public final Paint a;
    public final Paint b;
    public final InterfaceC0206ge c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final RectF g;
    public final RectF h;
    public final RectF i;
    public List j;
    public final Matrix k;
    public SweepGradient l;
    public float m;
    public final int n;
    public final float o;
    public float p;
    public float q;
    public float r;
    public boolean s;
    public CircularProgressDrawable$GlowType t;
    public int[] u;
    public float v;
    public CircularProgressDrawable$DisplayMode w;
    public Bitmap x;
    public final CircularProgressDrawable$ScaleType y;
    public int z;

    public a() {
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(4.0f);
        paint.setColor(-2039584);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setAntiAlias(true);
        this.a = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(4.0f);
        paint2.setColor(-14575885);
        paint2.setStrokeCap(cap);
        paint2.setAntiAlias(true);
        this.b = paint2;
        this.c = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(19));
        Paint paint3 = new Paint(1);
        paint3.setColor(-13421773);
        paint3.setTextSize(28.0f);
        paint3.setTextAlign(Paint.Align.CENTER);
        this.d = paint3;
        this.e = new Paint(1);
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        paint4.setStrokeWidth(4.0f);
        paint4.setStrokeCap(cap);
        paint4.setMaskFilter(new BlurMaskFilter(3.0f, BlurMaskFilter.Blur.NORMAL));
        this.f = paint4;
        this.g = new RectF();
        this.h = new RectF();
        this.i = new RectF();
        this.k = new Matrix();
        this.m = 4.0f;
        this.n = 100;
        this.o = 10.0f;
        this.p = 4.0f;
        this.q = 4.0f;
        this.r = 4.0f;
        this.t = CircularProgressDrawable$GlowType.c;
        this.u = new int[]{0, -14575885, 0};
        this.v = 315.0f;
        this.w = CircularProgressDrawable$DisplayMode.c;
        this.y = CircularProgressDrawable$ScaleType.b;
        this.A = true;
        this.D = 500L;
    }

    public static Pair a(float f, float f2, float f3, float f4) {
        double radians = Math.toRadians(f4);
        return new Pair(Float.valueOf((((float) Math.cos(radians)) * f3) + f), Float.valueOf((f3 * ((float) Math.sin(radians))) + f2));
    }

    public final RectF b(Bitmap bitmap) {
        float width = bitmap.getWidth() / bitmap.getHeight();
        RectF rectF = this.h;
        float fWidth = rectF.width() / rectF.height();
        RectF rectF2 = new RectF();
        if (width > fWidth) {
            float height = bitmap.getHeight() * (rectF.width() / bitmap.getWidth());
            float fCenterY = rectF.centerY() - (height / 2);
            rectF2.set(rectF.left, fCenterY, rectF.right, height + fCenterY);
            return rectF2;
        }
        float width2 = bitmap.getWidth() * (rectF.height() / bitmap.getHeight());
        float fCenterX = rectF.centerX() - (width2 / 2);
        rectF2.set(fCenterX, rectF.top, width2 + fCenterX, rectF.bottom);
        return rectF2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x015a  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:90:0x028b A[PHI: r13
      0x028b: PHI (r13v24 double) = (r13v22 double), (r13v23 double) binds: [B:89:0x0289, B:92:0x0291] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f;
        Canvas canvas2;
        RectF rectFB;
        float fMax;
        float degrees;
        SweepGradient sweepGradient;
        CircularProgressDrawable$GlowType circularProgressDrawable$GlowType;
        Shader shader;
        float f2;
        CircularProgressDrawable$GlowType circularProgressDrawable$GlowType2;
        CircularProgressDrawable$GlowType circularProgressDrawable$GlowType3;
        CircularProgressDrawable$GlowType circularProgressDrawable$GlowType4;
        Shader linearGradient;
        int i = this.n;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        float f3 = this.m;
        float f4 = this.p;
        float f5 = this.q;
        float f6 = (f3 / 2.0f) + f4 + f5 + this.r;
        RectF rectF = this.g;
        float f7 = bounds.left;
        rectF.left = f7 + f6;
        float f8 = bounds.top;
        rectF.top = f8 + f6;
        float f9 = bounds.right;
        rectF.right = f9 - f6;
        float f10 = bounds.bottom;
        rectF.bottom = f10 - f6;
        float f11 = f3 + f4 + f5 + this.o;
        RectF rectF2 = this.h;
        rectF2.left = f7 + f11;
        rectF2.top = f8 + f11;
        rectF2.right = f9 - f11;
        rectF2.bottom = f10 - f11;
        float f12 = 2;
        float f13 = (f4 / f12) + f5;
        RectF rectF3 = this.i;
        rectF3.left = f7 + f13;
        rectF3.top = f8 + f13;
        rectF3.right = f9 - f13;
        rectF3.bottom = f10 - f13;
        boolean z = this.s;
        Paint paint = this.f;
        if (!z || (circularProgressDrawable$GlowType2 = this.t) == (circularProgressDrawable$GlowType3 = CircularProgressDrawable$GlowType.b) || circularProgressDrawable$GlowType2 == (circularProgressDrawable$GlowType4 = CircularProgressDrawable$GlowType.f)) {
            i = i;
        } else if (!z || circularProgressDrawable$GlowType2 == circularProgressDrawable$GlowType3 || circularProgressDrawable$GlowType2 == circularProgressDrawable$GlowType4) {
            i = i;
            paint.setShader(null);
            if (this.t == circularProgressDrawable$GlowType4) {
                int[] iArr = this.u;
                if (iArr.length != 0) {
                    paint.setColor(iArr[0]);
                }
            }
        } else {
            float fExactCenterX = getBounds().exactCenterX();
            float fExactCenterY = getBounds().exactCenterY();
            float fWidth = rectF3.width() / f12;
            int iOrdinal = this.t.ordinal();
            if (iOrdinal == 1) {
                double radians = Math.toRadians(this.v);
                linearGradient = new LinearGradient((((float) Math.cos(radians)) * fWidth) + fExactCenterX, (((float) Math.sin(radians)) * fWidth) + fExactCenterY, fExactCenterX - (((float) Math.cos(radians)) * fWidth), fExactCenterY - (fWidth * ((float) Math.sin(radians))), this.u, (float[]) null, Shader.TileMode.CLAMP);
            } else if (iOrdinal == 2) {
                linearGradient = new RadialGradient(fExactCenterX, fExactCenterY, fWidth, this.u, (float[]) null, Shader.TileMode.CLAMP);
            } else if (iOrdinal != 3) {
                linearGradient = iOrdinal != 5 ? null : new SweepGradient(fExactCenterX, fExactCenterY, new int[]{-65536, -256, -16711936, -16711681, -16776961, -65281, -65536}, (float[]) null);
            } else {
                linearGradient = new SweepGradient(fExactCenterX, fExactCenterY, this.u, (float[]) null);
            }
            paint.setShader(linearGradient);
        }
        if (!this.s || (circularProgressDrawable$GlowType = this.t) == CircularProgressDrawable$GlowType.b) {
            f = f12;
        } else {
            int iOrdinal2 = circularProgressDrawable$GlowType.ordinal();
            if (iOrdinal2 == 1 || iOrdinal2 == 2 || iOrdinal2 == 3) {
                f = f12;
                shader = paint.getShader();
                if ((shader instanceof SweepGradient) && this.t != CircularProgressDrawable$GlowType.g) {
                    Matrix matrix = new Matrix();
                    matrix.setRotate(this.v, getBounds().exactCenterX(), getBounds().exactCenterY());
                    ((SweepGradient) shader).setLocalMatrix(matrix);
                }
                if (this.t == CircularProgressDrawable$GlowType.f) {
                    if (this.B) {
                        f2 = this.C;
                    } else {
                        f2 = this.z;
                    }
                    canvas.drawArc(rectF3, -90.0f, (f2 * 360.0f) / i, false, paint);
                } else {
                    canvas.drawArc(rectF3, 0.0f, 360.0f, false, paint);
                }
            } else if (iOrdinal2 == 4) {
                f = f12;
                canvas.drawArc(rectF3, -90.0f, ((this.B ? this.C : this.z) * 360.0f) / i, false, paint);
            } else if (iOrdinal2 != 5) {
                f = f12;
            } else {
                f = f12;
                shader = paint.getShader();
                if (shader instanceof SweepGradient) {
                    Matrix matrix2 = new Matrix();
                    matrix2.setRotate(this.v, getBounds().exactCenterX(), getBounds().exactCenterY());
                    ((SweepGradient) shader).setLocalMatrix(matrix2);
                }
                if (this.t == CircularProgressDrawable$GlowType.f) {
                    if (this.B) {
                        f2 = this.C;
                    } else {
                        f2 = this.z;
                    }
                    canvas.drawArc(rectF3, -90.0f, (f2 * 360.0f) / i, false, paint);
                } else {
                    canvas.drawArc(rectF3, 0.0f, 360.0f, false, paint);
                }
            }
        }
        canvas.drawArc(rectF, 0.0f, 360.0f, false, this.a);
        List list = this.j;
        Paint paint2 = this.b;
        if (list == null || list.size() != 2) {
            canvas2 = canvas;
            canvas2.drawArc(rectF, -90.0f, ((this.B ? this.C : this.z) * 360.0f) / i, false, paint2);
        } else {
            float f14 = ((this.B ? this.C : this.z) / 100.0f) * 360.0f;
            float fWidth2 = (rectF.width() - this.m) / 2.0f;
            if (f14 <= 0.0f) {
                fMax = 0.0f;
            } else {
                fMax = f14 > 0.0f ? f14 : Math.max(3.6f, f14);
            }
            float f15 = f14 - 90.0f;
            Pair pairA = a(rectF.centerX(), rectF.centerY(), fWidth2, f15);
            Pair pairA2 = a(rectF.centerX(), rectF.centerY(), fWidth2, 270.0f);
            double d = 2;
            float fSqrt = (float) Math.sqrt(((float) Math.pow(((Number) pairA2.c()).floatValue() - ((Number) pairA.c()).floatValue(), d)) + ((float) Math.pow(((Number) pairA2.d()).floatValue() - ((Number) pairA.d()).floatValue(), d)));
            float f16 = this.m;
            boolean z2 = fSqrt < f16 && f14 > 50.0f;
            if (z2) {
                degrees = 0.0f;
            } else {
                double d2 = (f16 / 2.0f) / fWidth2;
                double d3 = -1.0d;
                if (d2 < -1.0d) {
                    d2 = d3;
                } else {
                    d3 = 1.0d;
                    if (d2 > 1.0d) {
                        d2 = d3;
                    }
                }
                degrees = (float) Math.toDegrees(Math.asin(d2));
            }
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            int size = list.size();
            float fMin = Math.min(1.0f, Math.max(1.0E-4f, (degrees + fMax) / 360.0f));
            if (size == 2) {
                int iIntValue = ((Number) list.get(0)).intValue();
                int[] iArr2 = {iIntValue, ((Number) list.get(1)).intValue(), iIntValue};
                float fMax2 = Math.max(fMin * 0.5f, 1.0E-5f);
                sweepGradient = new SweepGradient(fCenterX, fCenterY, iArr2, new float[]{fMax2, Math.max(fMin, 1.0E-5f + fMax2), 0.0f});
            } else {
                sweepGradient = null;
            }
            this.l = sweepGradient;
            Matrix matrix3 = this.k;
            matrix3.setRotate(-90.0f, rectF.centerX(), rectF.centerY());
            SweepGradient sweepGradient2 = this.l;
            if (sweepGradient2 != null) {
                sweepGradient2.setLocalMatrix(matrix3);
            }
            paint2.setShader(this.l);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            canvas2 = canvas;
            canvas2.drawArc(rectF, -90.0f, fMax, false, paint2);
            paint2.setShader(null);
            if (z2) {
                int iIntValue2 = ((Number) list.get(1)).intValue();
                InterfaceC0206ge interfaceC0206ge = this.c;
                ((Paint) interfaceC0206ge.getValue()).setColor(iIntValue2);
                Pair pairA3 = a(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, f15);
                float f17 = this.m / 2.0f;
                if (f17 > 0.0f) {
                    canvas2.drawCircle(((Number) pairA3.c()).floatValue(), ((Number) pairA3.d()).floatValue(), f17, (Paint) interfaceC0206ge.getValue());
                }
            }
        }
        int iOrdinal3 = this.w.ordinal();
        if (iOrdinal3 != 0) {
            if (iOrdinal3 != 1) {
                if (iOrdinal3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                Bitmap bitmap = this.x;
                if (bitmap != null) {
                    int iOrdinal4 = this.y.ordinal();
                    if (iOrdinal4 == 0) {
                        rectFB = b(bitmap);
                    } else if (iOrdinal4 == 1) {
                        float width = bitmap.getWidth() / bitmap.getHeight();
                        float fWidth3 = rectF2.width() / rectF2.height();
                        RectF rectF4 = new RectF();
                        if (width > fWidth3) {
                            float width2 = bitmap.getWidth() * (rectF2.height() / bitmap.getHeight());
                            float fCenterX2 = rectF2.centerX() - (width2 / f);
                            rectF4.set(fCenterX2, rectF2.top, width2 + fCenterX2, rectF2.bottom);
                        } else {
                            float height = bitmap.getHeight() * (rectF2.width() / bitmap.getWidth());
                            float fCenterY2 = rectF2.centerY() - (height / f);
                            rectF4.set(rectF2.left, fCenterY2, rectF2.right, height + fCenterY2);
                        }
                        rectFB = rectF4;
                    } else {
                        if (iOrdinal4 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bitmap.getWidth();
                        bitmap.getHeight();
                        rectF2.width();
                        rectF2.height();
                        rectFB = new RectF();
                        if (bitmap.getWidth() > rectF2.width() || bitmap.getHeight() > rectF2.height()) {
                            rectFB = b(bitmap);
                        } else {
                            float fCenterX3 = rectF2.centerX() - (bitmap.getWidth() / 2.0f);
                            float fCenterY3 = rectF2.centerY() - (bitmap.getHeight() / 2.0f);
                            rectFB.set(fCenterX3, fCenterY3, bitmap.getWidth() + fCenterX3, bitmap.getHeight() + fCenterY3);
                        }
                    }
                    canvas2.drawBitmap(bitmap, (Rect) null, rectFB, this.e);
                }
            } else if (this.A) {
                Rect bounds2 = getBounds();
                Intrinsics.checkNotNullExpressionValue(bounds2, "getBounds(...)");
                String str = ((int) (this.B ? this.C : this.z)) + "%";
                Paint paint3 = this.d;
                Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                canvas2.drawText(str, bounds2.centerX(), (bounds2.centerY() - fontMetrics.top) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f), paint3);
            }
        }
        if (this.B) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.E;
            long j = this.D;
            if (jUptimeMillis >= j) {
                this.B = false;
                this.C = this.z;
            } else {
                float f18 = this.C;
                this.C = com.heytap.log.a.a(this.z, f18, jUptimeMillis / j, f18);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
        this.b.setAlpha(i);
        this.d.setAlpha(i);
        this.e.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
        this.b.setColorFilter(colorFilter);
        this.d.setColorFilter(colorFilter);
        this.e.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
