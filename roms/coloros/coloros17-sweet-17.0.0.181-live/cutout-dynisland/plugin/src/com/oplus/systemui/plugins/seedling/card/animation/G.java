package com.oplus.systemui.plugins.seedling.card.animation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class G implements InterfaceC0750a0 {
    public final CardView b;
    public final int c;

    public G(CardView card, int i) {
        Resources resources;
        Intrinsics.checkNotNullParameter(card, "card");
        this.b = card;
        this.c = i;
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
        long j = ((long) this.c) * 33;
        long j2 = 400 - j;
        long j3 = j2 < 0 ? 0L : j2;
        long j4 = 200 - j;
        long j5 = j4 < 0 ? 0L : j4;
        float measuredWidth = cardView.getMeasuredWidth() * 0.12f;
        float measuredHeight = cardView.getMeasuredHeight() * 0.12f;
        C0794c animatorState = cardView.getAnimatorState();
        float f = animatorState != null ? animatorState.c : 0.8f;
        C0794c animatorState2 = cardView.getAnimatorState();
        float f2 = animatorState2 != null ? animatorState2.d : 0.0f;
        C0794c animatorState3 = cardView.getAnimatorState();
        if (animatorState3 != null) {
            measuredWidth = animatorState3.a;
            measuredHeight = animatorState3.b;
        }
        float f3 = measuredWidth;
        float f4 = measuredHeight;
        float scaleX = cardView.getScaleX();
        float f5 = scaleX < 0.4f ? 0.4f : scaleX;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("SingleCardAppearByInterruptScene", true);
        PathInterpolator pathInterpolator = com.oplus.systemui.plugins.seedling.util.g.b;
        long j6 = j3;
        com.heytap.log.collect.auto.d dVarT = hVar.t(new C0812b(this.b, f5, 1.03f, j3, pathInterpolator, 32));
        dVarT.R(new K(cardView, cardView.getTranslationY(), 0.0f, cardView.getTranslationX(), 0.0f, j6, com.oplus.systemui.plugins.seedling.util.g.e, 128));
        dVarT.R(new J(cardView, f3, cardView.getMeasuredWidth(), f4, cardView.getMeasuredHeight(), j6, pathInterpolator, 0, 1792));
        dVarT.R(new C0812b(this.b, f, 0.8f, j6, 48));
        Drawable foreground = cardView.getForeground();
        Intrinsics.checkNotNullExpressionValue(foreground, "getForeground(...)");
        dVarT.R(new C0812b(foreground, (cardView.getForeground().getAlpha() * 1.0f) / 255, 0.0f, j5));
        View view2 = view;
        dVarT.T(!Intrinsics.areEqual(view, cardView), new C0812b(view2, view.getAlpha(), 1.0f, j6, 0, (byte) 0));
        dVarT.T(!Intrinsics.areEqual(view2, cardView), new C0812b(view2, f2, 0.0f, j6, 1, (byte) 0));
        dVarT.P(new C(cardView, j6));
        return hVar;
    }
}
