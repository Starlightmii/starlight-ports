package com.oplus.systemui.plugins.r8;

import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class O3 {
    public static final PathInterpolator B = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    public static final PathInterpolator C = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
    public boolean A;
    public final ValueAnimator a;
    public final ValueAnimator b;
    public final ValueAnimator c;
    public final View d;
    public int e;
    public int f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public final float n;
    public final float o;
    public final float p;
    public final float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public final boolean x;
    public boolean y;
    public final boolean z;

    public O3(View view) {
        final int i = 2;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        this.a = duration;
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(340L);
        this.b = duration2;
        ValueAnimator duration3 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.c = duration3;
        final int i2 = 0;
        this.e = 0;
        this.f = 15;
        this.g = 0.98f;
        this.h = Float.MAX_VALUE;
        this.i = Float.MAX_VALUE;
        this.n = 0.5f;
        this.o = 1.0f;
        final int i3 = 1;
        this.x = true;
        this.y = true;
        this.z = true;
        this.A = false;
        this.d = view;
        duration.setInterpolator(B);
        duration2.setInterpolator(C);
        duration3.setInterpolator(new C0057b4(2));
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.oplus.systemui.plugins.r8.M3
            public final /* synthetic */ O3 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i4 = i;
                O3 o3 = this.b;
                o3.getClass();
                switch (i4) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float f = o3.v;
                        float f2 = f - ((f - o3.t) * fFloatValue);
                        View view2 = o3.d;
                        view2.setTranslationX(f2);
                        float f3 = o3.w;
                        view2.setTranslationY(f3 - ((f3 - o3.u) * fFloatValue));
                        break;
                    case 1:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float f4 = o3.h;
                        float fA = com.heytap.log.a.a(1.0f, f4, fFloatValue2, f4);
                        View view3 = o3.d;
                        view3.setScaleX(fA);
                        float f5 = o3.i;
                        view3.setScaleY(((1.0f - f5) * fFloatValue2) + f5);
                        break;
                    default:
                        float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float f6 = o3.h - ((o3.i - o3.g) * fFloatValue3);
                        View view4 = o3.d;
                        view4.setScaleX(f6);
                        float f7 = o3.i;
                        view4.setScaleY(f7 - ((f7 - o3.g) * fFloatValue3));
                        break;
                }
            }
        });
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.oplus.systemui.plugins.r8.M3
            public final /* synthetic */ O3 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i4 = i3;
                O3 o3 = this.b;
                o3.getClass();
                switch (i4) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float f = o3.v;
                        float f2 = f - ((f - o3.t) * fFloatValue);
                        View view2 = o3.d;
                        view2.setTranslationX(f2);
                        float f3 = o3.w;
                        view2.setTranslationY(f3 - ((f3 - o3.u) * fFloatValue));
                        break;
                    case 1:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float f4 = o3.h;
                        float fA = com.heytap.log.a.a(1.0f, f4, fFloatValue2, f4);
                        View view3 = o3.d;
                        view3.setScaleX(fA);
                        float f5 = o3.i;
                        view3.setScaleY(((1.0f - f5) * fFloatValue2) + f5);
                        break;
                    default:
                        float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float f6 = o3.h - ((o3.i - o3.g) * fFloatValue3);
                        View view4 = o3.d;
                        view4.setScaleX(f6);
                        float f7 = o3.i;
                        view4.setScaleY(f7 - ((f7 - o3.g) * fFloatValue3));
                        break;
                }
            }
        });
        duration3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.oplus.systemui.plugins.r8.M3
            public final /* synthetic */ O3 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i4 = i2;
                O3 o3 = this.b;
                o3.getClass();
                switch (i4) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float f = o3.v;
                        float f2 = f - ((f - o3.t) * fFloatValue);
                        View view2 = o3.d;
                        view2.setTranslationX(f2);
                        float f3 = o3.w;
                        view2.setTranslationY(f3 - ((f3 - o3.u) * fFloatValue));
                        break;
                    case 1:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float f4 = o3.h;
                        float fA = com.heytap.log.a.a(1.0f, f4, fFloatValue2, f4);
                        View view3 = o3.d;
                        view3.setScaleX(fA);
                        float f5 = o3.i;
                        view3.setScaleY(((1.0f - f5) * fFloatValue2) + f5);
                        break;
                    default:
                        float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        float f6 = o3.h - ((o3.i - o3.g) * fFloatValue3);
                        View view4 = o3.d;
                        view4.setScaleX(f6);
                        float f7 = o3.i;
                        view4.setScaleY(f7 - ((f7 - o3.g) * fFloatValue3));
                        break;
                }
            }
        });
        duration3.addListener(new N3(this));
        c();
        float fRound = Math.round(TypedValue.applyDimension(1, 70.0f, view.getContext().getResources().getDisplayMetrics())) * 1.0f;
        this.q = fRound;
        this.p = fRound;
    }

    public final void a(MotionEvent motionEvent) {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator.isRunning()) {
            valueAnimator.pause();
        }
        c();
        this.j = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        this.k = rawY;
        this.r = this.j;
        this.s = rawY;
        if (this.x) {
            ValueAnimator valueAnimator2 = this.b;
            if (valueAnimator2.isRunning()) {
                valueAnimator2.pause();
            }
            View view = this.d;
            this.h = view.getScaleX();
            float scaleY = view.getScaleY();
            this.i = scaleY;
            float f = this.h;
            float f2 = this.g;
            if (f == f2 && scaleY == f2) {
                return;
            }
            this.a.start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    public final void b() {
        boolean z = this.x;
        View view = this.d;
        if (z) {
            ValueAnimator valueAnimator = this.a;
            if (valueAnimator.isRunning()) {
                valueAnimator.pause();
            }
            this.h = view.getScaleX();
            float scaleY = view.getScaleY();
            this.i = scaleY;
            if (this.h != 1.0f || scaleY != 1.0f) {
                this.b.start();
            }
        }
        if (this.j != Float.MAX_VALUE && this.k != Float.MAX_VALUE && this.A) {
            this.A = false;
            if (this.y) {
                this.v = view.getTranslationX();
                float translationY = view.getTranslationY();
                this.w = translationY;
                float f = this.v;
                float f2 = this.t;
                if (f == f2 || f2 == Float.MAX_VALUE) {
                    float f3 = this.u;
                    if (translationY != f3 && f3 != Float.MAX_VALUE) {
                        this.c.start();
                    }
                } else {
                    this.c.start();
                }
            }
        }
        c();
    }

    public final void c() {
        this.j = Float.MAX_VALUE;
        this.k = Float.MAX_VALUE;
        this.r = Float.MAX_VALUE;
        this.s = Float.MAX_VALUE;
        this.l = Float.MAX_VALUE;
        this.m = Float.MAX_VALUE;
    }
}
