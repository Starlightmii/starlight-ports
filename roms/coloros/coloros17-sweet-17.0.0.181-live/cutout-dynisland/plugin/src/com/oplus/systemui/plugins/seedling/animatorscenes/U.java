package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class U extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardToLargeInstantCard", "onAnimationEnd", null, 8);
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardToSmallInstantCard", "onAnimationEnd", null, 8);
                break;
        }
    }
}
