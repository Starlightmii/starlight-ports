package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0772l0 extends AnimatorListenerAdapter {
    public final /* synthetic */ InstantContainer a;
    public final /* synthetic */ Ref.ObjectRef b;

    public C0772l0(InstantContainer instantContainer, Ref.ObjectRef objectRef) {
        this.a = instantContainer;
        this.b = objectRef;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LargeInstantCardToCard", "onAnimationEnd single card disappear", null, 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Ref.ObjectRef objectRef = this.b;
        this.a.setAnimatorState(new C0794c(((View) objectRef.element).getMeasuredWidth(), ((View) objectRef.element).getMeasuredHeight()));
    }
}
