package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t extends AnimatorListenerAdapter {
    public final /* synthetic */ OplusLottieAnimationView a;

    public t(OplusLottieAnimationView oplusLottieAnimationView) {
        this.a = oplusLottieAnimationView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        OplusLottieAnimationView oplusLottieAnimationView = this.a;
        oplusLottieAnimationView.isAnimating = false;
        AnimatorListenerAdapter animatorListener = oplusLottieAnimationView.getAnimatorListener();
        if (animatorListener != null) {
            animatorListener.onAnimationCancel(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        OplusLottieAnimationView oplusLottieAnimationView = this.a;
        oplusLottieAnimationView.isAnimating = false;
        Pair pair = oplusLottieAnimationView.pendingData;
        if (pair != null) {
            oplusLottieAnimationView.pendingData = null;
            oplusLottieAnimationView.applyAnimation((com.oplus.systemui.plugins.shared.data.media.model.q) pair.c(), ((Boolean) pair.d()).booleanValue());
        }
        AnimatorListenerAdapter animatorListener = oplusLottieAnimationView.getAnimatorListener();
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.onAnimationStart(animation);
        OplusLottieAnimationView oplusLottieAnimationView = this.a;
        oplusLottieAnimationView.isAnimating = true;
        oplusLottieAnimationView.pendingPlayWhenLoaded = false;
        AnimatorListenerAdapter animatorListener = oplusLottieAnimationView.getAnimatorListener();
        if (animatorListener != null) {
            animatorListener.onAnimationStart(animation);
        }
    }
}
