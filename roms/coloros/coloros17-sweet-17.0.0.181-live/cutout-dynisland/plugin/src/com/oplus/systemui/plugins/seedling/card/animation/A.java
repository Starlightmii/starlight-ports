package com.oplus.systemui.plugins.seedling.card.animation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class A implements InterfaceC0750a0 {
    public final InstantContainer b;
    public final boolean c;
    public final View d;
    public final boolean e;

    public A(InstantContainer card, boolean z, View view, boolean z2) {
        Resources resources;
        Intrinsics.checkNotNullParameter(card, "card");
        this.b = card;
        this.c = z;
        this.d = view;
        this.e = z2;
        Context context = card.getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return;
        }
        resources.getDimensionPixelSize(CapsuleCardUtil$RoundCornerSize.FLUID_CLOUD.a());
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        View instantView;
        float cardStartLocation;
        float measuredWidth;
        float measuredHeight;
        int alpha;
        int i;
        float f;
        C0794c animatorState;
        Drawable background;
        boolean z = this.c;
        InstantContainer instantContainer = this.b;
        View view = ((!z || (instantView = this.d) == null) && (instantView = instantContainer.getInstantView()) == null) ? instantContainer : instantView;
        ViewParent parent = instantContainer.getParent();
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = parent instanceof com.oplus.systemui.plugins.seedling.card.ui.view.e ? (com.oplus.systemui.plugins.seedling.card.ui.view.e) parent : null;
        if (eVar != null) {
            cardStartLocation = eVar.getCardStartLocation() - ((view.getMeasuredHeight() / 2) + view.getTop());
            if (view.getForeground() == null) {
                ColorDrawable colorDrawable = new ColorDrawable();
                colorDrawable.setColor(-16777216);
                colorDrawable.setAlpha(0);
                view.setForeground(colorDrawable);
            }
        } else {
            cardStartLocation = 0.0f;
        }
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "InstantCardDisappearScene", "buildScene endTransY. " + cardStartLocation + ", InstantContainer: " + instantContainer + ", contentView: " + view + ".");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(false);
        boolean z2 = this.e;
        float scaleX = z2 ? view.getScaleX() : 1.0f;
        long j = z2 ? 200L : 400L;
        PathInterpolator pathInterpolator = com.oplus.systemui.plugins.seedling.util.g.b;
        com.heytap.log.collect.auto.d dVarT = hVar.t(new C0812b(view, scaleX, 0.4f, j, pathInterpolator, 32));
        dVarT.R(new K(view, z2 ? view.getTranslationY() : 0.0f, cardStartLocation, z2 ? view.getTranslationX() : 0.0f, 0.0f, z2 ? 200L : 400L, com.oplus.systemui.plugins.seedling.util.g.e, 128));
        if (z2) {
            C0794c animatorState2 = instantContainer.getAnimatorState();
            measuredWidth = animatorState2 != null ? animatorState2.a : 0.0f;
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        float measuredWidth2 = view.getMeasuredWidth() * 0.12f;
        if (z2) {
            C0794c animatorState3 = instantContainer.getAnimatorState();
            measuredHeight = animatorState3 != null ? animatorState3.b : 0.0f;
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        float measuredWidth3 = view.getMeasuredWidth() * 0.12f;
        float f2 = measuredHeight;
        long j2 = z2 ? 200L : 400L;
        if (!z2 || (background = view.getBackground()) == null) {
            alpha = 255;
            i = 255;
        } else {
            alpha = background.getAlpha();
            i = 255;
        }
        int i2 = i;
        dVarT.R(new J(view, measuredWidth, measuredWidth2, f2, measuredWidth3, j2, pathInterpolator, alpha, 1024));
        if (z2) {
            C0794c animatorState4 = instantContainer.getAnimatorState();
            f = animatorState4 != null ? animatorState4.c : 0.0f;
        } else {
            f = 0.8f;
        }
        dVarT.R(new C0812b(view, f, 0.0f, z2 ? 200L : 400L, 48));
        Drawable foreground = view.getForeground();
        Intrinsics.checkNotNullExpressionValue(foreground, "getForeground(...)");
        dVarT.R(new C0812b(foreground, z2 ? (view.getForeground().getAlpha() * 1.0f) / i2 : 0.0f, 1.0f, 200L));
        View viewL = com.heytap.log.strategy.f.l(view);
        if (viewL != null) {
            Context context = viewL.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dVarT.R(new C0812b(viewL, (!z2 || (animatorState = instantContainer.getAnimatorState()) == null) ? 0.0f : animatorState.d, com.oplus.systemui.plugins.seedling.util.c.a(context, 12.0f), z2 ? 200L : 400L, 1, (byte) 0));
        }
        return hVar;
    }

    public /* synthetic */ A(InstantContainer instantContainer, boolean z, View view, int i) {
        this(instantContainer, z, (i & 4) != 0 ? instantContainer.getInstantView() : view, (i & 8) == 0);
    }
}
