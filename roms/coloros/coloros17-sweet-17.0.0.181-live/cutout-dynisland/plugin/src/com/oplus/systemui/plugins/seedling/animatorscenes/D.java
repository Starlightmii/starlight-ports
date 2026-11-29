package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends J {
    public final /* synthetic */ int l;
    public final AnimatorSceneType m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(Context context, int i) {
        super(context);
        this.l = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.m = AnimatorSceneType.CARD_DISAPPEAR_DOO_ANIM;
                break;
            case 2:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.m = AnimatorSceneType.NONE;
                break;
            case 3:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.m = AnimatorSceneType.CARD_TO_START_WITHOUT_ANIM;
                break;
            case 4:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.m = AnimatorSceneType.SMALL_DISAPPEAR_CARD_EXPAND_FADEOUT_BY_INTERRUPT;
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                this.m = AnimatorSceneType.CARD_APPEAR_WITHOUT_ANIM;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        switch (this.l) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                AnimatorSceneType animatorSceneType = this.m;
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType.name(), true);
                if (this.k) {
                    com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
                    CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType.name(), true);
                    ArrayList arrayList = new ArrayList();
                    if (cardContainer != null) {
                        for (CardView cardView : cardContainer.getCardViews()) {
                            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarW = J.w(cardView, cardView.getAlpha(), 1.0f);
                            hVarW.f(new I(cardView, 0));
                            arrayList.add(hVarW);
                        }
                    }
                    hVar2.v(arrayList);
                    hVar.t(hVar2);
                }
                return hVar;
            case 1:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = this.j.g;
                CardContainer cardContainer2 = eVar2 != null ? eVar2.getCardContainer() : null;
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar3 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.m.name(), true);
                if (cardContainer2 != null) {
                    List<CardView> cardViews = cardContainer2.getCardViews();
                    com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardDisappearDooAnimSceneBuilder", " cardList size " + cardViews.size() + " ");
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.card.animation.m((List) cardViews, cardContainer2, false, 28).k();
                    hVarK.f(new E(cardContainer2, 1));
                    hVar3.t(hVarK);
                }
                return hVar3;
            case 2:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.m.name(), true);
            case 3:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar4 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.m.name(), true);
                if (this.k) {
                    hVar4.t(s());
                }
                return hVar4;
            default:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                StringBuilder sb = new StringBuilder("createAnimationScene, animatorSceneType ");
                AnimatorSceneType animatorSceneType2 = this.m;
                sb.append(animatorSceneType2);
                sb.append(".");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallDisappearCardExpandFadeOutByInterruptSceneBuilder", sb.toString());
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar5 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType2.name(), true);
                if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) {
                    com.oplus.systemui.plugins.seedling.card.ui.view.e eVar3 = this.j.g;
                    CardContainer cardContainer3 = eVar3 != null ? eVar3.getCardContainer() : null;
                    if (cardContainer3 != null && cardContainer3.isAttachedToWindow()) {
                        hVar5.t(t());
                    }
                }
                return hVar5;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        switch (this.l) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public int i() {
        switch (this.l) {
            case 0:
                return 0;
            case 3:
                return 0;
            default:
                return super.i();
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        switch (this.l) {
            case 0:
                return 0;
            case 1:
                return 2;
            case 2:
                return 0;
            case 3:
                return 0;
            default:
                return 6;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.J, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        switch (this.l) {
            case 1:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
                CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
                if (cardContainer != null) {
                    cardContainer.setEnableDispatchEvent(true);
                }
                u(1.0f);
                if (cardContainer != null) {
                    cardContainer.setOverScrollEnable(true);
                }
                com.oplus.systemui.plugins.seedling.card.window.d dVar = iVar.l;
                if (dVar != null) {
                    dVar.l();
                }
                iVar.j(false);
                super.m(seedlingContext, event, finish);
                break;
            case 2:
            default:
                super.m(seedlingContext, event, finish);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                u(1.0f);
                com.oplus.systemui.plugins.seedling.card.window.i iVar2 = this.j;
                com.oplus.systemui.plugins.seedling.card.window.d dVar2 = iVar2.l;
                if (dVar2 != null) {
                    dVar2.l();
                }
                iVar2.e();
                super.m(seedlingContext, event, finish);
                break;
            case 4:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.window.i iVar3 = this.j;
                com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar3.h;
                if (fVar != null) {
                    fVar.r.o();
                    fVar.j();
                }
                u(0.0f);
                iVar3.j(false);
                super.m(seedlingContext, event, finish);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        switch (this.l) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
                CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
                if (cardContainer != null) {
                    cardContainer.setAlpha(1.0f);
                }
                iVar.j(true);
                if (!this.k && cardContainer != null) {
                    for (CardView cardView : cardContainer.getCardViews()) {
                        cardView.setAlpha(1.0f);
                        cardView.g();
                    }
                }
                super.p(seedlingContext, event, finish);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = this.j.g;
                CardContainer cardContainer2 = eVar2 != null ? eVar2.getCardContainer() : null;
                if (cardContainer2 != null) {
                    cardContainer2.setEnableDispatchEvent(false);
                }
                super.p(seedlingContext, event, finish);
                break;
            default:
                super.p(seedlingContext, event, finish);
                break;
        }
    }
}
