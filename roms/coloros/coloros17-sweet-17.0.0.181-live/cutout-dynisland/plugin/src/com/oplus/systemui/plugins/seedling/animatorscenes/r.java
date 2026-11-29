package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;

    public /* synthetic */ r(List list, int i) {
        this.a = i;
        this.b = list;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardAppearDooAnimSceneBuilder", " onAnimationEnd card appear ");
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardAppearSceneBuilder", " onAnimationEnd card appear ");
                break;
            case 3:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LargeInstantCardToCard", " onAnimationEnd card appear", null, 8);
                break;
            case 4:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SmallInstantCardToCard", " onAnimationEnd card appear", null, 8);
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
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((CardView) it.next()).setAlpha(1.0f);
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                Iterator it2 = this.b.iterator();
                while (it2.hasNext()) {
                    ((CardView) it2.next()).f();
                }
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardAppearDooAnimSceneBuilder", " onAnimationStart card appear ");
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                Iterator it3 = this.b.iterator();
                while (it3.hasNext()) {
                    ((CardView) it3.next()).f();
                }
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardAppearSceneBuilder", " onAnimationStart card appear ");
                break;
            case 3:
                Intrinsics.checkNotNullParameter(animation, "animation");
                Iterator it4 = this.b.iterator();
                while (it4.hasNext()) {
                    ((CardView) it4.next()).f();
                }
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LargeInstantCardToCard", "onAnimationStart card appear", null, 8);
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                Iterator it5 = this.b.iterator();
                while (it5.hasNext()) {
                    ((CardView) it5.next()).f();
                }
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SmallInstantCardToCard", "onAnimationStart card appear", null, 8);
                break;
        }
    }
}
