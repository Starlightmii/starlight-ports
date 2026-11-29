package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.C0709yf;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class J extends AbstractC0813c {
    public final View d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final long i;
    public final PathInterpolator j;
    public final int k;
    public final int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(View view, float f, float f2, float f3, float f4, long j, PathInterpolator sizeInterpolator, int i, int i2) {
        super("SizeFragment");
        f = (i2 & 2) != 0 ? view.getMeasuredWidth() * 0.12f : f;
        f2 = (i2 & 4) != 0 ? view.getMeasuredWidth() : f2;
        f3 = (i2 & 8) != 0 ? view.getMeasuredWidth() * 0.12f : f3;
        f4 = (i2 & 16) != 0 ? view.getMeasuredHeight() : f4;
        j = (i2 & 32) != 0 ? 300L : j;
        sizeInterpolator = (i2 & 64) != 0 ? com.oplus.systemui.plugins.seedling.util.g.c : sizeInterpolator;
        i = (i2 & 256) != 0 ? 0 : i;
        int i3 = (i2 & 512) != 0 ? 255 : 0;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sizeInterpolator, "sizeInterpolator");
        Intrinsics.checkNotNullParameter("SizeFragment", "fragmentName");
        this.d = view;
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = f4;
        this.i = j;
        this.j = sizeInterpolator;
        this.k = i;
        this.l = i3;
        new LinkedHashSet().add(view);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.j);
        valueAnimatorOfFloat.setDuration(this.i);
        valueAnimatorOfFloat.addUpdateListener(new C0709yf(7, this));
        return valueAnimatorOfFloat;
    }
}
