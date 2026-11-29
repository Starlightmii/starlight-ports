package com.oplus.systemui.plugins.seedling.card.animation;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class E implements InterfaceC0750a0 {
    public final InstantContainer b;
    public final com.oplus.systemui.plugins.seedling.card.ui.model.n c;
    public final View d;
    public final int e;
    public final long f;

    public /* synthetic */ E(InstantContainer instantContainer, com.oplus.systemui.plugins.seedling.card.ui.model.n nVar, View view, int i) {
        this(instantContainer, nVar, view, 2, 0L);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        View view;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "ShapeAppearAnimatorScene", "begin create scene");
        long j = this.e == 2 ? 350L : 250L;
        com.heytap.log.collect.auto.d dVarT = hVar.t(new D(this.b, this.c, j, this.e, this.f));
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = this.c;
        View view2 = this.d;
        if (view2 == null) {
            view = nVar != null ? nVar.c : null;
        } else {
            view = view2;
        }
        View viewL = view != null ? com.heytap.log.strategy.f.l(view) : null;
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "ShapeAppearAnimatorScene", "build scene with " + viewL + " from " + view2 + " " + (nVar != null ? nVar.c : null));
        if (viewL != null) {
            Context context = viewL.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dVarT.S(new C0812b(viewL, com.oplus.systemui.plugins.seedling.util.c.a(context, 12.0f), 0.0f, j, 1, (byte) 0), this.f);
        }
        return hVar;
    }

    public E(InstantContainer instantContainer, com.oplus.systemui.plugins.seedling.card.ui.model.n nVar, View view, int i, long j) {
        this.b = instantContainer;
        this.c = nVar;
        this.d = view;
        this.e = i;
        this.f = j;
    }
}
