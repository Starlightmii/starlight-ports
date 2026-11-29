package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class G extends J {
    public final /* synthetic */ int l;
    public final boolean m;
    public final AnimatorSceneType n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Context context, int i, boolean z) {
        super(context);
        this.l = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.m = z;
                this.n = AnimatorSceneType.CARD_DISAPPEAR_WITHOUT_ANIM;
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                this.m = z;
                this.n = AnimatorSceneType.CARD_DISAPPEAR;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        switch (this.l) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
                CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.n.name(), true);
                if (cardContainer != null) {
                    List<CardView> cardViews = cardContainer.getCardViews();
                    com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardDisappearSceneBuilder", " cardList size " + cardViews.size() + " event=" + event);
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.card.animation.m(cardViews, cardContainer, this.m, 12).k();
                    hVarK.f(new E(cardContainer, 2));
                    hVar.t(hVarK);
                }
                return hVar;
            default:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.n.name(), true);
                if (this.k) {
                    if (this.m) {
                        hVar2.t(t());
                    } else {
                        hVar2.t(s());
                    }
                }
                return hVar2;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        switch (this.l) {
            case 0:
                break;
        }
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public int i() {
        switch (this.l) {
            case 1:
                return 0;
            default:
                return super.i();
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        switch (this.l) {
            case 0:
                return 2;
            default:
                return 0;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.J, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        switch (this.l) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                u(1.0f);
                v();
                super.m(seedlingContext, event, finish);
                break;
            default:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                u(0.0f);
                this.j.j(false);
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
                this.j.i(false);
                if (AbstractC0751b.a() && (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y)) {
                    Object obj = com.oplus.systemui.plugins.seedling.capsule.m.c;
                    com.oplus.systemui.plugins.seedling.capsule.m mVarY = com.heytap.log.strategy.f.y();
                    if (mVarY != null) {
                        mVarY.a(false);
                    }
                }
                super.p(seedlingContext, event, finish);
                break;
            default:
                super.p(seedlingContext, event, finish);
                break;
        }
    }
}
