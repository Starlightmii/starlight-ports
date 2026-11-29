package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0786u extends AnimatorListenerAdapter {
    public final /* synthetic */ InstantContainer a;
    public final /* synthetic */ Ref.ObjectRef b;

    public C0786u(InstantContainer instantContainer, Ref.ObjectRef objectRef) {
        this.a = instantContainer;
        this.b = objectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CapsuleToLargeInstantCard", "onAnimationStart singleCardAppearScene", null, 8);
        InstantContainer instantContainer = this.a;
        instantContainer.setAlpha(1.0f);
        Ref.ObjectRef objectRef = this.b;
        instantContainer.setAnimatorState(new C0794c(((View) objectRef.element).getMeasuredWidth(), ((View) objectRef.element).getMeasuredHeight()));
    }
}
