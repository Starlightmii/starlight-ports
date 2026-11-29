package com.oplus.systemui.plugins.seedling.card.animation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class B implements InterfaceC0750a0 {
    public final InstantContainer b;

    public B(InstantContainer card) {
        Resources resources;
        card.getInstantView();
        Intrinsics.checkNotNullParameter(card, "card");
        this.b = card;
        Context context = card.getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return;
        }
        resources.getDimensionPixelSize(CapsuleCardUtil$RoundCornerSize.FLUID_CLOUD.a());
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        InstantContainer instantContainer = this.b;
        View instantView = instantContainer.getInstantView();
        View view = instantView != null ? instantView : instantContainer;
        if (view.getForeground() == null) {
            ColorDrawable colorDrawable = new ColorDrawable();
            colorDrawable.setColor(-16777216);
            view.setForeground(colorDrawable);
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(false);
        hVar.f(new X(9, this));
        com.heytap.log.collect.auto.d dVarT = hVar.t(new C0812b(view, view.getScaleX(), 1.0f, 200L, (PathInterpolator) null, 48));
        dVarT.R(new K(view, view.getTranslationY(), 0.0f, view.getTranslationX(), 0.0f, 200L, null, 192));
        Drawable foreground = view.getForeground();
        Intrinsics.checkNotNullExpressionValue(foreground, "getForeground(...)");
        dVarT.R(new C0812b(foreground, (view.getForeground().getAlpha() * 1.0f) / 255, 0.0f, 200L));
        C0794c animatorState = instantContainer.getAnimatorState();
        float f = animatorState != null ? animatorState.a : 0.0f;
        C0794c animatorState2 = instantContainer.getAnimatorState();
        float f2 = animatorState2 != null ? animatorState2.b : 0.0f;
        Drawable background = view.getBackground();
        dVarT.R(new J(view, f, 0.0f, f2, 0.0f, 200L, null, background != null ? background.getAlpha() : 0, 1108));
        C0794c animatorState3 = instantContainer.getAnimatorState();
        dVarT.R(new C0812b(view, animatorState3 != null ? animatorState3.c : 0.0f, 0.0f, 200L, 52));
        dVarT.R(new C0812b(instantContainer, instantContainer.getAlpha(), 0.0f, 200L, 0, (byte) 0));
        View viewL = com.heytap.log.strategy.f.l(view);
        if (viewL != null) {
            C0794c animatorState4 = instantContainer.getAnimatorState();
            dVarT.R(new C0812b(viewL, animatorState4 != null ? animatorState4.d : 0.0f, 0.0f, 200L, 1, (byte) 0));
        }
        return hVar;
    }
}
