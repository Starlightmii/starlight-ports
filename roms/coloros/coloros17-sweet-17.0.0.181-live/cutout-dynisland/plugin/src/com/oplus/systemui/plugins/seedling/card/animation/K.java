package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.C0709yf;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class K extends AbstractC0813c {
    public final View d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final long i;
    public final PathInterpolator j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(View view, float f, float f2, float f3, float f4, long j, PathInterpolator transInterpolator, int i) {
        super("TransFragment");
        transInterpolator = (i & 64) != 0 ? com.oplus.systemui.plugins.seedling.util.g.c : transInterpolator;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(transInterpolator, "transInterpolator");
        Intrinsics.checkNotNullParameter("TransFragment", "fragmentName");
        this.d = view;
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = f4;
        this.i = j;
        this.j = transInterpolator;
        new LinkedHashSet().add(view);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.j);
        valueAnimatorOfFloat.setDuration(this.i);
        valueAnimatorOfFloat.addUpdateListener(new C0709yf(8, this));
        return valueAnimatorOfFloat;
    }
}
