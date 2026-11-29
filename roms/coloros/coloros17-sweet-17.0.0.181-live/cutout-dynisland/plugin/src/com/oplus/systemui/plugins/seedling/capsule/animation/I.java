package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.ImageView;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class I extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ CapsuleContainer b;
    public final /* synthetic */ StatusBarAnimationData c;
    public final /* synthetic */ CapsuleView d;
    public final /* synthetic */ View e;

    public I(CapsuleContainer capsuleContainer, StatusBarAnimationData statusBarAnimationData, CapsuleView capsuleView, View view) {
        this.b = capsuleContainer;
        this.c = statusBarAnimationData;
        this.d = capsuleView;
        this.e = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.b.setIsAnimatorRunning(false);
        this.a = true;
        ChangeListenerManager.Companion.getInstance().notifyAnimationCancel(this.c);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        CapsuleContainer capsuleContainer = this.b;
        capsuleContainer.setIsAnimatorRunning(false);
        if (!this.a) {
            capsuleContainer.getMeasuredWidth();
            CapsuleView capsuleView = this.d;
            capsuleView.getMeasuredWidth();
            capsuleContainer.getMeasuredHeight();
            capsuleView.getMeasuredHeight();
            capsuleContainer.getMeasuredWidth();
            capsuleView.getMeasuredWidth();
            capsuleContainer.getMeasuredHeight();
            capsuleView.getMeasuredHeight();
            com.heytap.log.core.bean.c.f(1.0f, 1.0f, 0.0f, 0.0f, 16).a(this.e);
            float moonTransitionY = capsuleContainer.getMoonTransitionY();
            ImageView cmView = capsuleContainer.getLeftMoon();
            Intrinsics.checkNotNullParameter(cmView, "cmView");
            cmView.setAlpha(1.0f);
            cmView.setTranslationX(0.0f);
            cmView.setTranslationY(moonTransitionY);
            ImageView cmView2 = capsuleContainer.getRightMoon();
            Intrinsics.checkNotNullParameter(cmView2, "cmView");
            cmView2.setAlpha(1.0f);
            cmView2.setTranslationX(0.0f);
            cmView2.setTranslationY(moonTransitionY);
            capsuleView.setRenderEffect(null);
            capsuleView.setHidden(true);
        }
        ChangeListenerManager.Companion.getInstance().notifyAnimationEnd(this.c);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.b.setIsAnimatorRunning(true);
        ChangeListenerManager.Companion.getInstance().notifyAnimationStart(this.c);
    }
}
