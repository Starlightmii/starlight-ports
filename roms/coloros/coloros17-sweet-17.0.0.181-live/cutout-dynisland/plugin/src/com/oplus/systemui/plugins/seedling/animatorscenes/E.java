package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class E extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ CardContainer b;

    public /* synthetic */ E(CardContainer cardContainer, int i) {
        this.a = i;
        this.b = cardContainer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardDisappearDooAnimSceneBuilder", " onAnimationEnd ");
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardDisappearSceneBuilder", " onAnimationEnd ");
                break;
            case 3:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToAppSceneBuilder", " onAnimationEnd ");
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
                this.b.setOverScrollEnable(false);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setOverScrollEnable(false);
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardDisappearDooAnimSceneBuilder", " onAnimationEnd ");
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setOverScrollEnable(false);
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardDisappearSceneBuilder", " onAnimationEnd ");
                break;
            case 3:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setOverScrollEnable(false);
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToAppSceneBuilder", " onAnimationStart ");
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setOverScrollEnable(false);
                break;
        }
    }
}
