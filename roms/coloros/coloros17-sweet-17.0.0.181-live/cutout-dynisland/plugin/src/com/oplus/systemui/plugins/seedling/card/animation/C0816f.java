package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.card.animation.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0816f extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final /* synthetic */ Ref.LongRef d;
    public final /* synthetic */ C0817g e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0816f(Ref.LongRef longRef, C0817g c0817g) {
        super("BlankShapeAppearAnimatorScene");
        this.d = longRef;
        this.e = c0817g;
        EmptySet emptySet = EmptySet.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.0f);
        this.d.element = 350L;
        valueAnimatorOfFloat.addListener(new C0814d(this.e, 1));
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
        return valueAnimatorOfFloat;
    }
}
