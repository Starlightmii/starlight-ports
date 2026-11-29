package com.oplus.systemui.plugins.seedling.card.animation;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.card.animation.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0817g implements InterfaceC0750a0 {
    public final InstantContainer b;
    public final com.oplus.systemui.plugins.seedling.card.ui.model.n c;
    public final View d;

    public C0817g(InstantContainer instantContainer, com.oplus.systemui.plugins.seedling.card.ui.model.n uiState, View instantView) {
        Intrinsics.checkNotNullParameter(instantContainer, "instantContainer");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(instantView, "instantView");
        this.b = instantContainer;
        this.c = uiState;
        this.d = instantView;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.k c0816f;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("BlankShapeAppearAnimatorScene", true);
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = this.c;
        if (nVar.c == null) {
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "BlankShapeAppearAnimatorScene", "smallCard is null!", 8);
            return hVar;
        }
        Ref.LongRef longRef = new Ref.LongRef();
        com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = nVar.e;
        View view = nVar.c;
        Intrinsics.checkNotNullParameter(view, "view");
        com.oplus.systemui.plugins.livealert.lib.h hVarF = dVar.a.F(view);
        Animator animatorJ = hVarF instanceof com.oplus.systemui.plugins.livealert.lib.f ? ((com.oplus.systemui.plugins.livealert.lib.f) hVarF).j("getAnimatorFromWhite") : null;
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "BlankShapeAppearAnimatorScene", "buildScene: appearFromWhiteAnimator=" + animatorJ);
        if (animatorJ != null) {
            animatorJ.addListener(new C0814d(this, 0));
            longRef.element = 250L;
            c0816f = new C0815e(animatorJ, 0);
        } else {
            longRef.element = 350L;
            c0816f = new C0816f(longRef, this);
        }
        com.heytap.log.collect.auto.d dVarT = hVar.t(c0816f);
        View viewL = com.heytap.log.strategy.f.l(this.d);
        if (viewL != null) {
            Context context = viewL.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dVarT.R(new C0812b(viewL, com.oplus.systemui.plugins.seedling.util.c.a(context, 12.0f), 0.0f, longRef.element, 1, (byte) 0));
        }
        return hVar;
    }
}
