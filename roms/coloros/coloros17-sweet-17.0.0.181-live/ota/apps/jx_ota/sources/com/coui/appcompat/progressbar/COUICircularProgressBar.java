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
    public final i f4361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4362b;
    public int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4368j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4369p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4370r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4371s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4372t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4373u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f4374v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f4375w;
    public final Context x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public a2.k f4376y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final AccessibilityManager f4377z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4379b;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("COUICircularProgressBar.SavedState { ");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" mProgress = ");
            sb2.append(this.f4378a);
            sb2.append(" mMax = ");
            return dc.a.h(sb2, this.f4379b, " }");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeValue(Integer.valueOf(this.f4378a));
            parcel.writeValue(Integer.valueOf(this.f4379b));
        }
    }

    public COUICircularProgressBar(Context context) {
        this(context, null);
    }

    public final void a() {
        int i9 = this.c;
        int i10 = this.f4363e;
        i iVar = this.f4361a;
        if (2 == i9) {
            int iF = u.a.f(i10, 89);
            h hVar = iVar.f4479i;
            hVar.f4469i = iF;
            hVar.f4470j = iF;
            iVar.invalidateSelf();
        } else {
            h hVar2 = iVar.f4479i;
            hVar2.f4469i = i10;
            hVar2.f4470j = i10;
            iVar.invalidateSelf();
        }
        if (1 == this.c) {
            iVar.F.setShadowLayer(iVar.B, iVar.C, iVar.D, iVar.f4478h);
            iVar.H.setShadowLayer(iVar.B, iVar.C, iVar.D, iVar.f4478h);
        } else {
            iVar.F.clearShadowLayer();
            iVar.H.clearShadowLayer();
        }
        h hVar3 = iVar.f4480j;
        int i11 = this.d;
        hVar3.f4469i = i11;
        hVar3.f4470j = i11;
        iVar.invalidateSelf();
        iVar.d = this.f4364f;
        int i12 = this.f4365g;
        iVar.f4475e = i12;
        h hVar4 = iVar.f4479i;
        hVar4.f4471k = i12;
        iVar.f4480j.f4471k = i12;
        float f3 = this.f4374v;
        int i13 = this.f4368j;
        float f10 = i13;
        float f11 = f3 + f10;
        float f12 = this.f4375w + f10;
        float f13 = this.f4366h - (i13 * 2);
        float f14 = this.f4369p;
        iVar.f4483m = f11;
        iVar.f4484n = f12;
        iVar.f4485o = f13;
        iVar.f4486p = f14;
        hVar4.f4463a = f11;
        hVar4.f4464b = f12;
        if (f13 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
        }
        hVar4.d = Math.max(0.0f, f13);
        h hVar5 = iVar.f4479i;
        float f15 = iVar.f4486p;
        hVar5.getClass();
        if (f15 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
        }
        hVar5.c = Math.max(0.0f, f15);
        iVar.f4479i.c(iVar.f4485o);
        iVar.f4479i.d(iVar.f4486p);
        h hVar6 = iVar.f4480j;
        hVar6.f4463a = iVar.f4483m;
        hVar6.f4464b = iVar.f4484n;
        float f16 = iVar.f4485o;
        if (f16 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
        }
        hVar6.d = Math.max(0.0f, f16);
        h hVar7 = iVar.f4480j;
        float f17 = iVar.f4486p;
        hVar7.getClass();
        if (f17 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
        }
        hVar7.c = Math.max(0.0f, f17);
        iVar.f4480j.c(iVar.f4485o);
        iVar.f4480j.d(iVar.f4486p);
        iVar.F.setStrokeWidth(iVar.f4479i.c);
        iVar.G.setStrokeWidth(iVar.f4480j.c);
        Context context = this.x;
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_error_diameter);
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_error_stroke_width);
        h hVar8 = iVar.f4480j;
        hVar8.getClass();
        if (dimensionPixelSize < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
        }
        hVar8.f4467g = Math.max(0.0f, dimensionPixelSize);
        h hVar9 = iVar.f4480j;
        hVar9.getClass();
        if (dimensionPixelSize2 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
        }
        hVar9.f4468h = Math.max(0.0f, dimensionPixelSize2);
        h hVar10 = iVar.f4479i;
        hVar10.getClass();
        if (dimensionPixelSize < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
        }
        hVar10.f4467g = Math.max(0.0f, dimensionPixelSize);
        h hVar11 = iVar.f4479i;
        hVar11.getClass();
        if (dimensionPixelSize2 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
        }
        hVar11.f4468h = Math.max(0.0f, dimensionPixelSize2);
        iVar.invalidateSelf();
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0063  */
    public final void b(int i9, boolean z10) {
        if (i9 < 0) {
            i9 = 0;
        }
        int i10 = this.f4370r;
        if (i9 > i10) {
            i9 = i10;
        }
        if (i9 != this.f4371s) {
            this.f4371s = i9;
            i iVar = this.f4361a;
            iVar.getClass();
            Log.d("COUICircularDrawable", "setProgress: " + i9 + "\nmActualProgress = " + iVar.f4482l + "\nmVisualProgress = " + iVar.f4481k + "\nanimate = " + z10);
            iVar.f4482l = i9;
            float f3 = (float) iVar.c;
            float f10 = (((float) ((int) ((((float) i9) * 100.0f) / f3))) / 100.0f) * f3;
            if (z10) {
                float f11 = iVar.f4481k;
                if (f11 != f10) {
                    androidx.dynamicanimation.animation.i iVar2 = iVar.I;
                    iVar2.f1527b = f11;
                    iVar2.c = true;
                    iVar2.a(f10);
                } else {
                    iVar.f4481k = f10;
                    iVar.invalidateSelf();
                }
            } else {
                iVar.f4481k = f10;
                iVar.invalidateSelf();
            }
        }
        AccessibilityManager accessibilityManager = this.f4377z;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && this.f4377z.isTouchExplorationEnabled()) {
            a2.k kVar = this.f4376y;
            if (kVar == null) {
                this.f4376y = new a2.k(this, 16);
            } else {
                removeCallbacks(kVar);
            }
            postDelayed(this.f4376y, 10L);
        }
    }

    public int getMax() {
        return this.f4370r;
    }

    public int getProgress() {
        return this.f4371s;
    }

    public float getVisualProgress() {
        return this.f4361a.f4481k;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        this.f4361a.E = this;
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        i iVar = this.f4361a;
        if (iVar != null) {
            iVar.E = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.f4361a.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int i11 = this.f4366h;
        int i12 = this.f4368j;
        setMeasuredDimension((i12 * 2) + i11, (i12 * 2) + this.f4367i);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        b(savedState.f4378a, false);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4378a = this.f4371s;
        return savedState;
    }

    public void setMax(int i9) {
        int i10 = 0;
        if (i9 < 0) {
            i9 = 0;
        }
        if (i9 != this.f4370r) {
            this.f4370r = i9;
            i iVar = this.f4361a;
            if (i9 < 0) {
                iVar.getClass();
                Log.w("COUICircularDrawable", "Max value should not lesser than 0!");
            } else {
                i10 = i9;
            }
            if (i10 != iVar.c) {
                if (i10 < iVar.f4482l) {
                    iVar.f4482l = i10;
                    iVar.f4481k = i10;
                }
                iVar.c = i10;
            }
            iVar.invalidateSelf();
            int i11 = this.f4371s;
            int i12 = this.f4370r;
            if (i11 > i12) {
                this.f4371s = i12;
            }
        }
    }

    public void setOnProgressChangedListener(f fVar) {
        i iVar = this.f4361a;
        if (iVar != null) {
            iVar.getClass();
        }
    }

    public void setOnProgressStateAnimationListener(g gVar) {
        i iVar = this.f4361a;
        if (iVar != null) {
            iVar.getClass();
        }
    }

    public void setProgress(int i9) {
        b(i9, true);
    }

    public void setProgressBarType(int i9) {
        this.c = i9;
        a();
    }

    public void setProgressSize(int i9) {
        this.f4362b = i9;
        Context context = this.x;
        if (i9 == 0) {
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_circular_progress_medium_length);
            this.f4366h = dimensionPixelOffset;
            this.f4367i = dimensionPixelOffset;
            this.f4369p = this.f4372t;
        } else if (1 == i9) {
            int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R$dimen.coui_circular_progress_large_length);
            this.f4366h = dimensionPixelOffset2;
            this.f4367i = dimensionPixelOffset2;
            this.f4369p = this.f4373u;
        }
        this.f4374v = this.f4366h >> 1;
        this.f4375w = this.f4367i >> 1;
        a();
        requestLayout();
    }

    public COUICircularProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiCircularProgressBarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUICircularProgressBar(Context context, AttributeSet attributeSet, int i9) {
        final int i10 = 3;
        final int i11 = 1;
        final int i12 = 0;
        final int i13 = 2;
        int i14 = R$style.Widget_COUI_COUICircularProgressBar;
        super(context, attributeSet, i9, i14);
        this.f4362b = 0;
        this.c = 0;
        this.f4366h = 0;
        this.f4367i = 0;
        this.f4368j = 0;
        this.f4369p = 0;
        this.f4370r = 100;
        this.f4371s = 0;
        setForceDarkAllowed(false);
        this.x = context;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_large_length);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICircularProgressBar, i9, i14);
        this.f4366h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICircularProgressBar_couiCircularProgressBarWidth, dimensionPixelSize);
        this.f4367i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICircularProgressBar_couiCircularProgressBarHeight, dimensionPixelSize);
        this.c = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircularProgressBar_couiCircularProgressBarType, 0);
        this.f4362b = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircularProgressBar_couiCircularProgressBarSize, 1);
        this.d = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircularProgressBar_couiCircularProgressBarColor, 0);
        this.f4363e = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircularProgressBar_couiCircularProgressBarTrackColor, 0);
        this.f4364f = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircularProgressBar_couiCircularPauseDrawableTint, 0);
        this.f4365g = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircularProgressBar_couiCircularErrorDrawableTint, 0);
        this.f4371s = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircularProgressBar_couiCircularProgress, this.f4371s);
        this.f4370r = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircularProgressBar_couiCircularMax, this.f4370r);
        typedArrayObtainStyledAttributes.recycle();
        this.f4368j = context.getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_default_padding);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_medium_stroke_width);
        this.f4372t = dimensionPixelSize2;
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R$dimen.coui_circular_progress_large_stroke_width);
        this.f4373u = dimensionPixelSize3;
        int i15 = this.f4362b;
        if (i15 == 0) {
            this.f4369p = dimensionPixelSize2;
        } else if (1 == i15) {
            this.f4369p = dimensionPixelSize3;
        }
        this.f4374v = this.f4366h >> 1;
        this.f4375w = this.f4367i >> 1;
        final i iVar = new i();
        iVar.f4473a = 255;
        iVar.f4474b = 255;
        iVar.c = 100;
        iVar.f4476f = 0;
        iVar.f4477g = 0;
        iVar.f4478h = 0;
        iVar.f4489s = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_width);
        iVar.f4490t = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_height);
        iVar.f4491u = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_radius);
        iVar.f4492v = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_gap);
        iVar.f4493w = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_width);
        iVar.x = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_height);
        iVar.f4494y = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_bias);
        iVar.f4495z = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_circle_radius);
        iVar.A = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_circle_bias);
        iVar.B = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_radius);
        iVar.C = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_x_bias);
        iVar.D = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_y_bias);
        Resources resources = context.getResources();
        int i16 = R$color.coui_circular_progress_shadow_color;
        Resources.Theme theme = context.getTheme();
        ThreadLocal threadLocal = t.m.f13107a;
        iVar.f4478h = t.i.a(resources, i16, theme);
        Paint paint = new Paint(1);
        iVar.F = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        iVar.f4479i = new h();
        Paint paint2 = new Paint(1);
        iVar.G = paint2;
        paint2.setStrokeCap(Paint.Cap.ROUND);
        iVar.G.setStyle(style);
        iVar.G.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        iVar.f4480j = new h();
        Paint paint3 = new Paint(1);
        iVar.H = paint3;
        paint3.setStyle(Paint.Style.FILL);
        androidx.dynamicanimation.animation.j jVar = new androidx.dynamicanimation.animation.j();
        jVar.a();
        jVar.b(50.0f);
        androidx.dynamicanimation.animation.i iVar2 = new androidx.dynamicanimation.animation.i(iVar, i.f4472a0);
        iVar.I = iVar2;
        iVar2.f1534k = jVar;
        d dVar = new d(iVar);
        if (!iVar2.f1529f) {
            ArrayList arrayList = iVar2.f1533j;
            if (!arrayList.contains(dVar)) {
                arrayList.add(dVar);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            iVar.N = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(200L);
            ValueAnimator valueAnimator = iVar.N;
            com.coui.appcompat.animation.c cVar = i.V;
            valueAnimator.setInterpolator(cVar);
            iVar.N.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.progressbar.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i17 = i12;
                    i iVar3 = iVar;
                    iVar3.getClass();
                    switch (i17) {
                        case 0:
                            iVar3.f4474b = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator2.getAnimatedFraction();
                            iVar3.f4476f = (int) (255.0f * animatedFraction);
                            iVar3.f4487q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator2.getAnimatedFraction();
                            float fA = iVar3.f4480j.a();
                            h hVar = iVar3.f4480j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f4479i.a();
                            h hVar2 = iVar3.f4479i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.f4480j.b();
                            h hVar3 = iVar3.f4480j;
                            float fB2 = ((hVar3.c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f4479i.b();
                            h hVar4 = iVar3.f4479i;
                            float fB4 = ((hVar4.c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4479i.f4471k), Integer.valueOf(iVar3.f4479i.f4469i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4480j.f4471k), Integer.valueOf(iVar3.f4480j.f4469i))).intValue();
                            iVar3.f4480j.c(fA2);
                            iVar3.f4480j.d(fB2);
                            iVar3.f4480j.f4470j = iIntValue2;
                            iVar3.f4479i.c(fA4);
                            iVar3.f4479i.d(fB4);
                            iVar3.f4479i.f4470j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator2.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator2.getAnimatedFraction();
                            float fA5 = iVar3.f4480j.a();
                            float f3 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.f4480j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f3) + fA5;
                            float fA7 = iVar3.f4479i.a();
                            h hVar6 = iVar3.f4479i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f3) + fA7;
                            float fB5 = iVar3.f4480j.b();
                            h hVar7 = iVar3.f4480j;
                            float fB6 = ((hVar7.c - hVar7.b()) * f3) + fB5;
                            float fB7 = iVar3.f4479i.b();
                            h hVar8 = iVar3.f4479i;
                            float fB8 = ((hVar8.c - hVar8.b()) * f3) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4479i.f4469i), Integer.valueOf(iVar3.f4479i.f4471k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4480j.f4469i), Integer.valueOf(iVar3.f4480j.f4471k))).intValue();
                            iVar3.f4480j.c(fA6);
                            iVar3.f4480j.d(fB6);
                            iVar3.f4480j.f4470j = iIntValue4;
                            iVar3.f4479i.c(fA8);
                            iVar3.f4479i.d(fB8);
                            iVar3.f4479i.f4470j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator2.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f4474b = (int) (valueAnimator2.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f4476f = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.f4487q = 1.0f;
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
                            iVar3.f4474b = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator2.getAnimatedFraction();
                            iVar3.f4476f = (int) (255.0f * animatedFraction);
                            iVar3.f4487q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator2.getAnimatedFraction();
                            float fA = iVar3.f4480j.a();
                            h hVar = iVar3.f4480j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f4479i.a();
                            h hVar2 = iVar3.f4479i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.f4480j.b();
                            h hVar3 = iVar3.f4480j;
                            float fB2 = ((hVar3.c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f4479i.b();
                            h hVar4 = iVar3.f4479i;
                            float fB4 = ((hVar4.c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4479i.f4471k), Integer.valueOf(iVar3.f4479i.f4469i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4480j.f4471k), Integer.valueOf(iVar3.f4480j.f4469i))).intValue();
                            iVar3.f4480j.c(fA2);
                            iVar3.f4480j.d(fB2);
                            iVar3.f4480j.f4470j = iIntValue2;
                            iVar3.f4479i.c(fA4);
                            iVar3.f4479i.d(fB4);
                            iVar3.f4479i.f4470j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator2.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator2.getAnimatedFraction();
                            float fA5 = iVar3.f4480j.a();
                            float f3 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.f4480j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f3) + fA5;
                            float fA7 = iVar3.f4479i.a();
                            h hVar6 = iVar3.f4479i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f3) + fA7;
                            float fB5 = iVar3.f4480j.b();
                            h hVar7 = iVar3.f4480j;
                            float fB6 = ((hVar7.c - hVar7.b()) * f3) + fB5;
                            float fB7 = iVar3.f4479i.b();
                            h hVar8 = iVar3.f4479i;
                            float fB8 = ((hVar8.c - hVar8.b()) * f3) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4479i.f4469i), Integer.valueOf(iVar3.f4479i.f4471k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4480j.f4469i), Integer.valueOf(iVar3.f4480j.f4471k))).intValue();
                            iVar3.f4480j.c(fA6);
                            iVar3.f4480j.d(fB6);
                            iVar3.f4480j.f4470j = iIntValue4;
                            iVar3.f4479i.c(fA8);
                            iVar3.f4479i.d(fB8);
                            iVar3.f4479i.f4470j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator2.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f4474b = (int) (valueAnimator2.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f4476f = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.f4487q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            iVar.J = animatorSet;
            animatorSet.playTogether(iVar.O, iVar.N);
            iVar.J.addListener(new e(iVar, 0));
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
                            iVar3.f4474b = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator2.getAnimatedFraction();
                            iVar3.f4476f = (int) (255.0f * animatedFraction);
                            iVar3.f4487q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator2.getAnimatedFraction();
                            float fA = iVar3.f4480j.a();
                            h hVar = iVar3.f4480j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f4479i.a();
                            h hVar2 = iVar3.f4479i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.f4480j.b();
                            h hVar3 = iVar3.f4480j;
                            float fB2 = ((hVar3.c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f4479i.b();
                            h hVar4 = iVar3.f4479i;
                            float fB4 = ((hVar4.c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4479i.f4471k), Integer.valueOf(iVar3.f4479i.f4469i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4480j.f4471k), Integer.valueOf(iVar3.f4480j.f4469i))).intValue();
                            iVar3.f4480j.c(fA2);
                            iVar3.f4480j.d(fB2);
                            iVar3.f4480j.f4470j = iIntValue2;
                            iVar3.f4479i.c(fA4);
                            iVar3.f4479i.d(fB4);
                            iVar3.f4479i.f4470j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator2.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator2.getAnimatedFraction();
                            float fA5 = iVar3.f4480j.a();
                            float f3 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.f4480j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f3) + fA5;
                            float fA7 = iVar3.f4479i.a();
                            h hVar6 = iVar3.f4479i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f3) + fA7;
                            float fB5 = iVar3.f4480j.b();
                            h hVar7 = iVar3.f4480j;
                            float fB6 = ((hVar7.c - hVar7.b()) * f3) + fB5;
                            float fB7 = iVar3.f4479i.b();
                            h hVar8 = iVar3.f4479i;
                            float fB8 = ((hVar8.c - hVar8.b()) * f3) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4479i.f4469i), Integer.valueOf(iVar3.f4479i.f4471k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4480j.f4469i), Integer.valueOf(iVar3.f4480j.f4471k))).intValue();
                            iVar3.f4480j.c(fA6);
                            iVar3.f4480j.d(fB6);
                            iVar3.f4480j.f4470j = iIntValue4;
                            iVar3.f4479i.c(fA8);
                            iVar3.f4479i.d(fB8);
                            iVar3.f4479i.f4470j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator2.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f4474b = (int) (valueAnimator2.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f4476f = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.f4487q = 1.0f;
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
                            iVar3.f4474b = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator2.getAnimatedFraction();
                            iVar3.f4476f = (int) (255.0f * animatedFraction);
                            iVar3.f4487q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator2.getAnimatedFraction();
                            float fA = iVar3.f4480j.a();
                            h hVar = iVar3.f4480j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f4479i.a();
                            h hVar2 = iVar3.f4479i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.f4480j.b();
                            h hVar3 = iVar3.f4480j;
                            float fB2 = ((hVar3.c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f4479i.b();
                            h hVar4 = iVar3.f4479i;
                            float fB4 = ((hVar4.c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4479i.f4471k), Integer.valueOf(iVar3.f4479i.f4469i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4480j.f4471k), Integer.valueOf(iVar3.f4480j.f4469i))).intValue();
                            iVar3.f4480j.c(fA2);
                            iVar3.f4480j.d(fB2);
                            iVar3.f4480j.f4470j = iIntValue2;
                            iVar3.f4479i.c(fA4);
                            iVar3.f4479i.d(fB4);
                            iVar3.f4479i.f4470j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator2.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator2.getAnimatedFraction();
                            float fA5 = iVar3.f4480j.a();
                            float f3 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.f4480j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f3) + fA5;
                            float fA7 = iVar3.f4479i.a();
                            h hVar6 = iVar3.f4479i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f3) + fA7;
                            float fB5 = iVar3.f4480j.b();
                            h hVar7 = iVar3.f4480j;
                            float fB6 = ((hVar7.c - hVar7.b()) * f3) + fB5;
                            float fB7 = iVar3.f4479i.b();
                            h hVar8 = iVar3.f4479i;
                            float fB8 = ((hVar8.c - hVar8.b()) * f3) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4479i.f4469i), Integer.valueOf(iVar3.f4479i.f4471k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4480j.f4469i), Integer.valueOf(iVar3.f4480j.f4471k))).intValue();
                            iVar3.f4480j.c(fA6);
                            iVar3.f4480j.d(fB6);
                            iVar3.f4480j.f4470j = iIntValue4;
                            iVar3.f4479i.c(fA8);
                            iVar3.f4479i.d(fB8);
                            iVar3.f4479i.f4470j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator2.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f4474b = (int) (valueAnimator2.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f4476f = (int) ((1.0f - valueAnimator2.getAnimatedFraction()) * 255.0f);
                            iVar3.f4487q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            AnimatorSet animatorSet2 = new AnimatorSet();
            iVar.K = animatorSet2;
            animatorSet2.playTogether(iVar.P, iVar.Q);
            iVar.K.addListener(new e(iVar, 1));
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
            iVar.R = valueAnimatorOfFloat5;
            valueAnimatorOfFloat5.setDuration(350L);
            ValueAnimator valueAnimator2 = iVar.R;
            com.coui.appcompat.animation.b bVar = i.Y;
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
                            iVar3.f4474b = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator3.getAnimatedFraction();
                            iVar3.f4476f = (int) (255.0f * animatedFraction);
                            iVar3.f4487q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator3.getAnimatedFraction();
                            float fA = iVar3.f4480j.a();
                            h hVar = iVar3.f4480j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f4479i.a();
                            h hVar2 = iVar3.f4479i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.f4480j.b();
                            h hVar3 = iVar3.f4480j;
                            float fB2 = ((hVar3.c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f4479i.b();
                            h hVar4 = iVar3.f4479i;
                            float fB4 = ((hVar4.c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4479i.f4471k), Integer.valueOf(iVar3.f4479i.f4469i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4480j.f4471k), Integer.valueOf(iVar3.f4480j.f4469i))).intValue();
                            iVar3.f4480j.c(fA2);
                            iVar3.f4480j.d(fB2);
                            iVar3.f4480j.f4470j = iIntValue2;
                            iVar3.f4479i.c(fA4);
                            iVar3.f4479i.d(fB4);
                            iVar3.f4479i.f4470j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator3.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator3.getAnimatedFraction();
                            float fA5 = iVar3.f4480j.a();
                            float f3 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.f4480j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f3) + fA5;
                            float fA7 = iVar3.f4479i.a();
                            h hVar6 = iVar3.f4479i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f3) + fA7;
                            float fB5 = iVar3.f4480j.b();
                            h hVar7 = iVar3.f4480j;
                            float fB6 = ((hVar7.c - hVar7.b()) * f3) + fB5;
                            float fB7 = iVar3.f4479i.b();
                            h hVar8 = iVar3.f4479i;
                            float fB8 = ((hVar8.c - hVar8.b()) * f3) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4479i.f4469i), Integer.valueOf(iVar3.f4479i.f4471k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4480j.f4469i), Integer.valueOf(iVar3.f4480j.f4471k))).intValue();
                            iVar3.f4480j.c(fA6);
                            iVar3.f4480j.d(fB6);
                            iVar3.f4480j.f4470j = iIntValue4;
                            iVar3.f4479i.c(fA8);
                            iVar3.f4479i.d(fB8);
                            iVar3.f4479i.f4470j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator3.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f4474b = (int) (valueAnimator3.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f4476f = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.f4487q = 1.0f;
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
                            iVar3.f4474b = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator3.getAnimatedFraction();
                            iVar3.f4476f = (int) (255.0f * animatedFraction);
                            iVar3.f4487q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator3.getAnimatedFraction();
                            float fA = iVar3.f4480j.a();
                            h hVar = iVar3.f4480j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f4479i.a();
                            h hVar2 = iVar3.f4479i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.f4480j.b();
                            h hVar3 = iVar3.f4480j;
                            float fB2 = ((hVar3.c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f4479i.b();
                            h hVar4 = iVar3.f4479i;
                            float fB4 = ((hVar4.c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4479i.f4471k), Integer.valueOf(iVar3.f4479i.f4469i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4480j.f4471k), Integer.valueOf(iVar3.f4480j.f4469i))).intValue();
                            iVar3.f4480j.c(fA2);
                            iVar3.f4480j.d(fB2);
                            iVar3.f4480j.f4470j = iIntValue2;
                            iVar3.f4479i.c(fA4);
                            iVar3.f4479i.d(fB4);
                            iVar3.f4479i.f4470j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator3.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator3.getAnimatedFraction();
                            float fA5 = iVar3.f4480j.a();
                            float f3 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.f4480j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f3) + fA5;
                            float fA7 = iVar3.f4479i.a();
                            h hVar6 = iVar3.f4479i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f3) + fA7;
                            float fB5 = iVar3.f4480j.b();
                            h hVar7 = iVar3.f4480j;
                            float fB6 = ((hVar7.c - hVar7.b()) * f3) + fB5;
                            float fB7 = iVar3.f4479i.b();
                            h hVar8 = iVar3.f4479i;
                            float fB8 = ((hVar8.c - hVar8.b()) * f3) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4479i.f4469i), Integer.valueOf(iVar3.f4479i.f4471k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4480j.f4469i), Integer.valueOf(iVar3.f4480j.f4471k))).intValue();
                            iVar3.f4480j.c(fA6);
                            iVar3.f4480j.d(fB6);
                            iVar3.f4480j.f4470j = iIntValue4;
                            iVar3.f4479i.c(fA8);
                            iVar3.f4479i.d(fB8);
                            iVar3.f4479i.f4470j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator3.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f4474b = (int) (valueAnimator3.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f4476f = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.f4487q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            AnimatorSet animatorSet3 = new AnimatorSet();
            iVar.L = animatorSet3;
            animatorSet3.playTogether(iVar.T, iVar.R);
            iVar.L.addListener(new e(iVar, 2));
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
                            iVar3.f4474b = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator3.getAnimatedFraction();
                            iVar3.f4476f = (int) (255.0f * animatedFraction);
                            iVar3.f4487q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator3.getAnimatedFraction();
                            float fA = iVar3.f4480j.a();
                            h hVar = iVar3.f4480j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f4479i.a();
                            h hVar2 = iVar3.f4479i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.f4480j.b();
                            h hVar3 = iVar3.f4480j;
                            float fB2 = ((hVar3.c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f4479i.b();
                            h hVar4 = iVar3.f4479i;
                            float fB4 = ((hVar4.c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4479i.f4471k), Integer.valueOf(iVar3.f4479i.f4469i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4480j.f4471k), Integer.valueOf(iVar3.f4480j.f4469i))).intValue();
                            iVar3.f4480j.c(fA2);
                            iVar3.f4480j.d(fB2);
                            iVar3.f4480j.f4470j = iIntValue2;
                            iVar3.f4479i.c(fA4);
                            iVar3.f4479i.d(fB4);
                            iVar3.f4479i.f4470j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator3.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator3.getAnimatedFraction();
                            float fA5 = iVar3.f4480j.a();
                            float f3 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.f4480j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f3) + fA5;
                            float fA7 = iVar3.f4479i.a();
                            h hVar6 = iVar3.f4479i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f3) + fA7;
                            float fB5 = iVar3.f4480j.b();
                            h hVar7 = iVar3.f4480j;
                            float fB6 = ((hVar7.c - hVar7.b()) * f3) + fB5;
                            float fB7 = iVar3.f4479i.b();
                            h hVar8 = iVar3.f4479i;
                            float fB8 = ((hVar8.c - hVar8.b()) * f3) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4479i.f4469i), Integer.valueOf(iVar3.f4479i.f4471k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4480j.f4469i), Integer.valueOf(iVar3.f4480j.f4471k))).intValue();
                            iVar3.f4480j.c(fA6);
                            iVar3.f4480j.d(fB6);
                            iVar3.f4480j.f4470j = iIntValue4;
                            iVar3.f4479i.c(fA8);
                            iVar3.f4479i.d(fB8);
                            iVar3.f4479i.f4470j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator3.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f4474b = (int) (valueAnimator3.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f4476f = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.f4487q = 1.0f;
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
                            iVar3.f4474b = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 1:
                            float animatedFraction = valueAnimator3.getAnimatedFraction();
                            iVar3.f4476f = (int) (255.0f * animatedFraction);
                            iVar3.f4487q = (animatedFraction * 0.3f) + 0.7f;
                            iVar3.invalidateSelf();
                            break;
                        case 2:
                            float animatedFraction2 = valueAnimator3.getAnimatedFraction();
                            float fA = iVar3.f4480j.a();
                            h hVar = iVar3.f4480j;
                            float fA2 = ((hVar.d - hVar.a()) * animatedFraction2) + fA;
                            float fA3 = iVar3.f4479i.a();
                            h hVar2 = iVar3.f4479i;
                            float fA4 = ((hVar2.d - hVar2.a()) * animatedFraction2) + fA3;
                            float fB = iVar3.f4480j.b();
                            h hVar3 = iVar3.f4480j;
                            float fB2 = ((hVar3.c - hVar3.b()) * animatedFraction2) + fB;
                            float fB3 = iVar3.f4479i.b();
                            h hVar4 = iVar3.f4479i;
                            float fB4 = ((hVar4.c - hVar4.b()) * animatedFraction2) + fB3;
                            ArgbEvaluator argbEvaluator = i.Z;
                            int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4479i.f4471k), Integer.valueOf(iVar3.f4479i.f4469i))).intValue();
                            int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction2, Integer.valueOf(iVar3.f4480j.f4471k), Integer.valueOf(iVar3.f4480j.f4469i))).intValue();
                            iVar3.f4480j.c(fA2);
                            iVar3.f4480j.d(fB2);
                            iVar3.f4480j.f4470j = iIntValue2;
                            iVar3.f4479i.c(fA4);
                            iVar3.f4479i.d(fB4);
                            iVar3.f4479i.f4470j = iIntValue;
                            iVar3.invalidateSelf();
                            break;
                        case 3:
                            float animatedFraction3 = 1.0f - valueAnimator3.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction3) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction3 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 4:
                            float animatedFraction4 = valueAnimator3.getAnimatedFraction();
                            float fA5 = iVar3.f4480j.a();
                            float f3 = 1.0f - animatedFraction4;
                            h hVar5 = iVar3.f4480j;
                            float fA6 = ((hVar5.d - hVar5.a()) * f3) + fA5;
                            float fA7 = iVar3.f4479i.a();
                            h hVar6 = iVar3.f4479i;
                            float fA8 = ((hVar6.d - hVar6.a()) * f3) + fA7;
                            float fB5 = iVar3.f4480j.b();
                            h hVar7 = iVar3.f4480j;
                            float fB6 = ((hVar7.c - hVar7.b()) * f3) + fB5;
                            float fB7 = iVar3.f4479i.b();
                            h hVar8 = iVar3.f4479i;
                            float fB8 = ((hVar8.c - hVar8.b()) * f3) + fB7;
                            ArgbEvaluator argbEvaluator2 = i.Z;
                            int iIntValue3 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4479i.f4469i), Integer.valueOf(iVar3.f4479i.f4471k))).intValue();
                            int iIntValue4 = ((Integer) argbEvaluator2.evaluate(animatedFraction4, Integer.valueOf(iVar3.f4480j.f4469i), Integer.valueOf(iVar3.f4480j.f4471k))).intValue();
                            iVar3.f4480j.c(fA6);
                            iVar3.f4480j.d(fB6);
                            iVar3.f4480j.f4470j = iIntValue4;
                            iVar3.f4479i.c(fA8);
                            iVar3.f4479i.d(fB8);
                            iVar3.f4479i.f4470j = iIntValue3;
                            iVar3.invalidateSelf();
                            break;
                        case 5:
                            float animatedFraction5 = valueAnimator3.getAnimatedFraction();
                            iVar3.f4488r = (0.3f * animatedFraction5) + 0.7f;
                            iVar3.f4477g = (int) (animatedFraction5 * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        case 6:
                            iVar3.f4474b = (int) (valueAnimator3.getAnimatedFraction() * 255.0f);
                            iVar3.invalidateSelf();
                            break;
                        default:
                            iVar3.f4476f = (int) ((1.0f - valueAnimator3.getAnimatedFraction()) * 255.0f);
                            iVar3.f4487q = 1.0f;
                            iVar3.invalidateSelf();
                            break;
                    }
                }
            });
            AnimatorSet animatorSet4 = new AnimatorSet();
            iVar.M = animatorSet4;
            animatorSet4.playTogether(iVar.U, iVar.S);
            iVar.M.addListener(new e(iVar, 3));
            this.f4361a = iVar;
            if (getImportantForAccessibility() == 0) {
                setImportantForAccessibility(1);
            }
            this.f4377z = (AccessibilityManager) context.getSystemService("accessibility");
            setProgress(this.f4371s);
            setMax(this.f4370r);
            a();
            return;
        }
        throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
    }
}
