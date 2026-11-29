package com.oplus.systemui.plugins.shared.template.animator.transition;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.seedling.capsule.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final DecelerateInterpolator h = new DecelerateInterpolator();
    public final View a;
    public final ValueAnimator b;
    public a c;
    public final Rect d;
    public final Rect e;
    public final Rect f;
    public final g g;

    public c(View layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.a = layout;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(h);
        valueAnimatorOfFloat.addUpdateListener(new C0709yf(11, this));
        valueAnimatorOfFloat.addListener(new X(12, this));
        this.b = valueAnimatorOfFloat;
        this.d = new Rect();
        this.e = new Rect();
        this.f = new Rect();
        this.g = new g(2, this);
    }

    public final void a() {
        View view = this.a;
        g gVar = this.g;
        view.removeOnLayoutChangeListener(gVar);
        view.addOnLayoutChangeListener(gVar);
    }

    public final void b() {
        this.b.setDuration(200L);
    }

    public final void c(C0057b4 interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.b.setInterpolator(interpolator);
    }

    public final void d() {
        this.a.removeOnLayoutChangeListener(this.g);
    }
}
