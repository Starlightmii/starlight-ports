package com.oplus.systemui.plugins.seedling.card.animation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements com.oplus.systemui.plugins.seedling.common.transition.e {
    public final Context a;
    public final View b;
    public final ViewGroup c;

    public y(Context pluginContext, View applierView) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(applierView, "applierView");
        this.a = pluginContext;
        this.b = applierView;
        View rootView = applierView.getRootView();
        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        this.c = (ViewGroup) rootView;
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final void a() {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardTransitionAnimatorController", "onTransitionAnimationCancelled: ", null, 8);
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final void b() {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardTransitionAnimatorController", "onTransitionAnimationEnd: ", null, 8);
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final void c() {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardTransitionAnimatorController", "onTransitionAnimationStart: ", null, 8);
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final com.oplus.systemui.plugins.seedling.common.transition.t d() {
        int i;
        CardView cardView;
        C0794c animatorState;
        Resources resources = this.a.getResources();
        float dimensionPixelSize = resources != null ? resources.getDimensionPixelSize(R.dimen.capsule_card_corner_radius) : 60.0f;
        com.oplus.systemui.plugins.seedling.common.transition.t tVar = new com.oplus.systemui.plugins.seedling.common.transition.t(0, 0, 0, 0, dimensionPixelSize, dimensionPixelSize, 207);
        int[] iArr = new int[2];
        View view = this.b;
        view.getLocationOnScreen(iArr);
        int measuredHeight = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        Insets NONE = Insets.NONE;
        Intrinsics.checkNotNullExpressionValue(NONE, "NONE");
        if (!(view instanceof CardView) || (animatorState = (cardView = (CardView) view).getAnimatorState()) == null) {
            i = 0;
        } else {
            float f = 2;
            int measuredWidth = (int) ((cardView.getMeasuredWidth() - animatorState.a) / f);
            measuredHeight = (int) ((cardView.getMeasuredHeight() - animatorState.b) / f);
            i = measuredWidth;
        }
        tVar.a = NONE.top + i3 + measuredHeight;
        tVar.b = ((AbstractC0594uc.z(view.getScaleY() * view.getHeight()) + i3) - NONE.bottom) - measuredHeight;
        tVar.c = NONE.left + i2 + i;
        tVar.d = ((AbstractC0594uc.z(view.getScaleX() * view.getWidth()) + i2) - NONE.right) - i;
        return tVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final ViewGroup e() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final void f(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardTransitionAnimatorController", "onIntentStarted: ", null, 8);
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final void g(com.oplus.systemui.plugins.seedling.common.transition.t state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.e
    public final boolean h() {
        return false;
    }
}
