package com.coui.appcompat.progressbar;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ProgressBar;
import androidx.appcompat.widget.o2;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.progressbar.R$color;
import com.support.progressbar.R$dimen;
import com.support.progressbar.R$drawable;
import com.support.progressbar.R$string;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class COUIInstallLoadProgress extends COUILoadProgress {
    public static final int[] A0 = {R$attr.couiColorPrimary, R$attr.couiColorSecondary};
    public final int A;
    public Paint B;
    public int C;
    public boolean D;
    public final Path E;
    public int F;
    public float G;
    public int H;
    public int I;
    public Bitmap J;
    public Bitmap K;
    public Bitmap L;
    public Paint M;
    public Paint N;
    public Paint O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public final int T;
    public final int U;
    public ColorStateList V;
    public int W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f3571a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f3572b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f3573c0;
    public int d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ColorStateList f3574e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3575f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f3576g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final float f3577h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f3578i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f3579j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Locale f3580k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f3581l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f3582m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f3583n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f3584o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public float f3585p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f3586q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f3587r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextPaint f3588s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final float[] f3589s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f3590t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public ValueAnimator f3591t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3592u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public ValueAnimator f3593u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3594v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final x3.b f3595v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ColorStateList f3596w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final x3.b f3597w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3598x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f3599x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f3600y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public String f3601y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Paint.FontMetricsInt f3602z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final OplusPathAdapter f3603z0;

    public COUIInstallLoadProgress(Context context) {
        this(context, null);
    }

    public final void b() {
        int iLastIndexOf;
        int i7 = this.Q;
        String strSubstring = this.f3590t;
        int iBreakText = this.f3588s.breakText(strSubstring, true, i7, null);
        if (iBreakText != 0 && iBreakText != strSubstring.length()) {
            strSubstring = strSubstring.substring(0, iBreakText - 1);
        }
        if (strSubstring.length() <= 0 || strSubstring.length() >= this.f3590t.length()) {
            return;
        }
        int i10 = this.Q - (this.f3598x * 2);
        TextPaint textPaint = this.f3588s;
        String str = this.f3600y;
        int iBreakText2 = this.f3588s.breakText(strSubstring, true, i10 - ((int) textPaint.measureText(str)), null);
        if (iBreakText2 != 0 && iBreakText2 != strSubstring.length()) {
            strSubstring = strSubstring.substring(0, iBreakText2 - 1);
        }
        int i11 = 0;
        for (int i12 = 0; i12 < strSubstring.length(); i12++) {
            if (Character.toString(strSubstring.charAt(i12)).matches("^[一-龥]{1}$")) {
                i11++;
            }
        }
        if (i11 <= 0 && (iLastIndexOf = strSubstring.lastIndexOf(32)) > 0) {
            strSubstring = strSubstring.substring(0, iLastIndexOf);
        }
        this.f3590t = a0.c.n(strSubstring, str);
    }

    public final Bitmap c(int i7) {
        Drawable drawable = getContext().getDrawable(i7);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final int d(int i7) {
        float f2;
        float fAbs;
        int iRound;
        int iRound2;
        if (!isEnabled()) {
            return this.f3587r0;
        }
        ThreadLocal threadLocal = a0.d.f8a;
        float fRed = Color.red(i7) / 255.0f;
        float fGreen = Color.green(i7) / 255.0f;
        float fBlue = Color.blue(i7) / 255.0f;
        float fMax = Math.max(fRed, Math.max(fGreen, fBlue));
        float fMin = Math.min(fRed, Math.min(fGreen, fBlue));
        float f10 = fMax - fMin;
        float f11 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f2 = 0.0f;
            fAbs = 0.0f;
        } else {
            if (fMax == fRed) {
                f2 = ((fGreen - fBlue) / f10) % 6.0f;
            } else {
                f2 = fMax == fGreen ? ((fBlue - fRed) / f10) + 2.0f : 4.0f + ((fRed - fGreen) / f10);
            }
            fAbs = f10 / (1.0f - Math.abs((f11 * 2.0f) - 1.0f));
        }
        float f12 = (f2 * 60.0f) % 360.0f;
        if (f12 < 0.0f) {
            f12 += 360.0f;
        }
        float fMin2 = f12 < 0.0f ? 0.0f : Math.min(f12, 360.0f);
        float[] fArr = this.f3589s0;
        int iRound3 = 0;
        fArr[0] = fMin2;
        fArr[1] = fAbs < 0.0f ? 0.0f : Math.min(fAbs, 1.0f);
        float fMin3 = f11 >= 0.0f ? Math.min(f11, 1.0f) : 0.0f;
        fArr[2] = fMin3;
        float f13 = fMin3 * this.f3578i0;
        fArr[2] = f13;
        float f14 = fArr[0];
        float fAbs2 = (1.0f - Math.abs((f13 * 2.0f) - 1.0f)) * fArr[1];
        float f15 = f13 - (0.5f * fAbs2);
        float fAbs3 = (1.0f - Math.abs(((f14 / 60.0f) % 2.0f) - 1.0f)) * fAbs2;
        switch (((int) f14) / 60) {
            case 0:
                iRound3 = Math.round((fAbs2 + f15) * 255.0f);
                iRound = Math.round((fAbs3 + f15) * 255.0f);
                iRound2 = Math.round(f15 * 255.0f);
                break;
            case 1:
                iRound3 = Math.round((fAbs3 + f15) * 255.0f);
                iRound = Math.round((fAbs2 + f15) * 255.0f);
                iRound2 = Math.round(f15 * 255.0f);
                break;
            case 2:
                iRound3 = Math.round(f15 * 255.0f);
                iRound = Math.round((fAbs2 + f15) * 255.0f);
                iRound2 = Math.round((fAbs3 + f15) * 255.0f);
                break;
            case 3:
                iRound3 = Math.round(f15 * 255.0f);
                iRound = Math.round((fAbs3 + f15) * 255.0f);
                iRound2 = Math.round((fAbs2 + f15) * 255.0f);
                break;
            case 4:
                iRound3 = Math.round((fAbs3 + f15) * 255.0f);
                iRound = Math.round(f15 * 255.0f);
                iRound2 = Math.round((fAbs2 + f15) * 255.0f);
                break;
            case 5:
            case 6:
                iRound3 = Math.round((fAbs2 + f15) * 255.0f);
                iRound = Math.round(f15 * 255.0f);
                iRound2 = Math.round((fAbs3 + f15) * 255.0f);
                break;
            default:
                iRound = 0;
                iRound2 = 0;
                break;
        }
        int iRgb = Color.rgb(a0.d.e(iRound3), a0.d.e(iRound), a0.d.e(iRound2));
        int iRed = Color.red(iRgb);
        int iGreen = Color.green(iRgb);
        int iBlue = Color.blue(iRgb);
        int iAlpha = Color.alpha(i7);
        if (iRed > 255) {
            iRed = 255;
        }
        if (iGreen > 255) {
            iGreen = 255;
        }
        if (iBlue > 255) {
            iBlue = 255;
        }
        return Color.argb(iAlpha, iRed, iGreen, iBlue);
    }

    public final int e(int i7, boolean z10) {
        Context context = getContext();
        return z10 ? i7 - ((int) (((double) (1.5f * context.getResources().getDisplayMetrics().density)) + 0.5d)) : i7 - (((int) (((double) (1.5f * context.getResources().getDisplayMetrics().density)) + 0.5d)) * 2);
    }

    public final void f() {
        if (this.S == 2) {
            return;
        }
        TextPaint textPaint = new TextPaint(1);
        this.f3588s = textPaint;
        textPaint.setAntiAlias(true);
        int i7 = this.f3594v;
        if (i7 == 0) {
            i7 = this.f3592u;
        }
        int i10 = this.f3581l0;
        this.f3582m0 = i10;
        if (i10 == -1) {
            this.f3582m0 = this.f3596w.getColorForState(getDrawableState(), x1.j.e(getContext(), R$attr.couiDefaultTextColor, 0));
        }
        this.f3588s.setTextSize(i7);
        q5.a.a(this.f3588s);
        this.f3602z = this.f3588s.getFontMetricsInt();
        b();
    }

    public final void g(Canvas canvas, float f2, float f10, float f11, float f12) {
        Drawable drawable = this.f3613k;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.f3613k.getIntrinsicHeight();
            int i7 = ((int) (f11 - intrinsicWidth)) / 2;
            int i10 = ((int) (f12 - intrinsicHeight)) / 2;
            int i11 = intrinsicWidth + i7;
            int i12 = intrinsicHeight + i10;
            this.f3613k.setBounds(i7, i10, i11, i12);
            Drawable drawable2 = this.f3613k;
            int i13 = this.f3582m0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(i13, mode);
            this.f3613k.draw(canvas);
            if (this.D) {
                canvas.save();
                this.f3614l.setBounds(i7, i10, i11, i12);
                this.f3614l.setColorFilter(this.f3575f0, mode);
                if (getLayoutDirection() == 1) {
                    canvas.clipRect(f11 - this.C, f10, f11, f12);
                } else {
                    canvas.clipRect(f2, f10, this.C, f12);
                }
                this.f3614l.draw(canvas);
                canvas.restore();
                this.D = false;
            }
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ProgressBar.class.getName();
    }

    public final void h(Canvas canvas, boolean z10, Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.M.setColor(this.V == null ? d(this.T) : this.W);
        if (!z10) {
            this.M.setColor(this.f3571a0 == null ? d(this.U) : this.f3572b0);
        }
        int width = (this.P - bitmap.getWidth()) / 2;
        int height = (this.R - bitmap.getHeight()) / 2;
        this.N.setAlpha(this.H);
        this.O.setAlpha(this.I);
        canvas.save();
        canvas.clipPath(this.E);
        canvas.drawColor(this.M.getColor());
        float f2 = width;
        float f10 = height;
        canvas.drawBitmap(bitmap, f2, f10, this.N);
        canvas.drawBitmap(bitmap2, f2, f10, this.O);
        canvas.restore();
        canvas.save();
    }

    public final void i(Canvas canvas, boolean z10) {
        canvas.translate(0.0f, 0.0f);
        this.B.setColor(this.V == null ? d(this.T) : this.W);
        if (!z10) {
            this.B.setColor(this.f3571a0 == null ? d(this.U) : this.f3572b0);
        }
        canvas.drawPath(this.E, this.B);
        canvas.translate(-0.0f, -0.0f);
    }

    public final void j(Canvas canvas, float f2, float f10, float f11, float f12) {
        if (this.f3590t != null) {
            this.f3588s.setTextSize(this.f3592u * this.f3585p0);
            float fMeasureText = this.f3588s.measureText(this.f3590t);
            int i7 = this.f3598x;
            float f13 = (((f11 - fMeasureText) - (i7 * 2)) / 2.0f) + i7;
            Paint.FontMetricsInt fontMetricsInt = this.f3602z;
            float f14 = ((f12 - fontMetricsInt.descent) - fontMetricsInt.ascent) / 2.0f;
            canvas.drawText(this.f3590t, f13, f14, this.f3588s);
            if (this.D) {
                this.f3588s.setColor(this.f3575f0);
                canvas.save();
                if (getLayoutDirection() == 1) {
                    canvas.clipRect(f11 - this.C, f10, f11, f12);
                } else {
                    canvas.clipRect(f2, f10, this.C, f12);
                }
                canvas.drawText(this.f3590t, f13, f14, this.f3588s);
                canvas.restore();
                this.D = false;
            }
        }
    }

    public final void k(boolean z10) {
        if (this.f3599x0) {
            performHapticFeedback(302);
        }
        if (this.f3586q0) {
            ValueAnimator valueAnimator = this.f3591t0;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            int i7 = this.S;
            x3.b bVar = this.f3597w0;
            if (i7 == 0 || i7 == 1) {
                ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("brightnessHolder", this.f3578i0, 1.0f), PropertyValuesHolder.ofFloat("narrowHolderX", this.f3584o0, 0.0f), PropertyValuesHolder.ofFloat("narrowHolderY", this.f3583n0, 0.0f), PropertyValuesHolder.ofFloat("narrowHolderFont", this.f3585p0, 1.0f));
                this.f3593u0 = valueAnimatorOfPropertyValuesHolder;
                valueAnimatorOfPropertyValuesHolder.setInterpolator(bVar);
                this.f3593u0.setDuration(340L);
                this.f3593u0.addUpdateListener(new k(this, 2));
                this.f3593u0.addListener(new o2(this, z10));
                this.f3593u0.start();
            } else if (i7 == 2) {
                ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("circleRadiusHolder", this.G, this.F), PropertyValuesHolder.ofFloat("circleBrightnessHolder", this.f3578i0, 1.0f), PropertyValuesHolder.ofInt("circleInAlphaHolder", 0, 255), PropertyValuesHolder.ofInt("circleOutAlphaHolder", 255, 0));
                this.f3593u0 = valueAnimatorOfPropertyValuesHolder2;
                valueAnimatorOfPropertyValuesHolder2.setInterpolator(bVar);
                this.f3593u0.setDuration(340L);
                this.f3593u0.addUpdateListener(new k(this, 3));
                this.f3593u0.addListener(new androidx.appcompat.widget.d(3, this));
                this.f3593u0.start();
            }
            this.f3586q0 = false;
        }
    }

    public final void l() {
        int i7 = this.S;
        Path path = this.E;
        if (i7 == 2) {
            float f2 = (float) ((((double) this.P) * 1.0d) / 2.0d);
            float f10 = (float) ((((double) this.R) * 1.0d) / 2.0d);
            float f11 = this.G;
            b5.b.a(path, new RectF(f2 - f11, f10 - f11, f2 + f11, f10 + f11), this.A);
            return;
        }
        float f12 = this.f3584o0;
        float f13 = this.f3583n0;
        float width = getWidth() - this.f3584o0;
        float height = getHeight() - this.f3583n0;
        RectF rectF = new RectF(f12, f13, width, height);
        if (!(ra.i.b() == 1)) {
            b5.b.a(path, rectF, ((height - f13) / 2.0f) - this.f3577h0);
            return;
        }
        path.reset();
        this.f3603z0.addSmoothRoundRect(rectF, (getScaleY() * rectF.height()) / 2.0f, (getScaleY() * rectF.height()) / 2.0f, Path.Direction.CCW);
        invalidateOutline();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.S == 2) {
            Bitmap bitmap = this.J;
            if (bitmap == null || bitmap.isRecycled()) {
                Bitmap bitmapC = c(R$drawable.coui_install_load_progress_circle_load);
                this.J = bitmapC;
                this.J = ra.i.o(bitmapC, this.V == null ? this.T : this.W);
            }
            Bitmap bitmap2 = this.K;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                this.K = c(R$drawable.coui_install_load_progress_circle_reload);
            }
            Bitmap bitmap3 = this.L;
            if (bitmap3 == null || bitmap3.isRecycled()) {
                this.L = c(R$drawable.coui_install_load_progress_circle_pause);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Locale locale = Locale.getDefault();
        if (this.S != 0 || this.f3580k0.getLanguage().equalsIgnoreCase(locale.getLanguage())) {
            return;
        }
        this.f3580k0 = locale;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_width_in_foreign_language);
        if ("zh".equalsIgnoreCase(this.f3580k0.getLanguage())) {
            this.P -= dimensionPixelSize;
            this.Q -= dimensionPixelSize;
        } else {
            this.P += dimensionPixelSize;
            this.Q += dimensionPixelSize;
        }
        invalidate();
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, android.view.View
    public final void onDetachedFromWindow() {
        if (this.S == 2) {
            Bitmap bitmap = this.J;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.J.recycle();
            }
            Bitmap bitmap2 = this.L;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                this.L.recycle();
            }
            Bitmap bitmap3 = this.K;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                this.K.recycle();
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f2;
        int i7;
        super.onDraw(canvas);
        float f10 = this.f3584o0;
        float f11 = this.f3583n0;
        float width = getWidth() - this.f3584o0;
        getHeight();
        int i10 = this.f3608e;
        int i11 = this.f3576g0;
        if (i10 == 3) {
            if (this.S == 2) {
                h(canvas, true, this.K, this.L);
                return;
            }
            i(canvas, true);
            TextPaint textPaint = this.f3588s;
            if (this.f3573c0) {
                i11 = this.d0;
            }
            textPaint.setColor(i11);
            this.D = false;
            if (this.f3613k == null) {
                j(canvas, f10, f11, this.P, this.R);
                return;
            } else {
                g(canvas, f10, f11, this.P, this.R);
                return;
            }
        }
        int i12 = i11;
        int i13 = this.T;
        if (i10 == 0) {
            int i14 = this.S;
            if (i14 == 2) {
                h(canvas, false, this.J, this.L);
            } else if (i14 == 1) {
                i(canvas, true);
            } else {
                i(canvas, false);
            }
            int i15 = this.S;
            if (i15 == 1) {
                TextPaint textPaint2 = this.f3588s;
                if (this.f3573c0) {
                    i12 = this.d0;
                }
                textPaint2.setColor(i12);
            } else if (i15 == 0) {
                this.f3588s.setColor(this.f3574e0 == null ? i13 : this.d0);
            }
        }
        int i16 = this.f3608e;
        if (i16 == 1 || i16 == 2) {
            if (this.S != 2) {
                if (this.f3611h) {
                    f2 = this.f3612i;
                    i7 = this.f3610g;
                } else {
                    f2 = this.f3609f;
                    i7 = this.f3610g;
                }
                float f12 = f2 / i7;
                int i17 = this.P;
                int i18 = this.f3584o0;
                this.C = ((int) (f12 * (i17 - (i18 * 2)))) + i18;
                i(canvas, false);
                canvas.save();
                if (getLayoutDirection() == 1) {
                    canvas.translate(0.0f, 0.0f);
                    canvas.clipRect((width - this.C) + 0.0f, f11, width, this.R);
                    canvas.translate(-0.0f, 0.0f);
                } else {
                    canvas.clipRect(f10, f11, this.C, this.R);
                }
                if (this.S != 2) {
                    i(canvas, true);
                    canvas.restore();
                }
                this.D = true;
                TextPaint textPaint3 = this.f3588s;
                if (this.f3574e0 != null) {
                    i13 = this.d0;
                }
                textPaint3.setColor(i13);
            } else if (i16 == 1) {
                h(canvas, true, this.L, this.K);
            } else if (i16 == 2) {
                h(canvas, true, this.K, this.L);
            }
        }
        if (this.S != 2) {
            if (this.f3613k == null) {
                j(canvas, f10, f11, this.P, this.R);
            } else {
                g(canvas, f10, f11, this.P, this.R);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setItemCount(this.f3610g);
        accessibilityEvent.setCurrentItemIndex(this.f3609f);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String str2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        int i7 = this.f3608e;
        if ((i7 == 0 || i7 == 3 || i7 == 2) && (str = this.f3590t) != null) {
            accessibilityNodeInfo.setContentDescription(str);
        } else {
            if (i7 != 1 || (str2 = this.f3601y0) == null) {
                return;
            }
            accessibilityNodeInfo.setContentDescription(str2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i7, int i10) {
        setMeasuredDimension(this.P, this.R);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        l();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10 = false;
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.f3599x0) {
                performHapticFeedback(302);
            }
            if (!this.f3586q0) {
                ValueAnimator valueAnimator = this.f3593u0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    valueAnimator.cancel();
                }
                int i7 = this.S;
                x3.b bVar = this.f3595v0;
                if (i7 == 0 || i7 == 1) {
                    ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("brightnessHolder", 1.0f, this.f3579j0), PropertyValuesHolder.ofFloat("narrowHolderX", 0.0f, getMeasuredWidth() * 0.05f), PropertyValuesHolder.ofFloat("narrowHolderY", 0.0f, getMeasuredHeight() * 0.05f), PropertyValuesHolder.ofFloat("narrowHolderFont", 1.0f, 0.92f));
                    this.f3591t0 = valueAnimatorOfPropertyValuesHolder;
                    valueAnimatorOfPropertyValuesHolder.setInterpolator(bVar);
                    this.f3591t0.setDuration(200L);
                    this.f3591t0.addUpdateListener(new k(this, 0));
                    this.f3591t0.start();
                } else if (i7 == 2) {
                    ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("circleRadiusHolder", this.G, this.F * 0.9f), PropertyValuesHolder.ofFloat("circleBrightnessHolder", this.f3578i0, this.f3579j0));
                    this.f3591t0 = valueAnimatorOfPropertyValuesHolder2;
                    valueAnimatorOfPropertyValuesHolder2.setInterpolator(bVar);
                    this.f3591t0.setDuration(200L);
                    this.f3591t0.addUpdateListener(new k(this, 1));
                    this.f3591t0.start();
                }
                this.f3586q0 = true;
                return true;
            }
        } else {
            if (action == 1) {
                float x5 = motionEvent.getX();
                float y5 = motionEvent.getY();
                if (x5 >= 0.0f && x5 <= this.P && y5 >= 0.0f && y5 <= this.R) {
                    z10 = true;
                }
                k(z10);
                return true;
            }
            if (action == 3) {
                k(false);
                return true;
            }
        }
        return true;
    }

    @Deprecated
    public void setBtnTextColor(int i7) {
        this.d0 = i7;
        this.f3573c0 = true;
        invalidate();
    }

    public void setBtnTextColorBySurpassProgress(int i7) {
        this.f3575f0 = i7;
        invalidate();
    }

    public void setBtnTextColorStateList(ColorStateList colorStateList) {
        this.f3574e0 = colorStateList;
        if (colorStateList == null) {
            setBtnTextColor(-1);
        } else {
            setBtnTextColor(colorStateList.getDefaultColor());
        }
    }

    public void setDefaultTextSize(int i7) {
        this.f3592u = i7;
    }

    public void setDisabledColor(int i7) {
        this.f3587r0 = i7;
    }

    public void setDownloadingContentDecrpition(String str) {
        this.f3601y0 = str;
    }

    public void setIsNeedVibrate(boolean z10) {
        this.f3599x0 = z10;
    }

    public void setLoadStyle(int i7) {
        if (i7 != 2) {
            this.S = i7;
            this.B = new Paint(1);
            if (this.f3588s != null || this.f3596w == null) {
                return;
            }
            f();
            return;
        }
        this.S = 2;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.N = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint(1);
        this.O = paint3;
        paint3.setAntiAlias(true);
        this.J = c(R$drawable.coui_install_load_progress_circle_load);
        this.K = c(R$drawable.coui_install_load_progress_circle_reload);
        this.L = c(R$drawable.coui_install_load_progress_circle_pause);
        int iE = e(getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_default_circle_radius), true);
        this.F = iE;
        this.G = iE;
    }

    public void setMaxBrightness(int i7) {
        this.f3579j0 = i7;
    }

    public void setText(String str) {
        if (str.equals(this.f3590t)) {
            return;
        }
        this.f3590t = str;
        if (this.f3588s != null) {
            b();
        }
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTextColor(int i7) {
        if (i7 != 0) {
            this.f3581l0 = i7;
        }
    }

    public void setTextId(int i7) {
        setText(getResources().getString(i7));
    }

    public void setTextPadding(int i7) {
        this.f3598x = i7;
    }

    public void setTextSize(int i7) {
        if (i7 != 0) {
            this.f3594v = i7;
        }
    }

    @Deprecated
    public void setThemeColor(int i7) {
        this.W = i7;
        Bitmap bitmap = this.J;
        if (bitmap == null || bitmap.isRecycled()) {
            this.J = c(R$drawable.coui_install_load_progress_circle_load);
        }
        this.J = ra.i.o(this.J, this.W);
        invalidate();
    }

    public void setThemeColorStateList(ColorStateList colorStateList) {
        this.V = colorStateList;
        if (colorStateList == null) {
            setThemeColor(-1);
        } else {
            setThemeColor(colorStateList.getDefaultColor());
        }
    }

    @Deprecated
    public void setThemeSecondaryColor(int i7) {
        this.f3572b0 = i7;
        invalidate();
    }

    public void setThemeSecondaryColorStateList(ColorStateList colorStateList) {
        this.f3571a0 = colorStateList;
        if (colorStateList == null) {
            setThemeSecondaryColor(-1);
        } else {
            setThemeSecondaryColor(colorStateList.getDefaultColor());
        }
    }

    public void setTouchModeHeight(int i7) {
        this.R = i7;
    }

    public void setTouchModeWidth(int i7) {
        this.P = i7;
        this.Q = e(i7, false);
        if (this.f3588s != null) {
            b();
        }
        requestLayout();
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.progressbar.R$attr.couiInstallLoadProgressStyle);
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, R$style.Widget_COUI_COUILoadProgress_InstallDownload);
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet, int i7, int i10) {
        super(context, attributeSet, i7);
        this.f3588s = null;
        this.f3594v = 0;
        this.f3598x = 0;
        this.f3600y = null;
        this.f3602z = null;
        this.A = 0;
        this.B = null;
        this.C = 0;
        this.D = false;
        Path path = new Path();
        this.E = path;
        this.F = 0;
        this.G = 0.0f;
        this.H = 255;
        this.I = 0;
        this.M = null;
        this.N = null;
        this.O = null;
        this.S = 0;
        this.f3573c0 = false;
        this.f3578i0 = 1.0f;
        this.f3581l0 = -1;
        this.f3583n0 = 0;
        this.f3584o0 = 0;
        this.f3585p0 = 1.0f;
        this.f3589s0 = new float[3];
        setForceDarkAllowed(false);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(A0);
        this.T = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.U = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f3580k0 = Locale.getDefault();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadProgress, i7, i10);
        Resources resources = getResources();
        int i11 = R$color.coui_install_load_progress_text_color_in_progress;
        this.f3576g0 = resources.getColor(i11);
        this.f3575f0 = getResources().getColor(i11);
        this.f3599x0 = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUILoadProgress_loadingButtonNeedVibrate, false);
        Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(R$styleable.COUILoadProgress_couiDefaultDrawable);
        if (drawable != null) {
            setButtonDrawable(drawable);
        }
        setState(typedArrayObtainStyledAttributes2.getInteger(R$styleable.COUILoadProgress_couiState, 0));
        typedArrayObtainStyledAttributes2.recycle();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_textsize);
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInstallLoadProgress, i7, i10);
        setLoadStyle(typedArrayObtainStyledAttributes3.getInteger(R$styleable.COUIInstallLoadProgress_couiStyle, 0));
        typedArrayObtainStyledAttributes3.getDrawable(R$styleable.COUIInstallLoadProgress_couiInstallGiftBg);
        this.R = typedArrayObtainStyledAttributes3.getDimensionPixelSize(R$styleable.COUIInstallLoadProgress_couiInstallViewHeight, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(R$styleable.COUIInstallLoadProgress_couiInstallViewWidth, 0);
        this.P = dimensionPixelOffset;
        this.Q = e(dimensionPixelOffset, false);
        this.f3579j0 = typedArrayObtainStyledAttributes3.getFloat(R$styleable.COUIInstallLoadProgress_brightness, 0.8f);
        this.f3587r0 = typedArrayObtainStyledAttributes3.getColor(R$styleable.COUIInstallLoadProgress_disabledColor, 0);
        this.f3595v0 = new x3.b(2);
        this.f3597w0 = new x3.b(2);
        int i12 = this.S;
        if (i12 != 2) {
            if (i12 == 1) {
                this.A = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_round_border_radius);
            } else {
                this.A = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_round_border_radius_small);
                if (!"zh".equalsIgnoreCase(this.f3580k0.getLanguage())) {
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_width_in_foreign_language);
                    this.P += dimensionPixelSize2;
                    this.Q += dimensionPixelSize2;
                }
            }
            this.f3596w = typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiInstallDefaultColor);
            this.f3598x = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(R$styleable.COUIInstallLoadProgress_couiInstallPadding, 0);
            this.f3590t = typedArrayObtainStyledAttributes3.getString(R$styleable.COUIInstallLoadProgress_couiInstallTextview);
            this.f3592u = typedArrayObtainStyledAttributes3.getDimensionPixelSize(R$styleable.COUIInstallLoadProgress_couiInstallTextsize, dimensionPixelSize);
            this.f3592u = (int) q5.a.c(this.f3592u, getResources().getConfiguration().fontScale, 2);
            this.f3600y = getResources().getString(R$string.coui_install_load_progress_apostrophe);
        } else {
            this.A = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_circle_round_border_radius);
        }
        setThemeColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeColor));
        setThemeSecondaryColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeColorSecondary));
        setBtnTextColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeTextColor));
        typedArrayObtainStyledAttributes3.recycle();
        this.f3577h0 = getResources().getDimension(R$dimen.coui_install_download_progress_round_border_radius_offset);
        if (ra.i.b() == 1) {
            this.f3603z0 = new OplusPathAdapter(path, 1);
            setOutlineProvider(new j(this, 0));
            setClipToOutline(true);
        }
        f();
    }
}
