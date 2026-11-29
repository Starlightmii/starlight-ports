package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.animation.C0812b;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class J extends C0 {
    public final Context i;
    public final com.oplus.systemui.plugins.seedling.card.window.i j;
    public final boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
        this.j = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
        this.k = com.oplus.systemui.plugins.common.util.a.a();
    }

    public static com.oplus.systemui.plugins.seedling.engine.animatorengine.h w(CardView cardView, float f, float f2) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        hVar.t(new C0812b(cardView, f, f2, 100L, 0, (byte) 0));
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.taskengine.g e(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        CardContainer cardContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
        if (eVar != null && (cardContainer = eVar.getCardContainer()) != null) {
            cardContainer.setItemAnimator(null);
            List<CardView> cardList = cardContainer.getCardViews();
            Intrinsics.checkNotNullParameter(cardList, "cardList");
            for (CardView cardView : cardList) {
                if (cardView.getAnimatorState() == null) {
                    cardView.setAnimatorState(new C0794c(cardView.getMeasuredWidth(), cardView.getMeasuredHeight()));
                }
            }
        }
        return super.e(seedlingContext, event);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        super.m(seedlingContext, event, finish);
    }

    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h s() {
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(f().name(), true);
        ArrayList arrayList = new ArrayList();
        if (cardContainer != null) {
            for (CardView cardView : cardContainer.getCardViews()) {
                arrayList.add(w(cardView, cardView.getAlpha(), 0.0f));
            }
        }
        hVar.v(arrayList);
        return hVar;
    }

    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h t() {
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        Context context = this.i;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = true;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        context.getResources().getDimensionPixelSize(CapsuleCardUtil$RoundCornerSize.FLUID_CLOUD.a());
        float fA = com.oplus.systemui.plugins.seedling.util.c.a(context, 12.0f);
        ArrayList arrayList = new ArrayList();
        if (cardContainer != null) {
            int i = 0;
            for (Object obj : L6.m0(cardContainer.getCardViews())) {
                int i2 = i + 1;
                if (i < 0) {
                    H6.V();
                    throw null;
                }
                CardView cardView = (CardView) obj;
                View contentView = cardView.getContentView();
                if (contentView == null) {
                    contentView = cardView;
                }
                if (cardView.getForeground() == null) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(-16777216);
                    cardView.setForeground(colorDrawable);
                }
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(z);
                com.heytap.log.collect.auto.d dVarT = hVar2.t(new C0812b(cardView, cardView.getAlpha(), 0.0f, H.a(i), 0, (byte) 0));
                dVarT.R(new C0812b(cardView, cardView.getScaleX(), 1.0f, H.a(i), (PathInterpolator) null, 48));
                dVarT.R(new com.oplus.systemui.plugins.seedling.card.animation.K(cardView, cardView.getTranslationY(), 0.0f, cardView.getTranslationX(), 1.0f, H.a(i), null, 192));
                C0794c animatorState = cardView.getAnimatorState();
                float measuredWidth = animatorState != null ? animatorState.a : cardView.getMeasuredWidth() * 0.12f;
                C0794c animatorState2 = cardView.getAnimatorState();
                float measuredHeight = animatorState2 != null ? animatorState2.b : cardView.getMeasuredHeight() * 0.12f;
                long jA = H.a(i);
                Drawable background = cardView.getBackground();
                dVarT.R(new com.oplus.systemui.plugins.seedling.card.animation.J(cardView, measuredWidth, 0.0f, measuredHeight, 0.0f, jA, null, background != null ? background.getAlpha() : 0, 1620));
                C0794c animatorState3 = cardView.getAnimatorState();
                dVarT.R(new C0812b(cardView, animatorState3 != null ? animatorState3.c : 0.0f, 0.0f, H.a(i), 52));
                Drawable foreground = cardView.getForeground();
                Intrinsics.checkNotNullExpressionValue(foreground, "getForeground(...)");
                dVarT.R(new C0812b(foreground, (cardView.getForeground().getAlpha() * 1.0f) / 255, 1.0f, H.a(i)));
                dVarT.T(Intrinsics.areEqual(contentView, cardView) ^ z, new C0812b(contentView, contentView.getAlpha(), 0.0f, H.a(i), 0, (byte) 0));
                boolean z2 = !Intrinsics.areEqual(contentView, cardView);
                int i3 = i;
                C0794c animatorState4 = cardView.getAnimatorState();
                dVarT.T(z2, new C0812b(contentView, animatorState4 != null ? animatorState4.d : fA, fA, H.a(i3), 1, (byte) 0));
                arrayList.add(hVar2);
                i = i2;
                z = true;
            }
        }
        hVar.v(arrayList);
        return hVar;
    }

    public final void u(float f) {
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        if (cardContainer != null) {
            cardContainer.setAlpha(1.0f);
            for (CardView cardView : cardContainer.getCardViews()) {
                cardView.k();
                cardView.setAlpha(f);
            }
        }
    }

    public final void v() {
        CardContainer cardContainer;
        CardContainer cardContainer2;
        Context context = this.i;
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).g;
        if (eVar != null && (cardContainer2 = eVar.getCardContainer()) != null) {
            cardContainer2.c(false);
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).g;
        if (eVar2 != null && (cardContainer = eVar2.getCardContainer()) != null) {
            cardContainer.a(true);
        }
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        iVar.e();
        com.oplus.systemui.plugins.seedling.card.window.d dVar = iVar.l;
        if (dVar != null) {
            dVar.l();
        }
    }
}
