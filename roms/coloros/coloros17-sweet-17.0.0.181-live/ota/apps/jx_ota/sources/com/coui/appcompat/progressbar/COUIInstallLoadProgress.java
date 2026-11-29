package com.coui.appcompat.progressbar;

import a2.y;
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
import androidx.appcompat.widget.c4;
import androidx.appcompat.widget.p2;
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
    public static final int[] I0 = {R$attr.couiColorPrimary, R$attr.couiColorSecondary};
    public TextPaint A;
    public final float[] A0;
    public String B;
    public ValueAnimator B0;
    public int C;
    public ValueAnimator C0;
    public int D;
    public final com.coui.appcompat.animation.b D0;
    public final ColorStateList E;
    public final com.coui.appcompat.animation.b E0;
    public int F;
    public boolean F0;
    public final String G;
    public String G0;
    public Paint.FontMetricsInt H;
    public final OplusPathAdapter H0;
    public final int I;
    public Paint J;
    public int K;
    public boolean L;
    public final Path M;
    public int N;
    public float O;
    public int P;
    public int Q;
    public Bitmap R;
    public Bitmap S;
    public Bitmap T;
    public Paint U;
    public Paint V;
    public Paint W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f4406a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f4407b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4408c0;
    public int d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f4409e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f4410f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ColorStateList f4411g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f4412h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ColorStateList f4413i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f4414j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f4415k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f4416l0;
    public ColorStateList m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f4417n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int f4418o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final float f4419p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f4420q0;
    public float r0;
    public Locale s0;
    public int t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f4421u0;
    public int v0;
    public int w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public float f4422x0;
    public boolean y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f4423z0;

    public COUIInstallLoadProgress(Context context) {
        this(context, null);
    }

    public final void b() {
        int iLastIndexOf;
        int i9 = this.f4407b0;
        String strSubstring = this.B;
        int iBreakText = this.A.breakText(strSubstring, true, i9, null);
        if (iBreakText != 0 && iBreakText != strSubstring.length()) {
            strSubstring = strSubstring.substring(0, iBreakText - 1);
        }
        if (strSubstring.length() <= 0 || strSubstring.length() >= this.B.length()) {
            return;
        }
        int i10 = this.f4407b0 - (this.F * 2);
        TextPaint textPaint = this.A;
        String str = this.G;
        int iBreakText2 = this.A.breakText(strSubstring, true, i10 - ((int) textPaint.measureText(str)), null);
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
        this.B = androidx.view.e.l(strSubstring, str);
    }

    public final Bitmap c(int i9) {
        Drawable drawable = getContext().getDrawable(i9);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final int d(int i9) {
        float f3;
        float fAbs;
        int iRound;
        int iRound2;
        if (!isEnabled()) {
            return this.f4423z0;
        }
        ThreadLocal threadLocal = u.a.f13206a;
        float fRed = Color.red(i9) / 255.0f;
        float fGreen = Color.green(i9) / 255.0f;
        float fBlue = Color.blue(i9) / 255.0f;
        float fMax = Math.max(fRed, Math.max(fGreen, fBlue));
        float fMin = Math.min(fRed, Math.min(fGreen, fBlue));
        float f10 = fMax - fMin;
        float f11 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f3 = 0.0f;
            fAbs = 0.0f;
        } else {
            if (fMax == fRed) {
                f3 = ((fGreen - fBlue) / f10) % 6.0f;
            } else {
                f3 = fMax == fGreen ? ((fBlue - fRed) / f10) + 2.0f : 4.0f + ((fRed - fGreen) / f10);
            }
            fAbs = f10 / (1.0f - Math.abs((f11 * 2.0f) - 1.0f));
        }
        float f12 = (f3 * 60.0f) % 360.0f;
        if (f12 < 0.0f) {
            f12 += 360.0f;
        }
        float fMin2 = f12 < 0.0f ? 0.0f : Math.min(f12, 360.0f);
        float[] fArr = this.A0;
        int iRound3 = 0;
        fArr[0] = fMin2;
        fArr[1] = fAbs < 0.0f ? 0.0f : Math.min(fAbs, 1.0f);
        float fMin3 = f11 >= 0.0f ? Math.min(f11, 1.0f) : 0.0f;
        fArr[2] = fMin3;
        float f13 = fMin3 * this.f4420q0;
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
        int iRgb = Color.rgb(u.a.e(iRound3), u.a.e(iRound), u.a.e(iRound2));
        int iRed = Color.red(iRgb);
        int iGreen = Color.green(iRgb);
        int iBlue = Color.blue(iRgb);
        int iAlpha = Color.alpha(i9);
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

    public final int e(int i9, boolean z10) {
        Context context = getContext();
        return i9 - (z10 ? (int) (((double) (1.5f * context.getResources().getDisplayMetrics().density)) + 0.5d) : ((int) (((double) (1.5f * context.getResources().getDisplayMetrics().density)) + 0.5d)) * 2);
    }

    public final void f() {
        if (this.d0 == 2) {
            return;
        }
        TextPaint textPaint = new TextPaint(1);
        this.A = textPaint;
        textPaint.setAntiAlias(true);
        int i9 = this.D;
        if (i9 == 0) {
            i9 = this.C;
        }
        int i10 = this.t0;
        this.f4421u0 = i10;
        if (i10 == -1) {
            this.f4421u0 = this.E.getColorForState(getDrawableState(), a8.e.w(getContext(), R$attr.couiDefaultTextColor, 0));
        }
        this.A.setTextSize(i9);
        v2.a.a(this.A);
        this.H = this.A.getFontMetricsInt();
        b();
    }

    public final void g(Canvas canvas, float f3, float f10, float f11, float f12) {
        Drawable drawable = this.f4433p;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.f4433p.getIntrinsicHeight();
            int i9 = ((int) (f11 - intrinsicWidth)) / 2;
            int i10 = ((int) (f12 - intrinsicHeight)) / 2;
            int i11 = intrinsicWidth + i9;
            int i12 = intrinsicHeight + i10;
            this.f4433p.setBounds(i9, i10, i11, i12);
            Drawable drawable2 = this.f4433p;
            int i13 = this.f4421u0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(i13, mode);
            this.f4433p.draw(canvas);
            if (this.L) {
                canvas.save();
                this.f4434r.setBounds(i9, i10, i11, i12);
                this.f4434r.setColorFilter(this.f4417n0, mode);
                if (c4.a(this)) {
                    canvas.clipRect(f11 - this.K, f10, f11, f12);
                } else {
                    canvas.clipRect(f3, f10, this.K, f12);
                }
                this.f4434r.draw(canvas);
                canvas.restore();
                this.L = false;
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
        this.U.setColor(this.f4411g0 == null ? d(this.f4409e0) : this.f4412h0);
        if (!z10) {
            this.U.setColor(this.f4413i0 == null ? d(this.f4410f0) : this.f4414j0);
        }
        int width = (this.f4406a0 - bitmap.getWidth()) / 2;
        int height = (this.f4408c0 - bitmap.getHeight()) / 2;
        this.V.setAlpha(this.P);
        this.W.setAlpha(this.Q);
        canvas.save();
        canvas.clipPath(this.M);
        canvas.drawColor(this.U.getColor());
        float f3 = width;
        float f10 = height;
        canvas.drawBitmap(bitmap, f3, f10, this.V);
        canvas.drawBitmap(bitmap2, f3, f10, this.W);
        canvas.restore();
        canvas.save();
    }

    public final void i(Canvas canvas, boolean z10) {
        canvas.translate(0.0f, 0.0f);
        this.J.setColor(this.f4411g0 == null ? d(this.f4409e0) : this.f4412h0);
        if (!z10) {
            this.J.setColor(this.f4413i0 == null ? d(this.f4410f0) : this.f4414j0);
        }
        canvas.drawPath(this.M, this.J);
        canvas.translate(-0.0f, -0.0f);
    }

    public final void j(Canvas canvas, float f3, float f10, float f11, float f12) {
        if (this.B != null) {
            this.A.setTextSize(this.C * this.f4422x0);
            float fMeasureText = this.A.measureText(this.B);
            int i9 = this.F;
            float f13 = (((f11 - fMeasureText) - (i9 * 2)) / 2.0f) + i9;
            Paint.FontMetricsInt fontMetricsInt = this.H;
            float f14 = ((f12 - fontMetricsInt.descent) - fontMetricsInt.ascent) / 2.0f;
            canvas.drawText(this.B, f13, f14, this.A);
            if (this.L) {
                this.A.setColor(this.f4417n0);
                canvas.save();
                if (c4.a(this)) {
                    canvas.clipRect(f11 - this.K, f10, f11, f12);
                } else {
                    canvas.clipRect(f3, f10, this.K, f12);
                }
                canvas.drawText(this.B, f13, f14, this.A);
                canvas.restore();
                this.L = false;
            }
        }
    }

    public final void k(boolean z10) {
        if (this.F0) {
            performHapticFeedback(302);
        }
        if (this.y0) {
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            int i9 = this.d0;
            com.coui.appcompat.animation.b bVar = this.E0;
            if (i9 == 0 || i9 == 1) {
                ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("brightnessHolder", this.f4420q0, 1.0f), PropertyValuesHolder.ofFloat("narrowHolderX", this.w0, 0.0f), PropertyValuesHolder.ofFloat("narrowHolderY", this.v0, 0.0f), PropertyValuesHolder.ofFloat("narrowHolderFont", this.f4422x0, 1.0f));
                this.C0 = valueAnimatorOfPropertyValuesHolder;
                valueAnimatorOfPropertyValuesHolder.setInterpolator(bVar);
                this.C0.setDuration(340L);
                this.C0.addUpdateListener(new j(this, 2));
                this.C0.addListener(new p2(this, z10));
                this.C0.start();
            } else if (i9 == 2) {
                ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("circleRadiusHolder", this.O, this.N), PropertyValuesHolder.ofFloat("circleBrightnessHolder", this.f4420q0, 1.0f), PropertyValuesHolder.ofInt("circleInAlphaHolder", 0, 255), PropertyValuesHolder.ofInt("circleOutAlphaHolder", 255, 0));
                this.C0 = valueAnimatorOfPropertyValuesHolder2;
                valueAnimatorOfPropertyValuesHolder2.setInterpolator(bVar);
                this.C0.setDuration(340L);
                this.C0.addUpdateListener(new j(this, 3));
                this.C0.addListener(new y(this, 3));
                this.C0.start();
            }
            this.y0 = false;
        }
    }

    public final void l() {
        int i9 = this.d0;
        Path path = this.M;
        if (i9 == 2) {
            float f3 = (float) ((((double) this.f4406a0) * 1.0d) / 2.0d);
            float f10 = (float) ((((double) this.f4408c0) * 1.0d) / 2.0d);
            float f11 = this.O;
            u4.d.H(path, new RectF(f3 - f11, f10 - f11, f3 + f11, f10 + f11), this.I);
            return;
        }
        float f12 = this.w0;
        float f13 = this.v0;
        float width = getWidth() - this.w0;
        float height = getHeight() - this.v0;
        RectF rectF = new RectF(f12, f13, width, height);
        if (!(o9.e.t() == 1)) {
            u4.d.H(path, rectF, ((height - f13) / 2.0f) - this.f4419p0);
            return;
        }
        path.reset();
        this.H0.addSmoothRoundRect(rectF, (getScaleY() * rectF.height()) / 2.0f, (getScaleY() * rectF.height()) / 2.0f, Path.Direction.CCW);
        invalidateOutline();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d0 == 2) {
            Bitmap bitmap = this.R;
            if (bitmap == null || bitmap.isRecycled()) {
                Bitmap bitmapC = c(R$drawable.coui_install_load_progress_circle_load);
                this.R = bitmapC;
                this.R = e9.a.d0(bitmapC, this.f4411g0 == null ? this.f4409e0 : this.f4412h0);
            }
            Bitmap bitmap2 = this.S;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                this.S = c(R$drawable.coui_install_load_progress_circle_reload);
            }
            Bitmap bitmap3 = this.T;
            if (bitmap3 == null || bitmap3.isRecycled()) {
                this.T = c(R$drawable.coui_install_load_progress_circle_pause);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Locale locale = Locale.getDefault();
        if (this.d0 != 0 || this.s0.getLanguage().equalsIgnoreCase(locale.getLanguage())) {
            return;
        }
        this.s0 = locale;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_width_in_foreign_language);
        if ("zh".equalsIgnoreCase(this.s0.getLanguage())) {
            this.f4406a0 -= dimensionPixelSize;
            this.f4407b0 -= dimensionPixelSize;
        } else {
            this.f4406a0 += dimensionPixelSize;
            this.f4407b0 += dimensionPixelSize;
        }
        invalidate();
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, android.view.View
    public final void onDetachedFromWindow() {
        if (this.d0 == 2) {
            Bitmap bitmap = this.R;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.R.recycle();
            }
            Bitmap bitmap2 = this.T;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                this.T.recycle();
            }
            Bitmap bitmap3 = this.S;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                this.S.recycle();
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f3;
        int i9;
        super.onDraw(canvas);
        float f10 = this.w0;
        float f11 = this.v0;
        float width = getWidth() - this.w0;
        getHeight();
        int i10 = this.f4427e;
        int i11 = this.f4418o0;
        if (i10 == 3) {
            if (this.d0 == 2) {
                h(canvas, true, this.S, this.T);
                return;
            }
            i(canvas, true);
            TextPaint textPaint = this.A;
            if (this.f4415k0) {
                i11 = this.f4416l0;
            }
            textPaint.setColor(i11);
            this.L = false;
            if (this.f4433p == null) {
                j(canvas, f10, f11, this.f4406a0, this.f4408c0);
                return;
            } else {
                g(canvas, f10, f11, this.f4406a0, this.f4408c0);
                return;
            }
        }
        int i12 = this.f4409e0;
        if (i10 == 0) {
            int i13 = this.d0;
            if (i13 == 2) {
                h(canvas, false, this.R, this.T);
            } else if (i13 == 1) {
                i(canvas, true);
            } else {
                i(canvas, false);
            }
            int i14 = this.d0;
            if (i14 == 1) {
                TextPaint textPaint2 = this.A;
                if (this.f4415k0) {
                    i11 = this.f4416l0;
                }
                textPaint2.setColor(i11);
            } else if (i14 == 0) {
                this.A.setColor(this.m0 == null ? i12 : this.f4416l0);
            }
        }
        int i15 = this.f4427e;
        if (i15 == 1 || i15 == 2) {
            if (this.d0 != 2) {
                if (this.f4430h) {
                    f3 = this.f4431i;
                    i9 = this.f4429g;
                } else {
                    f3 = this.f4428f;
                    i9 = this.f4429g;
                }
                float f12 = f3 / i9;
                int i16 = this.f4406a0;
                int i17 = this.w0;
                this.K = ((int) (f12 * (i16 - (i17 * 2)))) + i17;
                i(canvas, false);
                canvas.save();
                if (c4.a(this)) {
                    canvas.translate(0.0f, 0.0f);
                    canvas.clipRect((width - this.K) + 0.0f, f11, width, this.f4408c0);
                    canvas.translate(-0.0f, 0.0f);
                } else {
                    canvas.clipRect(f10, f11, this.K, this.f4408c0);
                }
                if (this.d0 != 2) {
                    i(canvas, true);
                    canvas.restore();
                }
                this.L = true;
                TextPaint textPaint3 = this.A;
                if (this.m0 != null) {
                    i12 = this.f4416l0;
                }
                textPaint3.setColor(i12);
            } else if (i15 == 1) {
                h(canvas, true, this.T, this.S);
            } else if (i15 == 2) {
                h(canvas, true, this.S, this.T);
            }
        }
        if (this.d0 != 2) {
            if (this.f4433p == null) {
                j(canvas, f10, f11, this.f4406a0, this.f4408c0);
            } else {
                g(canvas, f10, f11, this.f4406a0, this.f4408c0);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setItemCount(this.f4429g);
        accessibilityEvent.setCurrentItemIndex(this.f4428f);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String str2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        int i9 = this.f4427e;
        if ((i9 == 0 || i9 == 3 || i9 == 2) && (str = this.B) != null) {
            accessibilityNodeInfo.setContentDescription(str);
        } else {
            if (i9 != 1 || (str2 = this.G0) == null) {
                return;
            }
            accessibilityNodeInfo.setContentDescription(str2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        setMeasuredDimension(this.f4406a0, this.f4408c0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        l();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10 = false;
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.F0) {
                performHapticFeedback(302);
            }
            if (!this.y0) {
                ValueAnimator valueAnimator = this.C0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    valueAnimator.cancel();
                }
                int i9 = this.d0;
                com.coui.appcompat.animation.b bVar = this.D0;
                if (i9 == 0 || i9 == 1) {
                    ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("brightnessHolder", 1.0f, this.r0), PropertyValuesHolder.ofFloat("narrowHolderX", 0.0f, getMeasuredWidth() * 0.05f), PropertyValuesHolder.ofFloat("narrowHolderY", 0.0f, getMeasuredHeight() * 0.05f), PropertyValuesHolder.ofFloat("narrowHolderFont", 1.0f, 0.92f));
                    this.B0 = valueAnimatorOfPropertyValuesHolder;
                    valueAnimatorOfPropertyValuesHolder.setInterpolator(bVar);
                    this.B0.setDuration(200L);
                    this.B0.addUpdateListener(new j(this, 0));
                    this.B0.start();
                } else if (i9 == 2) {
                    ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("circleRadiusHolder", this.O, this.N * 0.9f), PropertyValuesHolder.ofFloat("circleBrightnessHolder", this.f4420q0, this.r0));
                    this.B0 = valueAnimatorOfPropertyValuesHolder2;
                    valueAnimatorOfPropertyValuesHolder2.setInterpolator(bVar);
                    this.B0.setDuration(200L);
                    this.B0.addUpdateListener(new j(this, 1));
                    this.B0.start();
                }
                this.y0 = true;
            }
        } else if (action == 1) {
            float x = motionEvent.getX();
            float y6 = motionEvent.getY();
            if (x >= 0.0f && x <= this.f4406a0 && y6 >= 0.0f && y6 <= this.f4408c0) {
                z10 = true;
            }
            k(z10);
        } else if (action == 3) {
            k(false);
        }
        return true;
    }

    @Deprecated
    public void setBtnTextColor(int i9) {
        this.f4416l0 = i9;
        this.f4415k0 = true;
        invalidate();
    }

    public void setBtnTextColorBySurpassProgress(int i9) {
        this.f4417n0 = i9;
        invalidate();
    }

    public void setBtnTextColorStateList(ColorStateList colorStateList) {
        this.m0 = colorStateList;
        if (colorStateList == null) {
            setBtnTextColor(-1);
        } else {
            setBtnTextColor(colorStateList.getDefaultColor());
        }
    }

    public void setDefaultTextSize(int i9) {
        this.C = i9;
    }

    public void setDisabledColor(int i9) {
        this.f4423z0 = i9;
    }

    public void setDownloadingContentDecrpition(String str) {
        this.G0 = str;
    }

    public void setIsNeedVibrate(boolean z10) {
        this.F0 = z10;
    }

    public void setLoadStyle(int i9) {
        if (i9 != 2) {
            this.d0 = i9;
            this.J = new Paint(1);
            if (this.A != null || this.E == null) {
                return;
            }
            f();
            return;
        }
        this.d0 = 2;
        Paint paint = new Paint(1);
        this.U = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.V = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint(1);
        this.W = paint3;
        paint3.setAntiAlias(true);
        this.R = c(R$drawable.coui_install_load_progress_circle_load);
        this.S = c(R$drawable.coui_install_load_progress_circle_reload);
        this.T = c(R$drawable.coui_install_load_progress_circle_pause);
        int iE = e(getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_default_circle_radius), true);
        this.N = iE;
        this.O = iE;
    }

    public void setMaxBrightness(int i9) {
        this.r0 = i9;
    }

    public void setText(String str) {
        if (str.equals(this.B)) {
            return;
        }
        this.B = str;
        if (this.A != null) {
            b();
        }
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTextColor(int i9) {
        if (i9 != 0) {
            this.t0 = i9;
        }
    }

    public void setTextId(int i9) {
        setText(getResources().getString(i9));
    }

    public void setTextPadding(int i9) {
        this.F = i9;
    }

    public void setTextSize(int i9) {
        if (i9 != 0) {
            this.D = i9;
        }
    }

    @Deprecated
    public void setThemeColor(int i9) {
        this.f4412h0 = i9;
        Bitmap bitmap = this.R;
        if (bitmap == null || bitmap.isRecycled()) {
            this.R = c(R$drawable.coui_install_load_progress_circle_load);
        }
        this.R = e9.a.d0(this.R, this.f4412h0);
        invalidate();
    }

    public void setThemeColorStateList(ColorStateList colorStateList) {
        this.f4411g0 = colorStateList;
        if (colorStateList == null) {
            setThemeColor(-1);
        } else {
            setThemeColor(colorStateList.getDefaultColor());
        }
    }

    @Deprecated
    public void setThemeSecondaryColor(int i9) {
        this.f4414j0 = i9;
        invalidate();
    }

    public void setThemeSecondaryColorStateList(ColorStateList colorStateList) {
        this.f4413i0 = colorStateList;
        if (colorStateList == null) {
            setThemeSecondaryColor(-1);
        } else {
            setThemeSecondaryColor(colorStateList.getDefaultColor());
        }
    }

    public void setTouchModeHeight(int i9) {
        this.f4408c0 = i9;
    }

    public void setTouchModeWidth(int i9) {
        this.f4406a0 = i9;
        this.f4407b0 = e(i9, false);
        if (this.A != null) {
            b();
        }
        requestLayout();
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.progressbar.R$attr.couiInstallLoadProgressStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        int i10 = R$style.Widget_COUI_COUILoadProgress_InstallDownload;
        this.A = null;
        this.D = 0;
        this.F = 0;
        this.G = null;
        this.H = null;
        this.I = 0;
        this.J = null;
        this.K = 0;
        this.L = false;
        Path path = new Path();
        this.M = path;
        this.N = 0;
        this.O = 0.0f;
        this.P = 255;
        this.Q = 0;
        this.U = null;
        this.V = null;
        this.W = null;
        this.d0 = 0;
        this.f4415k0 = false;
        this.f4420q0 = 1.0f;
        this.t0 = -1;
        this.v0 = 0;
        this.w0 = 0;
        this.f4422x0 = 1.0f;
        this.A0 = new float[3];
        setForceDarkAllowed(false);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(I0);
        this.f4409e0 = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.f4410f0 = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.s0 = Locale.getDefault();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadProgress, i9, i10);
        Resources resources = getResources();
        int i11 = R$color.coui_install_load_progress_text_color_in_progress;
        this.f4418o0 = resources.getColor(i11);
        this.f4417n0 = getResources().getColor(i11);
        this.F0 = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUILoadProgress_loadingButtonNeedVibrate, false);
        Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(R$styleable.COUILoadProgress_couiDefaultDrawable);
        if (drawable != null) {
            setButtonDrawable(drawable);
        }
        setState(typedArrayObtainStyledAttributes2.getInteger(R$styleable.COUILoadProgress_couiState, 0));
        typedArrayObtainStyledAttributes2.recycle();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_textsize);
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInstallLoadProgress, i9, i10);
        setLoadStyle(typedArrayObtainStyledAttributes3.getInteger(R$styleable.COUIInstallLoadProgress_couiStyle, 0));
        typedArrayObtainStyledAttributes3.getDrawable(R$styleable.COUIInstallLoadProgress_couiInstallGiftBg);
        this.f4408c0 = typedArrayObtainStyledAttributes3.getDimensionPixelSize(R$styleable.COUIInstallLoadProgress_couiInstallViewHeight, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(R$styleable.COUIInstallLoadProgress_couiInstallViewWidth, 0);
        this.f4406a0 = dimensionPixelOffset;
        this.f4407b0 = e(dimensionPixelOffset, false);
        this.r0 = typedArrayObtainStyledAttributes3.getFloat(R$styleable.COUIInstallLoadProgress_brightness, 0.8f);
        this.f4423z0 = typedArrayObtainStyledAttributes3.getColor(R$styleable.COUIInstallLoadProgress_disabledColor, 0);
        this.D0 = new com.coui.appcompat.animation.b(2);
        this.E0 = new com.coui.appcompat.animation.b(2);
        int i12 = this.d0;
        if (i12 != 2) {
            if (i12 == 1) {
                this.I = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_round_border_radius);
            } else {
                this.I = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_round_border_radius_small);
                if (!"zh".equalsIgnoreCase(this.s0.getLanguage())) {
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_width_in_foreign_language);
                    this.f4406a0 += dimensionPixelSize2;
                    this.f4407b0 += dimensionPixelSize2;
                }
            }
            this.E = typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiInstallDefaultColor);
            this.F = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(R$styleable.COUIInstallLoadProgress_couiInstallPadding, 0);
            this.B = typedArrayObtainStyledAttributes3.getString(R$styleable.COUIInstallLoadProgress_couiInstallTextview);
            this.C = typedArrayObtainStyledAttributes3.getDimensionPixelSize(R$styleable.COUIInstallLoadProgress_couiInstallTextsize, dimensionPixelSize);
            this.C = (int) v2.a.c(this.C, getResources().getConfiguration().fontScale, 2);
            this.G = getResources().getString(R$string.coui_install_load_progress_apostrophe);
        } else {
            this.I = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_circle_round_border_radius);
        }
        setThemeColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeColor));
        setThemeSecondaryColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeColorSecondary));
        setBtnTextColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeTextColor));
        typedArrayObtainStyledAttributes3.recycle();
        this.f4419p0 = getResources().getDimension(R$dimen.coui_install_download_progress_round_border_radius_offset);
        if (o9.e.t() == 1) {
            this.H0 = new OplusPathAdapter(path, 1);
            setOutlineProvider(new c2.a(this, 4));
            setClipToOutline(true);
        }
        f();
    }
}
