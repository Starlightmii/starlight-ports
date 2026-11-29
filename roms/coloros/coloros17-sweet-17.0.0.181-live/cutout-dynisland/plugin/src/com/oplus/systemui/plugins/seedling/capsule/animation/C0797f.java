package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0797f extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ CapsuleContainer b;

    public /* synthetic */ C0797f(CapsuleContainer capsuleContainer, int i) {
        this.a = i;
        this.b = capsuleContainer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setIsAnimatorRunning(false);
                break;
            case 1:
            default:
                super.onAnimationCancel(animation);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setIsAnimatorRunning(false);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setIsAnimatorRunning(false);
                break;
            case 4:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setIsAnimatorRunning(false);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                CapsuleContainer capsuleContainer = this.b;
                capsuleContainer.p();
                capsuleContainer.setIsAnimatorRunning(false);
                break;
            case 1:
            default:
                super.onAnimationEnd(animation);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setIsAnimatorRunning(false);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setIsAnimatorRunning(false);
                break;
            case 4:
                Intrinsics.checkNotNullParameter(animation, "animation");
                CapsuleContainer capsuleContainer2 = this.b;
                capsuleContainer2.setIsAnimatorRunning(false);
                float moonTransitionY = capsuleContainer2.getMoonTransitionY();
                capsuleContainer2.getLeftMoon().setTranslationY(moonTransitionY);
                capsuleContainer2.getRightMoon().setTranslationY(moonTransitionY);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                CapsuleContainer capsuleContainer = this.b;
                capsuleContainer.setIsAnimatorRunning(true);
                capsuleContainer.setAlpha(1.0f);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setAlpha(1.0f);
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "AppearAnimatorScene", "AppearAnimatorFragment begin. startDelay: " + animation.getStartDelay(), 8);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setIsAnimatorRunning(true);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setIsAnimatorRunning(true);
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                CapsuleContainer capsuleContainer2 = this.b;
                capsuleContainer2.setAlpha(1.0f);
                capsuleContainer2.setIsAnimatorRunning(true);
                break;
        }
    }
}
