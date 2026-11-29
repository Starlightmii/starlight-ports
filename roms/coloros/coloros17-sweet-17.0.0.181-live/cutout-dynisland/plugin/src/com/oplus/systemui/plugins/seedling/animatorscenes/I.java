package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class I extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ CardView b;

    public /* synthetic */ I(CardView cardView, int i) {
        this.a = i;
        this.b = cardView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.g();
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.g();
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setAlpha(0.0f);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.g();
                break;
            case 4:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setAlpha(0.0f);
                break;
            case 5:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setAlpha(0.0f);
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                CardView cardView = this.b;
                cardView.e = null;
                cardView.m();
                com.oplus.systemui.plugins.common.util.k.c(cardView, null, 0.0f, com.oplus.systemui.plugins.seedling.util.c.f(), 12);
                break;
        }
    }
}
