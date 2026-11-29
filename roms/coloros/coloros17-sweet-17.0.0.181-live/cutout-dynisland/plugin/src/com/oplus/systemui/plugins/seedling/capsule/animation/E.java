package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final /* synthetic */ int d;
    public final CapsuleContainer e;
    public final com.heytap.log.collect.auto.d f;
    public final com.oplus.systemui.plugins.baseservice.common.d g;
    public final C0793b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(CapsuleContainer capsuleContainer, int i) {
        super("MiniAppearAnimatorFragment");
        this.d = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
                super("DisappearAnimatorFragment");
                this.e = capsuleContainer;
                AbstractC0594uc.D(capsuleContainer.getMiniView());
                this.f = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
                this.g = new com.oplus.systemui.plugins.baseservice.common.d(capsuleContainer.getMiniView());
                this.h = new C0793b(com.oplus.systemui.plugins.seedling.util.g.a, 100L, 0L);
                break;
            default:
                Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
                this.e = capsuleContainer;
                AbstractC0594uc.D(capsuleContainer.getMiniView());
                this.f = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
                this.g = new com.oplus.systemui.plugins.baseservice.common.d(capsuleContainer.getMiniView());
                this.h = new C0793b(com.oplus.systemui.plugins.seedling.util.g.a, 100L, 0L);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        CapsuleContainer capsuleContainer = this.e;
        com.oplus.systemui.plugins.baseservice.common.d dVar = this.g;
        C0793b c0793b = this.h;
        int i = this.d;
        Intrinsics.checkNotNullParameter(context, "context");
        switch (i) {
            case 0:
                Pa pa = new Pa();
                pa.a = 0.0f;
                Pa pa2 = new Pa();
                pa2.a = 1.0f;
                ValueAnimator valueAnimatorE = dVar.E(pa, pa2, c0793b);
                float moonTransitionY = capsuleContainer.getMoonTransitionY();
                ValueAnimator valueAnimatorB = this.f.B(new v(0.0f, 0.0f, moonTransitionY), new v(1.0f, 0.0f, moonTransitionY), new v(0.0f, 0.0f, moonTransitionY), new v(1.0f, 0.0f, moonTransitionY), this.h);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorE, valueAnimatorB);
                return animatorSet;
            default:
                Pa pa3 = new Pa();
                pa3.a = 1.0f;
                Pa pa4 = new Pa();
                pa4.a = 0.0f;
                ValueAnimator valueAnimatorE2 = dVar.E(pa3, pa4, c0793b);
                float moonTransitionY2 = capsuleContainer.getMoonTransitionY();
                ValueAnimator valueAnimatorB2 = this.f.B(new v(1.0f, 0.0f, capsuleContainer.getLeftMoon().getTranslationY()), new v(0.0f, 0.0f, moonTransitionY2), new v(1.0f, 0.0f, capsuleContainer.getRightMoon().getTranslationY()), new v(0.0f, 0.0f, moonTransitionY2), this.h);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(valueAnimatorE2, valueAnimatorB2);
                return animatorSet2;
        }
    }
}
