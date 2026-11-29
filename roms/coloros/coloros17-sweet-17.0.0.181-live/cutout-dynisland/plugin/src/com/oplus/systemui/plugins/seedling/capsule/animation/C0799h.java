package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0799h extends AnimatorListenerAdapter {
    public final ChangeListenerManager a = ChangeListenerManager.Companion.getInstance();
    public final com.oplus.systemui.livealert.classic.origin.d b;
    public final /* synthetic */ C0800i c;
    public final /* synthetic */ StatusBarAnimationData d;
    public final /* synthetic */ CapsuleContainer e;

    public C0799h(C0800i c0800i, StatusBarAnimationData statusBarAnimationData, CapsuleContainer capsuleContainer) {
        this.c = c0800i;
        this.d = statusBarAnimationData;
        this.e = capsuleContainer;
        this.b = new com.oplus.systemui.livealert.classic.origin.d(c0800i, this, statusBarAnimationData, 10);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        CapsuleContainer capsuleContainer = this.e;
        capsuleContainer.setIsAnimatorRunning(false);
        capsuleContainer.removeCallbacks(this.b);
        if (this.c.d) {
            this.a.notifyAnimationCancel(this.d);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        CapsuleContainer capsuleContainer = this.e;
        capsuleContainer.p();
        capsuleContainer.setIsAnimatorRunning(false);
        capsuleContainer.removeCallbacks(this.b);
        if (this.c.d) {
            this.a.notifyAnimationEnd(this.d);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        CapsuleContainer capsuleContainer = this.e;
        capsuleContainer.setIsAnimatorRunning(true);
        capsuleContainer.postDelayed(this.b, 50L);
    }
}
