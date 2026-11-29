package com.coui.appcompat.progressbar;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.support.progressbar.R$attr;
import com.support.progressbar.R$color;
import com.support.progressbar.R$dimen;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class COUICircularProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f3524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3526c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3531i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3532k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3534m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3535n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3536o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3537p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3538q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Context f3539r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a8.m f3540s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AccessibilityManager f3541t;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3543b;

        public final String toString() {
            StringBuilder sb = new StringBuilder("COUICircularProgressBar.SavedState { ");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" mProgress = ");
            sb.append(this.f3542a);
            sb.append(" mMax = ");
            return okio.a.l(sb, this.f3543b, " }");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeValue(Integer.valueOf(this.f3542a));
            parcel.writeValue(Integer.valueOf(this.f3543b));
        }
    }

    public COUICircularProgressBar(Context context) {
        this(context, null);
    }

    public final void a() {
        int i7 = this.f3526c;
        int i10 = this.f3527e;
        i iVar = this.f3524a;
        if (2 == i7) {
            int iF = a0.d.f(i10, 89);
            h hVar = iVar.f3659i;
            hVar.f3649i = iF;
            hVar.j = iF;
            iVar.invalidateSelf();
        } else {
            h hVar2 = iVar.f3659i;
            hVar2.f3649i = i10;
            hVar2.j = i10;
            iVar.invalidateSelf();
        }
        if (1 == this.f3526c) {
            iVar.F.setShadowLayer(iVar.B, iVar.C, iVar.D, iVar.f3658h);
            iVar.H.setShadowLayer(iVar.B, iVar.C, iVar.D, iVar.f3658h);
        } else {
            iVar.F.clearShadowLayer();
            iVar.H.clearShadowLayer();
        }
        h hVar3 = iVar.j;
        int i11 = this.d;
        hVar3.f3649i = i11;
        hVar3.j = i11;
        iVar.invalidateSelf();
        iVar.d = this.f3528f;
        int i12 = this.f3529g;
        iVar.f3655e = i12;
        h hVar4 = iVar.f3659i;
        hVar4.f3650k = i12;
        iVar.j.f3650k = i12;
        float f2 = this.f3537p;
        int i13 = this.j;
        float f10 = i13;
        float f11 = f2 + f10;
        float f12 = this.f3538q + f10;
        float f13 = this.f3530h - (i13 * 2);
        float f14 = this.f3532k;
        iVar.f3662m = f11;
        iVar.f3663n = f12;
        iVar.f3664o = f13;
        iVar.f3665p = f14;
        hVar4.f3642a = f11;
        hVar4.f3643b = f12;
        if (f13 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
        }
        hVar4.d = Math.max(0.0f, f13);
        h hVar5 = iVar.f3659i;
        float f15 = iVar.f3665p;
        hVar5.getClass();
        if (f15 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
        }
        hVar5.f3644c = Math.max(0.0f, f15);
        iVar.f3659i.c(iVar.f3664o);
        iVar.f3659i.d(iVar.f3665p);
        h hVar6 = iVar.j;
        hVar6.f3642a = iVar.f3662m;
        hVar6.f3643b = iVar.f3663n;
        float f16 = iVar.f3664o;
        if (f16 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
        }
        hVar6.d = Math.max(0.0f, f16);
        h hVar7 = iVar.j;
        float f17 = iVar.f3665p;
        hVar7.getClass();
        if (f17 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
        }
        hVar7.f3644c = Math.max(0.0f, f17);
        iVar.j.c(iVar.f3664o);
        iVar.j.d(iVar.f3665p);
        iVar.F.setStrokeWidth(iVar.f3659i.f3644c);
        iVar.G.setStrokeWidth(iVar.j.f3644c);
        Context context = this.f3539r;
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_error_diameter);
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_error_stroke_width);
        h hVar8 = iVar.j;
        hVar8.getClass();
        if (dimensionPixelSize < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
        }
        hVar8.f3647g = Math.max(0.0f, dimensionPixelSize);
        h hVar9 = iVar.j;
        hVar9.getClass();
        if (dimensionPixelSize2 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
        }
        hVar9.f3648h = Math.max(0.0f, dimensionPixelSize2);
        h hVar10 = iVar.f3659i;
        hVar10.getClass();
        if (dimensionPixelSize < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
        }
        hVar10.f3647g = Math.max(0.0f, dimensionPixelSize);
        h hVar11 = iVar.f3659i;
        hVar11.getClass();
        if (dimensionPixelSize2 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
        }
        hVar11.f3648h = Math.max(0.0f, dimensionPixelSize2);
        iVar.invalidateSelf();
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007a  */
    public final void b(int i7, boolean z10) {
        if (i7 < 0) {
            i7 = 0;
        }
        int i10 = this.f3533l;
        if (i7 > i10) {
            i7 = i10;
        }
        if (i7 != this.f3534m) {
            this.f3534m = i7;
            i iVar = this.f3524a;
            iVar.getClass();
            Log.d("COUICircularDrawable", "setProgress: " + i7 + "\nmActualProgress = " + iVar.f3661l + "\nmVisualProgress = " + iVar.f3660k + "\nanimate = " + z10);
            iVar.f3661l = i7;
            float f2 = (float) iVar.f3654c;
            float f10 = (((float) ((int) ((((float) i7) * 100.0f) / f2))) / 100.0f) * f2;
            if (z10) {
                float f11 = iVar.f3660k;
                if (f11 != f10) {
                    q0.i iVar2 = iVar.I;
                    iVar2.f8371b = f11;
                    iVar2.f8372c = true;
                    if (iVar2.f8374f) {
                        iVar2.f8381s = f10;
                    } else {
                        if (iVar2.f8380r == null) {
                            iVar2.f8380r = new q0.j(f10);
                        }
                        iVar2.f8380r.f8390i = f10;
                        iVar2.d();
                    }
                } else {
                    iVar.f3660k = f10;
                    iVar.invalidateSelf();
                }
            } else {
                iVar.f3660k = f10;
                iVar.invalidateSelf();
            }
        }
        AccessibilityManager accessibilityManager = this.f3541t;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && this.f3541t.isTouchExplorationEnabled()) {
            a8.m mVar = this.f3540s;
            if (mVar == null) {
                this.f3540s = new a8.m(6, this);
            } else {
                removeCallbacks(mVar);
            }
            postDelayed(this.f3540s, 10L);
        }
    }

    public int getMax() {
        return this.f3533l;
    }

    public int getProgress() {
        return this.f3534m;
    }

    public float getVisualProgress() {
        return this.f3524a.f3660k;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        this.f3524a.E = this;
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        i iVar = this.f3524a;
        if (iVar != null) {
            iVar.E = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.f3524a.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        int i11 = this.f3530h;
        int i12 = this.j;
        setMeasuredDimension((i12 * 2) + i11, (i12 * 2) + this.f3531i);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        b(savedState.f3542a, false);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3542a = this.f3534m;
        return savedState;
    }

    public void setMax(int i7) {
        int i10 = 0;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i7 != this.f3533l) {
            this.f3533l = i7;
            i iVar = this.f3524a;
            if (i7 < 0) {
                iVar.getClass();
                Log.w("COUICircularDrawable", "Max value should not lesser than 0!");
            } else {
                i10 = i7;
            }
            if (i10 != iVar.f3654c) {
                if (i10 < iVar.f3661l) {
                    iVar.f3661l = i10;
                    iVar.f3660k = i10;
                }
                iVar.f3654c = i10;
            }
            iVar.invalidateSelf();
            int i11 = this.f3534m;
            int i12 = this.f3533l;
            if (i11 > i12) {
                this.f3534m = i12;
            }
        }
    }

    public void setOnProgressChangedListener(f fVar) {
        i iVar = this.f3524a;
        if (iVar != null) {
            iVar.getClass();
        }
    }

    public void setOnProgressStateAnimationListener(g gVar) {
        i iVar = this.f3524a;
        if (iVar != null) {
            iVar.getClass();
        }
    }

    public void setProgress(int i7) {
        b(i7, true);
    }

    public void setProgressBarType(int i7) {
        this.f3526c = i7;
        a();
    }

    public void setProgressSize(int i7) {
        this.f3525b = i7;
        Context context = this.f3539r;
        if (i7 == 0) {
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_circular_progress_medium_length);
            this.f3530h = dimensionPixelOffset;
            this.f3531i = dimensionPixelOffset;
            this.f3532k = this.f3535n;
        } else if (1 == i7) {
            int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R$dimen.coui_circular_progress_large_length);
            this.f3530h = dimensionPixelOffset2;
            this.f3531i = dimensionPixelOffset2;
            this.f3532k = this.f3536o;
        }
        this.f3537p = this.f3530h >> 1;
        this.f3538q = this.f3531i >> 1;
        a();
        requestLayout();
    }

    public COUICircularProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiCircularProgressBarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUICircularProgressBar(Context context, AttributeSet attributeSet, int i7) {
        final int i10 = 3;
        final int i11 = 1;
        final int i12 = 0;
        final int i13 = 2;
        int i14 = R$style.Widget_COUI_COUICircularProgressBar;
        super(context, attributeSet, i7, i14);
        this.f3525b = 0;
        this.f3526c = 0;
        this.f3530h = 0;
        this.f3531i = 0;
        this.j = 0;
        this.f3532k = 0;
        this.f3533l = 100;
        this.f3534m = 0;
        setForceDarkAllowed(false);
        this.f3539r = context;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_large_length);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICircularProgressBar, i7, i14);
        this.f3530h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICircularProgressBar_couiCircularProgressBarWidth, dimensionPixelSize);
        this.f3531i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICircularProgressBar_couiCircularProgressBarHeight, dimensionPixelSize);
        this.f3526c = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircularProgressBar_couiCircularProgressBarType, 0);
        this.f3525b = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircularProgressBar_couiCircularProgressBarSize, 1);
        this.d = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircularProgressBar_couiCircularProgressBarColor, 0);
        this.f3527e = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircularProgressBar_couiCircularProgressBarTrackColor, 0);
        this.f3528f = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircularProgressBar_couiCircularPauseDrawableTint, 0);
        this.f3529g = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircularProgressBar_couiCircularErrorDrawableTint, 0);
        this.f3534m = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircularProgressBar_couiCircularProgress, this.f3534m);
        this.f3533l = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircularProgressBar_couiCircularMax, this.f3533l);
        typedArrayObtainStyledAttributes.recycle();
        this.j = context.getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_default_padding);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_medium_stroke_width);
        this.f3535n = dimensionPixelSize2;
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_large_stroke_width);
        this.f3536o = dimensionPixelSize3;
        int i15 = this.f3525b;
        if (i15 == 0) {
            this.f3532k = dimensionPixelSize2;
        } else if (1 == i15) {
            this.f3532k = dimensionPixelSize3;
        }
        this.f3537p = this.f3530h >> 1;
        this.f3538q = this.f3531i >> 1;
        final i iVar = new i();
        iVar.f3652a = 255;
        iVar.f3653b = 255;
        iVar.f3654c = 100;
        iVar.f3656f = 0;
        iVar.f3657g = 0;
        iVar.f3658h = 0;
        iVar.f3668s = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_width);
        iVar.f3669t = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_height);
        iVar.f3670u = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_radius);
        iVar.f3671v = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_gap);
        iVar.f3672w = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_width);
        iVar.f3673x = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_height);
        iVar.f3674y = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_bias);
        iVar.f3675z = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_circle_radius);
        iVar.A = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_circle_bias);
        iVar.B = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_radius);
        iVar.C = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_x_bias);
        iVar.D = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_y_bias);
        Resources resources = context.getResources();
        int i16 = R$color.coui_circular_progress_shadow_color;
        Resources.Theme theme = context.getTheme();
        ThreadLocal threadLocal = z.n.f10869a;
        iVar.f3658h = z.i.a(resources, i16, theme);
        Paint paint = new Paint(1);
        iVar.F = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        iVar.f3659i = new h();
        Paint paint2 = new Paint(1);
        iVar.G = paint2;
        paint2.setStrokeCap(Paint.Cap.ROUND);
        iVar.G.setStyle(style);
        iVar.G.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        iVar.j = new h();
        Paint paint3 = new Paint(1);
        iVar.H = paint3;
        paint3.setStyle(Paint.Style.FILL);
        q0.j jVar = new q0.j();
        jVar.a(1.0f);
        jVar.b(50.0f);
        q0.i iVar2 = new q0.i(iVar, i.f3651a0);
        iVar.I = iVar2;
        iVar2.f8380r = jVar;
        q0.e eVar = new q0.e() { // from class: com.coui.appcompat.progressbar.d
            @Override // q0.e
            public final void onAnimationUpdate(q0.g gVar, float f2, float f10) {
                iVar.invalidateSelf();
            }
        };
        if (!iVar2.f8374f) {
            ArrayList arrayList = iVar2.f8378k;
            if (!arrayList.contains(eVar)) {
                arrayList.add(eVar);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            iVar.N = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(200L);
            ValueAnimator valueAnimator = iVar.N;
            x3.c cVar = i.V;
            valueAnimator.setInterpolator(cVar);
            iVar.N.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i17 = i12;
                    i iVar3 = iVar;
                    iVar3.getClass();
                    switch (i17) {
                        case 0:
                            iVar3.f3653b = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator2.getAnimatedFraction();
                            iVar3.f3656f = (int) (255.0f * animatedFraction);
                            iVar3.f3666q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator2.getAnimatedFraction();
                            float fA = iVar3.j.a();
                            h hVar = iVar3.j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f3659i.a();
                            h hVar2 = iVar3.f3659i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.j.b();
                            h hVar3 = iVar3.j;
                            float fB2 = ((hVar3.f3644c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f3659i.b();
                            h hVar4 = iVar3.f3659i;
                            float fB4 = ((hVar4.f3644c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f3659i.f3650k), Integer.valueOf(iVar3.f3659i.f3649i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.j.f3650k), Integer.valueOf(iVar3.j.f3649i))).intValue();
                            iVar3.j.c(fA2);
                            iVar3.j.d(fB2);
                            iVar3.j.j = iIntValue2;
                            iVar3.f3659i.c(fA4);
                            iVar3.f3659i.d(fB4);
                            iVar3.f3659i.j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator2.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator2.getAnimatedFraction();
                            float fA5 = iVar3.j.a();
                            float f2 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f2) + fA5;
                            float fA7 = iVar3.f3659i.a();
                            h hVar6 = iVar3.f3659i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f2) + fA7;
                            float fB5 = iVar3.j.b();
                            h hVar7 = iVar3.j;
                            float fB6 = ((hVar7.f3644c - hVar7.b()) * f2) + fB5;
                            float fB7 = iVar3.f3659i.b();
                            h hVar8 = iVar3.f3659i;
                            float fB8 = ((hVar8.f3644c - hVar8.b()) * f2) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f3659i.f3649i), Integer.valueOf(iVar3.f3659i.f3650k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.j.f3649i), Integer.valueOf(iVar3.j.f3650k))).intValue();
                            iVar3.j.c(fA6);
                            iVar3.j.d(fB6);
                            iVar3.j.j = iIntValue4;
                            iVar3.f3659i.c(fA8);
                            iVar3.f3659i.d(fB8);
                            iVar3.f3659i.j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator2.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f3653b = (int) (valueAnimator2.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f3656f = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.f3666q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            iVar.O = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setStartDelay(200L);
            iVar.O.setDuration(300L);
            iVar.O.setInterpolator(i.W);
            iVar.O.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i17 = i11;
                    i iVar3 = iVar;
                    iVar3.getClass();
                    switch (i17) {
                        case 0:
                            iVar3.f3653b = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator2.getAnimatedFraction();
                            iVar3.f3656f = (int) (255.0f * animatedFraction);
                            iVar3.f3666q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator2.getAnimatedFraction();
                            float fA = iVar3.j.a();
                            h hVar = iVar3.j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f3659i.a();
                            h hVar2 = iVar3.f3659i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.j.b();
                            h hVar3 = iVar3.j;
                            float fB2 = ((hVar3.f3644c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f3659i.b();
                            h hVar4 = iVar3.f3659i;
                            float fB4 = ((hVar4.f3644c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f3659i.f3650k), Integer.valueOf(iVar3.f3659i.f3649i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.j.f3650k), Integer.valueOf(iVar3.j.f3649i))).intValue();
                            iVar3.j.c(fA2);
                            iVar3.j.d(fB2);
                            iVar3.j.j = iIntValue2;
                            iVar3.f3659i.c(fA4);
                            iVar3.f3659i.d(fB4);
                            iVar3.f3659i.j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator2.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator2.getAnimatedFraction();
                            float fA5 = iVar3.j.a();
                            float f2 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f2) + fA5;
                            float fA7 = iVar3.f3659i.a();
                            h hVar6 = iVar3.f3659i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f2) + fA7;
                            float fB5 = iVar3.j.b();
                            h hVar7 = iVar3.j;
                            float fB6 = ((hVar7.f3644c - hVar7.b()) * f2) + fB5;
                            float fB7 = iVar3.f3659i.b();
                            h hVar8 = iVar3.f3659i;
                            float fB8 = ((hVar8.f3644c - hVar8.b()) * f2) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f3659i.f3649i), Integer.valueOf(iVar3.f3659i.f3650k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.j.f3649i), Integer.valueOf(iVar3.j.f3650k))).intValue();
                            iVar3.j.c(fA6);
                            iVar3.j.d(fB6);
                            iVar3.j.j = iIntValue4;
                            iVar3.f3659i.c(fA8);
                            iVar3.f3659i.d(fB8);
                            iVar3.f3659i.j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator2.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f3653b = (int) (valueAnimator2.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f3656f = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.f3666q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            iVar.J = animatorSet;
            animatorSet.playTogether(iVar.O, iVar.N);
            iVar.J.addListener(new e(iVar, i12));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            iVar.P = valueAnimatorOfFloat3;
            valueAnimatorOfFloat3.setStartDelay(200L);
            iVar.P.setDuration(200L);
            iVar.P.setInterpolator(i.X);
            final int i17 = 6;
            iVar.P.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i18 = i17;
                    i iVar3 = iVar;
                    iVar3.getClass();
                    switch (i18) {
                        case 0:
                            iVar3.f3653b = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator2.getAnimatedFraction();
                            iVar3.f3656f = (int) (255.0f * animatedFraction);
                            iVar3.f3666q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator2.getAnimatedFraction();
                            float fA = iVar3.j.a();
                            h hVar = iVar3.j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f3659i.a();
                            h hVar2 = iVar3.f3659i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.j.b();
                            h hVar3 = iVar3.j;
                            float fB2 = ((hVar3.f3644c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f3659i.b();
                            h hVar4 = iVar3.f3659i;
                            float fB4 = ((hVar4.f3644c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f3659i.f3650k), Integer.valueOf(iVar3.f3659i.f3649i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.j.f3650k), Integer.valueOf(iVar3.j.f3649i))).intValue();
                            iVar3.j.c(fA2);
                            iVar3.j.d(fB2);
                            iVar3.j.j = iIntValue2;
                            iVar3.f3659i.c(fA4);
                            iVar3.f3659i.d(fB4);
                            iVar3.f3659i.j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator2.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator2.getAnimatedFraction();
                            float fA5 = iVar3.j.a();
                            float f2 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f2) + fA5;
                            float fA7 = iVar3.f3659i.a();
                            h hVar6 = iVar3.f3659i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f2) + fA7;
                            float fB5 = iVar3.j.b();
                            h hVar7 = iVar3.j;
                            float fB6 = ((hVar7.f3644c - hVar7.b()) * f2) + fB5;
                            float fB7 = iVar3.f3659i.b();
                            h hVar8 = iVar3.f3659i;
                            float fB8 = ((hVar8.f3644c - hVar8.b()) * f2) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f3659i.f3649i), Integer.valueOf(iVar3.f3659i.f3650k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.j.f3649i), Integer.valueOf(iVar3.j.f3650k))).intValue();
                            iVar3.j.c(fA6);
                            iVar3.j.d(fB6);
                            iVar3.j.j = iIntValue4;
                            iVar3.f3659i.c(fA8);
                            iVar3.f3659i.d(fB8);
                            iVar3.f3659i.j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator2.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f3653b = (int) (valueAnimator2.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f3656f = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.f3666q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
            iVar.Q = valueAnimatorOfFloat4;
            valueAnimatorOfFloat4.setDuration(200L);
            iVar.Q.setInterpolator(cVar);
            final int i18 = 7;
            iVar.Q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i19 = i18;
                    i iVar3 = iVar;
                    iVar3.getClass();
                    switch (i19) {
                        case 0:
                            iVar3.f3653b = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator2.getAnimatedFraction();
                            iVar3.f3656f = (int) (255.0f * animatedFraction);
                            iVar3.f3666q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator2.getAnimatedFraction();
                            float fA = iVar3.j.a();
                            h hVar = iVar3.j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f3659i.a();
                            h hVar2 = iVar3.f3659i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.j.b();
                            h hVar3 = iVar3.j;
                            float fB2 = ((hVar3.f3644c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f3659i.b();
                            h hVar4 = iVar3.f3659i;
                            float fB4 = ((hVar4.f3644c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f3659i.f3650k), Integer.valueOf(iVar3.f3659i.f3649i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.j.f3650k), Integer.valueOf(iVar3.j.f3649i))).intValue();
                            iVar3.j.c(fA2);
                            iVar3.j.d(fB2);
                            iVar3.j.j = iIntValue2;
                            iVar3.f3659i.c(fA4);
                            iVar3.f3659i.d(fB4);
                            iVar3.f3659i.j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator2.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator2.getAnimatedFraction();
                            float fA5 = iVar3.j.a();
                            float f2 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f2) + fA5;
                            float fA7 = iVar3.f3659i.a();
                            h hVar6 = iVar3.f3659i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f2) + fA7;
                            float fB5 = iVar3.j.b();
                            h hVar7 = iVar3.j;
                            float fB6 = ((hVar7.f3644c - hVar7.b()) * f2) + fB5;
                            float fB7 = iVar3.f3659i.b();
                            h hVar8 = iVar3.f3659i;
                            float fB8 = ((hVar8.f3644c - hVar8.b()) * f2) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f3659i.f3649i), Integer.valueOf(iVar3.f3659i.f3650k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.j.f3649i), Integer.valueOf(iVar3.j.f3650k))).intValue();
                            iVar3.j.c(fA6);
                            iVar3.j.d(fB6);
                            iVar3.j.j = iIntValue4;
                            iVar3.f3659i.c(fA8);
                            iVar3.f3659i.d(fB8);
                            iVar3.f3659i.j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator2.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f3653b = (int) (valueAnimator2.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f3656f = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.f3666q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            AnimatorSet animatorSet2 = new AnimatorSet();
            iVar.K = animatorSet2;
            animatorSet2.playTogether(iVar.P, iVar.Q);
            iVar.K.addListener(new e(iVar, i11));
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
            iVar.R = valueAnimatorOfFloat5;
            valueAnimatorOfFloat5.setDuration(350L);
            ValueAnimator valueAnimator2 = iVar.R;
            x3.b bVar = i.Y;
            valueAnimator2.setInterpolator(bVar);
            final int i19 = 4;
            iVar.R.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    int i110 = i19;
                    i iVar3 = iVar;
                    iVar3.getClass();
                    switch (i110) {
                        case 0:
                            iVar3.f3653b = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator3.getAnimatedFraction();
                            iVar3.f3656f = (int) (255.0f * animatedFraction);
                            iVar3.f3666q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator3.getAnimatedFraction();
                            float fA = iVar3.j.a();
                            h hVar = iVar3.j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f3659i.a();
                            h hVar2 = iVar3.f3659i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.j.b();
                            h hVar3 = iVar3.j;
                            float fB2 = ((hVar3.f3644c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f3659i.b();
                            h hVar4 = iVar3.f3659i;
                            float fB4 = ((hVar4.f3644c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f3659i.f3650k), Integer.valueOf(iVar3.f3659i.f3649i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.j.f3650k), Integer.valueOf(iVar3.j.f3649i))).intValue();
                            iVar3.j.c(fA2);
                            iVar3.j.d(fB2);
                            iVar3.j.j = iIntValue2;
                            iVar3.f3659i.c(fA4);
                            iVar3.f3659i.d(fB4);
                            iVar3.f3659i.j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator3.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator3.getAnimatedFraction();
                            float fA5 = iVar3.j.a();
                            float f2 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f2) + fA5;
                            float fA7 = iVar3.f3659i.a();
                            h hVar6 = iVar3.f3659i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f2) + fA7;
                            float fB5 = iVar3.j.b();
                            h hVar7 = iVar3.j;
                            float fB6 = ((hVar7.f3644c - hVar7.b()) * f2) + fB5;
                            float fB7 = iVar3.f3659i.b();
                            h hVar8 = iVar3.f3659i;
                            float fB8 = ((hVar8.f3644c - hVar8.b()) * f2) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f3659i.f3649i), Integer.valueOf(iVar3.f3659i.f3650k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.j.f3649i), Integer.valueOf(iVar3.j.f3650k))).intValue();
                            iVar3.j.c(fA6);
                            iVar3.j.d(fB6);
                            iVar3.j.j = iIntValue4;
                            iVar3.f3659i.c(fA8);
                            iVar3.f3659i.d(fB8);
                            iVar3.f3659i.j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator3.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f3653b = (int) (valueAnimator3.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f3656f = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.f3666q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
            iVar.T = valueAnimatorOfFloat6;
            valueAnimatorOfFloat6.setDuration(350L);
            iVar.T.setInterpolator(bVar);
            final int i20 = 5;
            iVar.T.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    int i110 = i20;
                    i iVar3 = iVar;
                    iVar3.getClass();
                    switch (i110) {
                        case 0:
                            iVar3.f3653b = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator3.getAnimatedFraction();
                            iVar3.f3656f = (int) (255.0f * animatedFraction);
                            iVar3.f3666q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator3.getAnimatedFraction();
                            float fA = iVar3.j.a();
                            h hVar = iVar3.j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f3659i.a();
                            h hVar2 = iVar3.f3659i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.j.b();
                            h hVar3 = iVar3.j;
                            float fB2 = ((hVar3.f3644c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f3659i.b();
                            h hVar4 = iVar3.f3659i;
                            float fB4 = ((hVar4.f3644c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f3659i.f3650k), Integer.valueOf(iVar3.f3659i.f3649i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.j.f3650k), Integer.valueOf(iVar3.j.f3649i))).intValue();
                            iVar3.j.c(fA2);
                            iVar3.j.d(fB2);
                            iVar3.j.j = iIntValue2;
                            iVar3.f3659i.c(fA4);
                            iVar3.f3659i.d(fB4);
                            iVar3.f3659i.j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator3.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator3.getAnimatedFraction();
                            float fA5 = iVar3.j.a();
                            float f2 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f2) + fA5;
                            float fA7 = iVar3.f3659i.a();
                            h hVar6 = iVar3.f3659i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f2) + fA7;
                            float fB5 = iVar3.j.b();
                            h hVar7 = iVar3.j;
                            float fB6 = ((hVar7.f3644c - hVar7.b()) * f2) + fB5;
                            float fB7 = iVar3.f3659i.b();
                            h hVar8 = iVar3.f3659i;
                            float fB8 = ((hVar8.f3644c - hVar8.b()) * f2) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f3659i.f3649i), Integer.valueOf(iVar3.f3659i.f3650k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.j.f3649i), Integer.valueOf(iVar3.j.f3650k))).intValue();
                            iVar3.j.c(fA6);
                            iVar3.j.d(fB6);
                            iVar3.j.j = iIntValue4;
                            iVar3.f3659i.c(fA8);
                            iVar3.f3659i.d(fB8);
                            iVar3.f3659i.j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator3.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f3653b = (int) (valueAnimator3.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f3656f = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.f3666q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            AnimatorSet animatorSet3 = new AnimatorSet();
            iVar.L = animatorSet3;
            animatorSet3.playTogether(iVar.T, iVar.R);
            iVar.L.addListener(new e(iVar, i13));
            ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            iVar.S = valueAnimatorOfFloat7;
            valueAnimatorOfFloat7.setDuration(350L);
            iVar.S.setInterpolator(bVar);
            iVar.S.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    int i110 = i13;
                    i iVar3 = iVar;
                    iVar3.getClass();
                    switch (i110) {
                        case 0:
                            iVar3.f3653b = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator3.getAnimatedFraction();
                            iVar3.f3656f = (int) (255.0f * animatedFraction);
                            iVar3.f3666q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator3.getAnimatedFraction();
                            float fA = iVar3.j.a();
                            h hVar = iVar3.j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f3659i.a();
                            h hVar2 = iVar3.f3659i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.j.b();
                            h hVar3 = iVar3.j;
                            float fB2 = ((hVar3.f3644c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f3659i.b();
                            h hVar4 = iVar3.f3659i;
                            float fB4 = ((hVar4.f3644c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f3659i.f3650k), Integer.valueOf(iVar3.f3659i.f3649i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.j.f3650k), Integer.valueOf(iVar3.j.f3649i))).intValue();
                            iVar3.j.c(fA2);
                            iVar3.j.d(fB2);
                            iVar3.j.j = iIntValue2;
                            iVar3.f3659i.c(fA4);
                            iVar3.f3659i.d(fB4);
                            iVar3.f3659i.j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator3.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator3.getAnimatedFraction();
                            float fA5 = iVar3.j.a();
                            float f2 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f2) + fA5;
                            float fA7 = iVar3.f3659i.a();
                            h hVar6 = iVar3.f3659i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f2) + fA7;
                            float fB5 = iVar3.j.b();
                            h hVar7 = iVar3.j;
                            float fB6 = ((hVar7.f3644c - hVar7.b()) * f2) + fB5;
                            float fB7 = iVar3.f3659i.b();
                            h hVar8 = iVar3.f3659i;
                            float fB8 = ((hVar8.f3644c - hVar8.b()) * f2) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f3659i.f3649i), Integer.valueOf(iVar3.f3659i.f3650k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.j.f3649i), Integer.valueOf(iVar3.j.f3650k))).intValue();
                            iVar3.j.c(fA6);
                            iVar3.j.d(fB6);
                            iVar3.j.j = iIntValue4;
                            iVar3.f3659i.c(fA8);
                            iVar3.f3659i.d(fB8);
                            iVar3.f3659i.j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator3.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f3653b = (int) (valueAnimator3.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f3656f = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.f3666q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
            iVar.U = valueAnimatorOfFloat8;
            valueAnimatorOfFloat8.setDuration(350L);
            iVar.U.setInterpolator(bVar);
            iVar.U.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    int i110 = i10;
                    i iVar3 = iVar;
                    iVar3.getClass();
                    switch (i110) {
                        case 0:
                            iVar3.f3653b = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator3.getAnimatedFraction();
                            iVar3.f3656f = (int) (255.0f * animatedFraction);
                            iVar3.f3666q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator3.getAnimatedFraction();
                            float fA = iVar3.j.a();
                            h hVar = iVar3.j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f3659i.a();
                            h hVar2 = iVar3.f3659i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.j.b();
                            h hVar3 = iVar3.j;
                            float fB2 = ((hVar3.f3644c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f3659i.b();
                            h hVar4 = iVar3.f3659i;
                            float fB4 = ((hVar4.f3644c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f3659i.f3650k), Integer.valueOf(iVar3.f3659i.f3649i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.j.f3650k), Integer.valueOf(iVar3.j.f3649i))).intValue();
                            iVar3.j.c(fA2);
                            iVar3.j.d(fB2);
                            iVar3.j.j = iIntValue2;
                            iVar3.f3659i.c(fA4);
                            iVar3.f3659i.d(fB4);
                            iVar3.f3659i.j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator3.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator3.getAnimatedFraction();
                            float fA5 = iVar3.j.a();
                            float f2 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f2) + fA5;
                            float fA7 = iVar3.f3659i.a();
                            h hVar6 = iVar3.f3659i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f2) + fA7;
                            float fB5 = iVar3.j.b();
                            h hVar7 = iVar3.j;
                            float fB6 = ((hVar7.f3644c - hVar7.b()) * f2) + fB5;
                            float fB7 = iVar3.f3659i.b();
                            h hVar8 = iVar3.f3659i;
                            float fB8 = ((hVar8.f3644c - hVar8.b()) * f2) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f3659i.f3649i), Integer.valueOf(iVar3.f3659i.f3650k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.j.f3649i), Integer.valueOf(iVar3.j.f3650k))).intValue();
                            iVar3.j.c(fA6);
                            iVar3.j.d(fB6);
                            iVar3.j.j = iIntValue4;
                            iVar3.f3659i.c(fA8);
                            iVar3.f3659i.d(fB8);
                            iVar3.f3659i.j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator3.getAnimatedFraction();
                            iVar3.f3667r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f3657g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f3653b = (int) (valueAnimator3.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f3656f = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.f3666q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            AnimatorSet animatorSet4 = new AnimatorSet();
            iVar.M = animatorSet4;
            animatorSet4.playTogether(iVar.U, iVar.S);
            iVar.M.addListener(new e(iVar, i10));
            this.f3524a = iVar;
            if (getImportantForAccessibility() == 0) {
                setImportantForAccessibility(1);
            }
            this.f3541t = (AccessibilityManager) context.getSystemService("accessibility");
            setProgress(this.f3534m);
            setMax(this.f3533l);
            a();
            return;
        }
        throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
    }
}
