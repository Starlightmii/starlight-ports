package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0795d extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0796e b;

    public /* synthetic */ C0795d(C0796e c0796e, int i) {
        this.a = i;
        this.b = c0796e;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        switch (this.a) {
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.b.setIsAnimatorRunning(false);
                break;
            default:
                super.onAnimationCancel(animation);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0796e c0796e = this.b;
                c0796e.b.p();
                c0796e.b.setIsAnimatorRunning(false);
                break;
            default:
                super.onAnimationEnd(animation);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.g.invoke();
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.b.setIsAnimatorRunning(true);
                break;
        }
    }
}
