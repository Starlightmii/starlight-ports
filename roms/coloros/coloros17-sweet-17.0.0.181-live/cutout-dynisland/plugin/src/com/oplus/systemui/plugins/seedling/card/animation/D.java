package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.oplus.systemui.plugins.r8.C0299jo;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class D extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final InstantContainer d;
    public final com.oplus.systemui.plugins.seedling.card.ui.model.n e;
    public final long f;
    public final int g;
    public final long h;

    public D(InstantContainer instantContainer, com.oplus.systemui.plugins.seedling.card.ui.model.n nVar, long j, int i, long j2) {
        super("ShapeAppearAnimatorFragment");
        this.d = instantContainer;
        this.e = nVar;
        this.f = j;
        this.g = i;
        this.h = j2;
        EmptySet emptySet = EmptySet.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder("getPlayAnimator appearDuration:");
        long j = this.f;
        sb.append(j);
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "ShapeAppearAnimatorFragment", sb.toString());
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(this.h);
        valueAnimatorOfFloat.addListener(new C0299jo(10, this, valueAnimatorOfFloat));
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
        return valueAnimatorOfFloat;
    }
}
