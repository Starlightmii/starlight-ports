package com.oplus.systemui.plugins.shared.template.animator.page;

import android.animation.Animator;
import com.oplus.systemui.plugins.common.util.o;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Animator.AnimatorListener {
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        o.d("Template", "CapsuleWidthChangedTransition", "doOnStart", null, 8);
    }
}
