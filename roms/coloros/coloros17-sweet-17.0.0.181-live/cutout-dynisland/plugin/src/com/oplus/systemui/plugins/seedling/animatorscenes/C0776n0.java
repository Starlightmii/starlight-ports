package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0776n0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ InstantContainer b;
    public final /* synthetic */ View c;
    public final /* synthetic */ View d;

    public /* synthetic */ C0776n0(InstantContainer instantContainer, View view, View view2, int i) {
        this.a = i;
        this.b = instantContainer;
        this.c = view;
        this.d = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = this.d;
                if (view != null) {
                    view.setVisibility(4);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.d;
                if (view2 != null) {
                    view2.setVisibility(4);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setAlpha(1.0f);
                View view = this.c;
                if (view != null) {
                    view.setScaleX(0.0f);
                }
                if (view != null) {
                    view.setScaleY(0.0f);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setAlpha(1.0f);
                View view2 = this.c;
                if (view2 != null) {
                    view2.setVisibility(4);
                }
                break;
        }
    }
}
