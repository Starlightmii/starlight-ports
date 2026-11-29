package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0760f0 extends J {
    public final boolean l;
    public final boolean m;
    public final AnimatorSceneType n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0760f0(Context context, int i) {
        super(context);
        boolean z = (i & 2) == 0;
        boolean z2 = (i & 4) == 0;
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = z;
        this.m = z2;
        this.n = AnimatorSceneType.LARGE_INSTANT_CARD_CARD_DISAPPEAR_BY_INTERRUPT;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.oplus.systemui.plugins.seedling.engine.animatorengine.k] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.oplus.systemui.plugins.seedling.engine.animatorengine.h] */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        ?? sb = new StringBuilder("createAnimationScene, animatorSceneType ");
        AnimatorSceneType animatorSceneType = this.n;
        sb.append(animatorSceneType);
        sb.append(".");
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeInstantCardCardDisappearByInterruptSceneBuilder", sb.toString());
        boolean z = true;
        ?? hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType.name(), true);
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) {
            com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
            ?? r2 = 0;
            hVarK = null;
            hVarK = null;
            hVarK = null;
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = null;
            InstantContainer instantContainer = eVar != null ? eVar.getInstantContainer() : null;
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = iVar.g;
            CardContainer cardContainer = eVar2 != null ? eVar2.getCardContainer() : null;
            int i = 4;
            if (this.l) {
                hVarK = (instantContainer == null || !instantContainer.isAttachedToWindow()) ? null : new com.oplus.systemui.plugins.seedling.card.animation.A(instantContainer, false, (View) r2, i).k();
                if (cardContainer != null && cardContainer.isAttachedToWindow()) {
                    hVarK2 = t();
                }
            } else {
                if (this.m) {
                    if (instantContainer == null || !instantContainer.isAttachedToWindow()) {
                        hVarK = null;
                    } else {
                        hVarK = new com.oplus.systemui.plugins.seedling.card.animation.B(instantContainer).k();
                        hVarK.f(new C0784s(1, this));
                    }
                    if (cardContainer != null && cardContainer.isAttachedToWindow()) {
                        hVarK2 = new com.oplus.systemui.plugins.seedling.card.animation.m(cardContainer.getCardViews(), cardContainer, z, i).k();
                        hVarK2.f(new E(cardContainer, 4));
                    }
                } else {
                    hVar = null;
                }
                if (r2 != 0) {
                    hVar2.t(r2).U(hVar);
                    return hVar2;
                }
                if (hVar != null) {
                    hVar2.t(hVar);
                }
            }
            hVar = hVarK2;
            r2 = hVarK;
            if (r2 != 0) {
                hVar2.t(r2).U(hVar);
                return hVar2;
            }
            if (hVar != null) {
                hVar2.t(hVar);
            }
        }
        return hVar2;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 6;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.J, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.card.window.f fVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        boolean z = this.m;
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        if (!z && (fVar = iVar.h) != null) {
            InstantContainer instantContainer = fVar.r;
            instantContainer.o();
            instantContainer.l = null;
            fVar.j();
        }
        if (this.l) {
            u(0.0f);
            iVar.j(false);
        }
        super.m(seedlingContext, event, finish);
    }
}
