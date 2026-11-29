package t;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f9259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f9260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f9261c;
    public Path d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f9262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f9263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f9264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f9265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f9266i;
    public final float[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9267k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f9268l = new Rect();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9269m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f9270n;

    public r(MotionLayout motionLayout) {
        this.f9270n = motionLayout;
        Paint paint = new Paint();
        this.f9262e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-21965);
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f9263f = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-2067046);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f9264g = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(-13391360);
        paint3.setStrokeWidth(2.0f);
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.f9265h = paint4;
        paint4.setAntiAlias(true);
        paint4.setColor(-13391360);
        paint4.setTextSize(motionLayout.getContext().getResources().getDisplayMetrics().density * 12.0f);
        this.j = new float[8];
        Paint paint5 = new Paint();
        this.f9266i = paint5;
        paint5.setAntiAlias(true);
        paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
        this.f9261c = new float[100];
        this.f9260b = new int[50];
    }

    public final void a(Canvas canvas, int i7, int i10, n nVar) {
        Canvas canvas2;
        int width;
        int height;
        float f2;
        boolean z10;
        int[] iArr = this.f9260b;
        boolean z11 = false;
        int i11 = 4;
        if (i7 == 4) {
            int i12 = 0;
            boolean z12 = false;
            boolean z13 = false;
            while (i12 < this.f9267k) {
                int i13 = iArr[i12];
                if (i13 == 1) {
                    z10 = z12;
                    z10 = true;
                }
                if (i13 == 0) {
                    z13 = true;
                }
                i12++;
                z12 = z10;
                z13 = z13;
            }
            if (z12) {
                float[] fArr = this.f9259a;
                canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f9264g);
            }
            if (z13) {
                b(canvas);
            }
        }
        if (i7 == 2) {
            float[] fArr2 = this.f9259a;
            canvas2 = canvas;
            canvas2.drawLine(fArr2[0], fArr2[1], fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], this.f9264g);
        } else {
            canvas2 = canvas;
        }
        if (i7 == 3) {
            b(canvas);
        }
        canvas2.drawLines(this.f9259a, this.f9262e);
        View view = nVar.f9231b;
        if (view != null) {
            width = view.getWidth();
            height = nVar.f9231b.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        int i14 = 1;
        while (i14 < i10 - 1) {
            if (i7 != i11 || iArr[i14 - 1] != 0) {
                int i15 = i14 * 2;
                float[] fArr3 = this.f9261c;
                float f10 = fArr3[i15];
                float f11 = fArr3[i15 + 1];
                this.d.reset();
                this.d.moveTo(f10, f11 + 10.0f);
                this.d.lineTo(f10 + 10.0f, f11);
                this.d.lineTo(f10, f11 - 10.0f);
                this.d.lineTo(f10 - 10.0f, f11);
                this.d.close();
                int i16 = i14 - 1;
                Paint paint = this.f9266i;
                if (i7 == i11) {
                    int i17 = iArr[i16];
                    if (i17 == 1) {
                        d(canvas2, f10 - 0.0f, f11 - 0.0f);
                    } else if (i17 == 0) {
                        c(canvas2, f10 - 0.0f, f11 - 0.0f);
                    } else {
                        if (i17 == 2) {
                            f2 = f11;
                            e(canvas2, f10 - 0.0f, f2 - 0.0f, width, height);
                        }
                        canvas2.drawPath(this.d, paint);
                    }
                    f2 = f11;
                    canvas2.drawPath(this.d, paint);
                } else {
                    f2 = f11;
                }
                if (i7 == 2) {
                    d(canvas2, f10 - 0.0f, f2 - 0.0f);
                }
                if (i7 == 3) {
                    c(canvas2, f10 - 0.0f, f2 - 0.0f);
                }
                if (i7 == 6) {
                    e(canvas2, f10 - 0.0f, f2 - 0.0f, width, height);
                }
                canvas2.drawPath(this.d, paint);
            }
            i14++;
            z11 = z11;
            i11 = 4;
        }
        boolean z14 = z11;
        float[] fArr4 = this.f9259a;
        if (fArr4.length > 1) {
            float f12 = fArr4[z14 ? 1 : 0];
            float f13 = fArr4[1];
            Paint paint2 = this.f9263f;
            canvas2.drawCircle(f12, f13, 8.0f, paint2);
            float[] fArr5 = this.f9259a;
            canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint2);
        }
    }

    public final void b(Canvas canvas) {
        float[] fArr = this.f9259a;
        float f2 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[fArr.length - 2];
        float f12 = fArr[fArr.length - 1];
        float fMin = Math.min(f2, f11);
        float fMax = Math.max(f10, f12);
        float fMax2 = Math.max(f2, f11);
        float fMax3 = Math.max(f10, f12);
        Paint paint = this.f9264g;
        canvas.drawLine(fMin, fMax, fMax2, fMax3, paint);
        canvas.drawLine(Math.min(f2, f11), Math.min(f10, f12), Math.min(f2, f11), Math.max(f10, f12), paint);
    }

    public final void c(Canvas canvas, float f2, float f10) {
        float[] fArr = this.f9259a;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[fArr.length - 2];
        float f14 = fArr[fArr.length - 1];
        float fMin = Math.min(f11, f13);
        float fMax = Math.max(f12, f14);
        float fMin2 = f2 - Math.min(f11, f13);
        float fMax2 = Math.max(f12, f14) - f10;
        String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f13 - f11))) + 0.5d)) / 100.0f);
        Paint paint = this.f9265h;
        paint.getTextBounds(str, 0, str.length(), this.f9268l);
        Rect rect = this.f9268l;
        canvas.drawText(str, ((fMin2 / 2.0f) - (rect.width() / 2)) + fMin, f10 - 20.0f, paint);
        float fMin3 = Math.min(f11, f13);
        Paint paint2 = this.f9264g;
        canvas.drawLine(f2, f10, fMin3, f10, paint2);
        String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
        paint.getTextBounds(str2, 0, str2.length(), this.f9268l);
        canvas.drawText(str2, f2 + 5.0f, fMax - ((fMax2 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f2, f10, f2, Math.max(f12, f14), paint2);
    }

    public final void d(Canvas canvas, float f2, float f10) {
        float[] fArr = this.f9259a;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[fArr.length - 2];
        float f14 = fArr[fArr.length - 1];
        float fHypot = (float) Math.hypot(f11 - f13, f12 - f14);
        float f15 = f13 - f11;
        float f16 = f14 - f12;
        float f17 = (((f10 - f12) * f16) + ((f2 - f11) * f15)) / (fHypot * fHypot);
        float f18 = (f15 * f17) + f11;
        float f19 = (f17 * f16) + f12;
        Path path = new Path();
        path.moveTo(f2, f10);
        path.lineTo(f18, f19);
        float fHypot2 = (float) Math.hypot(f18 - f2, f19 - f10);
        String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
        Paint paint = this.f9265h;
        paint.getTextBounds(str, 0, str.length(), this.f9268l);
        canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f9268l.width() / 2), -20.0f, paint);
        canvas.drawLine(f2, f10, f18, f19, this.f9264g);
    }

    public final void e(Canvas canvas, float f2, float f10, int i7, int i10) {
        StringBuilder sb = new StringBuilder("");
        MotionLayout motionLayout = this.f9270n;
        sb.append(((int) (((double) (((f2 - (i7 / 2)) * 100.0f) / (motionLayout.getWidth() - i7))) + 0.5d)) / 100.0f);
        String string = sb.toString();
        Paint paint = this.f9265h;
        paint.getTextBounds(string, 0, string.length(), this.f9268l);
        Rect rect = this.f9268l;
        canvas.drawText(string, ((f2 / 2.0f) - (rect.width() / 2)) + 0.0f, f10 - 20.0f, paint);
        float fMin = Math.min(0.0f, 1.0f);
        Paint paint2 = this.f9264g;
        canvas.drawLine(f2, f10, fMin, f10, paint2);
        String str = "" + (((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (motionLayout.getHeight() - i10))) + 0.5d)) / 100.0f);
        paint.getTextBounds(str, 0, str.length(), this.f9268l);
        canvas.drawText(str, f2 + 5.0f, 0.0f - ((f10 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f2, f10, f2, Math.max(0.0f, 1.0f), paint2);
    }
}
