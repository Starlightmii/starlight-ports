package com.oplus.systemui.plugins.seedling.card.animation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class H implements InterfaceC0750a0 {
    public final CardView b;
    public final int c;
    public final String d;
    public final C0819i e;

    public H(CardView card, int i, String cardSceneName, C0819i c0819i) {
        Resources resources;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(cardSceneName, "cardSceneName");
        this.b = card;
        this.c = i;
        this.d = cardSceneName;
        this.e = c0819i;
        Context context = card.getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return;
        }
        resources.getDimensionPixelSize(CapsuleCardUtil$RoundCornerSize.FLUID_CLOUD.a());
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        CardView cardView = this.b;
        View contentView = cardView.getContentView();
        View view = contentView != null ? contentView : cardView;
        if (cardView.getForeground() == null) {
            ColorDrawable colorDrawable = new ColorDrawable();
            colorDrawable.setColor(-16777216);
            cardView.setForeground(colorDrawable);
        }
        cardView.getForeground().setAlpha(255);
        ViewParent parent = cardView.getParent().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.card.ui.view.CardContainerRoot");
        float cardStartLocation = ((com.oplus.systemui.plugins.seedling.card.ui.view.e) parent).getCardStartLocation() - this.c;
        Context context = cardView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fA = com.oplus.systemui.plugins.seedling.util.c.a(context, 12.0f);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.d, true);
        C0819i c0819i = this.e;
        com.heytap.log.collect.auto.d dVarT = hVar.t(new C0812b(this.b, 0.4f, 1.03f, c0819i != null ? 240L : 300L, (PathInterpolator) null, 48));
        dVarT.R(new K(this.b, cardStartLocation, 0.0f, 0.0f, 0.0f, c0819i != null ? 240L : 300L, null, 192));
        Drawable foreground = cardView.getForeground();
        Intrinsics.checkNotNullExpressionValue(foreground, "getForeground(...)");
        dVarT.S(new C0812b(foreground, 1.0f, 0.0f, c0819i != null ? 140L : 200L), 100L);
        dVarT.T(!Intrinsics.areEqual(view, cardView), new C0812b(view, 0.0f, 1.0f, c0819i != null ? 240L : 300L, 0, (byte) 0));
        dVarT.R(new J(this.b, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 0, 1918));
        dVarT.R(new C0812b(this.b, 0.0f, 0.0f, 0L, 62));
        dVarT.T(!Intrinsics.areEqual(view, cardView), new C0812b(view, fA, 0.0f, c0819i != null ? 240L : 300L, 1, (byte) 0));
        dVarT.P(new C(cardView, c0819i != null ? 240L : 300L));
        return hVar;
    }
}
