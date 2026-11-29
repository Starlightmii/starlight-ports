package com.oplus.systemui.plugins.seedling.card.animation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class z implements InterfaceC0750a0 {
    public final InstantContainer b;
    public final boolean c;
    public final View d;

    public z(InstantContainer card, boolean z, View view) {
        Resources resources;
        Intrinsics.checkNotNullParameter(card, "card");
        this.b = card;
        this.c = z;
        this.d = view;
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
        boolean z = this.c;
        InstantContainer instantContainer = this.b;
        View view = ((!z || (instantView = this.d) == null) && (instantView = instantContainer.getInstantView()) == null) ? instantContainer : instantView;
        ViewParent parent = instantContainer.getParent();
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = parent instanceof com.oplus.systemui.plugins.seedling.card.ui.view.e ? (com.oplus.systemui.plugins.seedling.card.ui.view.e) parent : null;
        if (eVar != null) {
            view.setAlpha(1.0f);
            cardStartLocation = eVar.getCardStartLocation() - ((view.getMeasuredHeight() / 2) + view.getTop());
            if (view.getForeground() == null) {
                ColorDrawable colorDrawable = new ColorDrawable();
                colorDrawable.setColor(-16777216);
                view.setForeground(colorDrawable);
            }
            view.getForeground().setAlpha(255);
        } else {
            cardStartLocation = 0.0f;
        }
        com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "InstantCardAppearScene", " startTransY. " + cardStartLocation + ", contentView: " + view + ".", 8);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(false);
        hVar.f(new X(8, this));
        com.heytap.log.collect.auto.d dVarT = hVar.t(new C0812b(view, 0.4f, 1.03f, 300L, (PathInterpolator) null, 48));
        dVarT.R(new K(view, cardStartLocation, 0.0f, 0.0f, 0.0f, 300L, null, 192));
        Drawable foreground = view.getForeground();
        Intrinsics.checkNotNullExpressionValue(foreground, "getForeground(...)");
        dVarT.S(new C0812b(foreground, 1.0f, 0.0f, 200L), 100L);
        dVarT.R(new J(view, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 0, 1918));
        dVarT.R(new C0812b(view, 0.0f, 0.0f, 0L, 62));
        View viewL = com.heytap.log.strategy.f.l(view);
        if (viewL != null) {
            Context context = viewL.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dVarT.R(new C0812b(viewL, com.oplus.systemui.plugins.seedling.util.c.a(context, 12.0f), 0.0f, 300L, 1, (byte) 0));
        }
        dVarT.P(new C0812b(view, 1.03f, 1.0f, 300L, (PathInterpolator) null, 48));
        return hVar;
    }
}
