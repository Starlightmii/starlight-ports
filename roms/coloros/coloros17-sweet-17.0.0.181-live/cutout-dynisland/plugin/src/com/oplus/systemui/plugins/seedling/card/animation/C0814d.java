package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.livealert.lib.ViewStatus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.card.animation.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0814d extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0817g b;

    public /* synthetic */ C0814d(C0817g c0817g, int i) {
        this.a = i;
        this.b = c0817g;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "BlankShapeAppearAnimatorScene", "onAnimationStart");
                this.b.b.setAlpha(1.0f);
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "BlankShapeAppearAnimatorScene", "onAnimationStart: notifiCardDisplayAnimationStart");
                C0817g c0817g = this.b;
                c0817g.b.setAlpha(1.0f);
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = c0817g.c;
                nVar.e.f(nVar.c, ViewStatus.c);
                break;
        }
    }
}
