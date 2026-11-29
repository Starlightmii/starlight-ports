package androidx.constraintlayout.motion.widget;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f1095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f1096b;
    public final float[] c;
    public Path d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f1097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f1098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f1099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f1100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f1101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f1102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f1104l = new Rect();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1105m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f1106n;

    public u(MotionLayout motionLayout) {
        this.f1106n = motionLayout;
        Paint paint = new Paint();
        this.f1097e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-21965);
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f1098f = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-2067046);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f1099g = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(-13391360);
        paint3.setStrokeWidth(2.0f);
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.f1100h = paint4;
        paint4.setAntiAlias(true);
        paint4.setColor(-13391360);
        paint4.setTextSize(motionLayout.getContext().getResources().getDisplayMetrics().density * 12.0f);
        this.f1102j = new float[8];
        Paint paint5 = new Paint();
        this.f1101i = paint5;
        paint5.setAntiAlias(true);
        paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
        this.c = new float[100];
        this.f1096b = new int[50];
    }

    public final void a(Canvas canvas, int i9, int i10, p pVar) {
        int width;
        int height;
        int[] iArr = this.f1096b;
        int i11 = 4;
        if (i9 == 4) {
            boolean z10 = false;
            boolean z11 = false;
            for (int i12 = 0; i12 < this.f1103k; i12++) {
                int i13 = iArr[i12];
                if (i13 == 1) {
                    z10 = true;
                }
                if (i13 == 2) {
                    z11 = true;
                }
            }
            if (z10) {
                float[] fArr = this.f1095a;
                canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f1099g);
            }
            if (z11) {
                b(canvas);
            }
        }
        if (i9 == 2) {
            float[] fArr2 = this.f1095a;
            canvas.drawLine(fArr2[0], fArr2[1], fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], this.f1099g);
        }
        if (i9 == 3) {
            b(canvas);
        }
        canvas.drawLines(this.f1095a, this.f1097e);
        View view = pVar.f1048a;
        if (view != null) {
            width = view.getWidth();
            height = pVar.f1048a.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        int i14 = 1;
        while (i14 < i10 - 1) {
            if (i9 == i11 && iArr[i14 - 1] == 0) {
                i14 = i14;
            } else {
                int i15 = i14 * 2;
                float[] fArr3 = this.c;
                float f3 = fArr3[i15];
                float f10 = fArr3[i15 + 1];
                this.d.reset();
                this.d.moveTo(f3, f10 + 10.0f);
                this.d.lineTo(f3 + 10.0f, f10);
                this.d.lineTo(f3, f10 - 10.0f);
                this.d.lineTo(f3 - 10.0f, f10);
                this.d.close();
                int i16 = i14 - 1;
                Paint paint = this.f1101i;
                if (i9 == i11) {
                    int i17 = iArr[i16];
                    if (i17 == 1) {
                        d(canvas, f3 - 0.0f, f10 - 0.0f);
                    } else if (i17 == 2) {
                        c(canvas, f3 - 0.0f, f10 - 0.0f);
                    } else {
                        if (i17 == 3) {
                            e(canvas, f3 - 0.0f, f10 - 0.0f, width, height);
                        }
                        canvas.drawPath(this.d, paint);
                    }
                    canvas.drawPath(this.d, paint);
                } else {
                    paint = paint;
                    f10 = f10;
                    f3 = f3;
                    i14 = i14;
                }
                if (i9 == 2) {
                    d(canvas, f3 - 0.0f, f10 - 0.0f);
                }
                if (i9 == 3) {
                    c(canvas, f3 - 0.0f, f10 - 0.0f);
                }
                if (i9 == 6) {
                    e(canvas, f3 - 0.0f, f10 - 0.0f, width, height);
                }
                canvas.drawPath(this.d, paint);
            }
            i14++;
            i11 = 4;
        }
        float[] fArr4 = this.f1095a;
        if (fArr4.length > 1) {
            float f11 = fArr4[0];
            float f12 = fArr4[1];
            Paint paint2 = this.f1098f;
            canvas.drawCircle(f11, f12, 8.0f, paint2);
            float[] fArr5 = this.f1095a;
            canvas.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint2);
        }
    }

    public final void b(Canvas canvas) {
        float[] fArr = this.f1095a;
        float f3 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[fArr.length - 2];
        float f12 = fArr[fArr.length - 1];
        float fMin = Math.min(f3, f11);
        float fMax = Math.max(f10, f12);
        float fMax2 = Math.max(f3, f11);
        float fMax3 = Math.max(f10, f12);
        Paint paint = this.f1099g;
        canvas.drawLine(fMin, fMax, fMax2, fMax3, paint);
        canvas.drawLine(Math.min(f3, f11), Math.min(f10, f12), Math.min(f3, f11), Math.max(f10, f12), paint);
    }

    public final void c(Canvas canvas, float f3, float f10) {
        float[] fArr = this.f1095a;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[fArr.length - 2];
        float f14 = fArr[fArr.length - 1];
        float fMin = Math.min(f11, f13);
        float fMax = Math.max(f12, f14);
        float fMin2 = f3 - Math.min(f11, f13);
        float fMax2 = Math.max(f12, f14) - f10;
        String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f13 - f11))) + 0.5d)) / 100.0f);
        Paint paint = this.f1100h;
        paint.getTextBounds(str, 0, str.length(), this.f1104l);
        Rect rect = this.f1104l;
        canvas.drawText(str, ((fMin2 / 2.0f) - (rect.width() / 2)) + fMin, f10 - 20.0f, paint);
        float fMin3 = Math.min(f11, f13);
        Paint paint2 = this.f1099g;
        canvas.drawLine(f3, f10, fMin3, f10, paint2);
        String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
        paint.getTextBounds(str2, 0, str2.length(), this.f1104l);
        canvas.drawText(str2, f3 + 5.0f, fMax - ((fMax2 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f3, f10, f3, Math.max(f12, f14), paint2);
    }

    public final void d(Canvas canvas, float f3, float f10) {
        float[] fArr = this.f1095a;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[fArr.length - 2];
        float f14 = fArr[fArr.length - 1];
        float fHypot = (float) Math.hypot(f11 - f13, f12 - f14);
        float f15 = f13 - f11;
        float f16 = f14 - f12;
        float f17 = (((f10 - f12) * f16) + ((f3 - f11) * f15)) / (fHypot * fHypot);
        float f18 = f11 + (f15 * f17);
        float f19 = f12 + (f17 * f16);
        Path path = new Path();
        path.moveTo(f3, f10);
        path.lineTo(f18, f19);
        float fHypot2 = (float) Math.hypot(f18 - f3, f19 - f10);
        String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
        Paint paint = this.f1100h;
        paint.getTextBounds(str, 0, str.length(), this.f1104l);
        canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f1104l.width() / 2), -20.0f, paint);
        canvas.drawLine(f3, f10, f18, f19, this.f1099g);
    }

    public final void e(Canvas canvas, float f3, float f10, int i9, int i10) {
        StringBuilder sb2 = new StringBuilder("");
        MotionLayout motionLayout = this.f1106n;
        sb2.append(((int) (((double) (((f3 - (i9 / 2)) * 100.0f) / (motionLayout.getWidth() - i9))) + 0.5d)) / 100.0f);
        String string = sb2.toString();
        Paint paint = this.f1100h;
        paint.getTextBounds(string, 0, string.length(), this.f1104l);
        Rect rect = this.f1104l;
        canvas.drawText(string, ((f3 / 2.0f) - (rect.width() / 2)) + 0.0f, f10 - 20.0f, paint);
        float fMin = Math.min(0.0f, 1.0f);
        Paint paint2 = this.f1099g;
        canvas.drawLine(f3, f10, fMin, f10, paint2);
        String str = "" + (((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (motionLayout.getHeight() - i10))) + 0.5d)) / 100.0f);
        paint.getTextBounds(str, 0, str.length(), this.f1104l);
        canvas.drawText(str, f3 + 5.0f, 0.0f - ((f10 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f3, f10, f3, Math.max(0.0f, 1.0f), paint2);
    }
}
