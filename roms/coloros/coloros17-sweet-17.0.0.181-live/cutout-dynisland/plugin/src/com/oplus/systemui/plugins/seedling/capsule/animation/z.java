package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.ImageView;
import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationData;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class z extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ CapsuleContainer b;
    public final /* synthetic */ StatusBarAnimationData c;
    public final /* synthetic */ CapsuleView d;
    public final /* synthetic */ View e;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.capsule.h f;

    public z(CapsuleContainer capsuleContainer, StatusBarAnimationData statusBarAnimationData, CapsuleView capsuleView, View view, com.oplus.systemui.plugins.seedling.capsule.h hVar) {
        this.b = capsuleContainer;
        this.c = statusBarAnimationData;
        this.d = capsuleView;
        this.e = view;
        this.f = hVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        C0822a c0822a = com.oplus.systemui.plugins.seedling.statemachine.i.a.a.g;
        if (!(c0822a instanceof C0829c) && !(c0822a instanceof C0832f) && !(c0822a instanceof C0833g) && (!AbstractC0751b.a() || (!(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && !(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N)))) {
            this.b.setIsAnimatorRunning(false);
        }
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
            this.f.y(false, false);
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
