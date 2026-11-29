package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends AnimatorListenerAdapter {
    public final ChangeListenerManager a = ChangeListenerManager.Companion.getInstance();
    public final com.oplus.systemui.livealert.classic.source.d b;
    public final /* synthetic */ StatusBarAnimationData c;
    public final /* synthetic */ CapsuleContainer d;
    public final /* synthetic */ CapsuleView e;

    public C(StatusBarAnimationData statusBarAnimationData, CapsuleContainer capsuleContainer, CapsuleView capsuleView) {
        this.c = statusBarAnimationData;
        this.d = capsuleContainer;
        this.e = capsuleView;
        this.b = new com.oplus.systemui.livealert.classic.source.d(16, this, statusBarAnimationData);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        CapsuleContainer capsuleContainer = this.d;
        capsuleContainer.setIsAnimatorRunning(false);
        capsuleContainer.removeCallbacks(this.b);
        this.a.notifyAnimationCancel(this.c);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        CapsuleContainer capsuleContainer = this.d;
        capsuleContainer.p();
        capsuleContainer.setCapsuleMiniViewShown(false);
        capsuleContainer.setIsAnimatorRunning(false);
        capsuleContainer.removeCallbacks(this.b);
        this.a.notifyAnimationEnd(this.c);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        CapsuleContainer capsuleContainer = this.d;
        capsuleContainer.setIsAnimatorRunning(true);
        capsuleContainer.postDelayed(this.b, 50L);
        this.e.setAlpha(1.0f);
    }
}
