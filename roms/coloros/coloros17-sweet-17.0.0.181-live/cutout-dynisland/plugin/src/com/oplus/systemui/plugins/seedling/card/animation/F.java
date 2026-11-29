package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class F extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(View view, long j) {
        super("DisappearAnimatorFragment");
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = j;
        EmptySet emptySet = EmptySet.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder("getPlayAnimator, appearDuration:");
        long j = this.d;
        sb.append(j);
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "DisappearAnimatorFragment", sb.toString());
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
        return valueAnimatorOfFloat;
    }
}
