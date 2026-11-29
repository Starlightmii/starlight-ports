package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.ValueAnimator;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final long d;
    public final long e;
    public final long f;
    public final Function0 g;
    public boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(long j, long j2, long j3, Function0 metConditionCallback) {
        super("FractionConditionAnimatorFragment");
        Intrinsics.checkNotNullParameter(metConditionCallback, "metConditionCallback");
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = metConditionCallback;
        EmptySet emptySet = EmptySet.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(this.d);
        valueAnimatorOfFloat.setStartDelay(this.e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.systemui.plugins.seedling.animatorscenes.Y
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Z z = this.a;
                if (z.h || z.f >= it.getAnimatedFraction() * z.d) {
                    return;
                }
                z.h = true;
                z.g.invoke();
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
        return valueAnimatorOfFloat;
    }
}
