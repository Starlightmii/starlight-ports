package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0838l;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0774m0 extends J {
    public final AnimatorSceneType l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0774m0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = AnimatorSceneType.LARGE_INSTANT_CARD_TO_CARD;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        ?? r6;
        InstantContainer instantContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.l.name(), true);
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
        View view = null;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        if (cardContainer != null) {
            List<CardView> cardViews = cardContainer.getCardViews();
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LargeInstantCardToCard", com.heytap.log.a.e(cardViews.size(), " cardList size ", " "), null, 8);
            cardContainer.setAlpha(1.0f);
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.card.animation.l(cardViews, cardContainer, null, 8).k();
            hVarK.f(new r(cardViews, 3));
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = iVar.g;
            if (eVar2 != null) {
                instantContainer = eVar2.getInstantContainer();
            } else {
                r6 = 0;
            }
            if (r6 != 0) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = r6;
                ?? instantView = r6.getInstantView();
                if (instantView != 0) {
                    r6 = instantContainer;
                    objectRef.element = instantView;
                }
                r6 = instantContainer;
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = new com.oplus.systemui.plugins.seedling.card.animation.A((InstantContainer) r6, false, view, 12).k();
                hVarK2.f(new C0772l0(r6, objectRef));
                hVar.t(hVarK2).R(hVarK);
            }
        }
        r6 = instantContainer;
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int j() {
        return 2;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 6;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final long l() {
        return 300L;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.J, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.card.window.f fVar = this.j.h;
        if (fVar != null) {
            if (!r(seedlingContext.g)) {
                InstantContainer instantContainer = fVar.r;
                instantContainer.o();
                instantContainer.l = null;
                fVar.j();
            }
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeInstantCardToCard", "onAfterAnimation, remove view. ");
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.card.window.i iVar;
        com.oplus.systemui.plugins.seedling.card.window.d dVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if ((!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) && !(event instanceof C0838l)) || (dVar = (iVar = this.j).l) == null) {
            super.p(seedlingContext, event, finish);
            return;
        }
        dVar.m();
        iVar.c();
        dVar.j(new C0755d((v0) finish, 18));
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final boolean r(C0822a c0822a) {
        return AbstractC0751b.a() && (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y);
    }
}
