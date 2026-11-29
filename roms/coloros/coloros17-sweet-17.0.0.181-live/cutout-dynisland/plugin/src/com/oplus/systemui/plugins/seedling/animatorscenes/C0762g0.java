package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0762g0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ InstantContainer b;

    public /* synthetic */ C0762g0(InstantContainer instantContainer, int i) {
        this.a = i;
        this.b = instantContainer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.g();
                break;
            default:
                super.onAnimationEnd(animation);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        switch (this.a) {
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                InstantContainer instantContainer = this.b;
                if (instantContainer != null) {
                    instantContainer.setAlpha(1.0f);
                }
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setAlpha(1.0f);
                break;
            default:
                super.onAnimationStart(animation);
                break;
        }
    }
}
