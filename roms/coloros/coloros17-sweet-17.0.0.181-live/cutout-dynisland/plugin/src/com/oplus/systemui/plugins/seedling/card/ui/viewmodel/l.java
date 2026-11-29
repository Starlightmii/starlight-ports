package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;

/* JADX INFO: loaded from: classes.dex */
public final class l implements com.oplus.systemui.plugins.seedling.util.i {
    public final /* synthetic */ o a;

    public void a(boolean z) {
        o oVar = this.a;
        boolean z2 = oVar.j;
        boolean z3 = oVar.y;
        StringBuilder sbN = AbstractC0517rj.n("onDoListApply ", z2, ", ", z, ", ");
        sbN.append(z3);
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardRootViewModel", sbN.toString());
        oVar.i = false;
        if (!oVar.y && oVar.j) {
            o.j(oVar, null, z, 1);
        }
    }

    public void b() {
        o oVar = this.a;
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardRootViewModel", "onStopListApply " + oVar.j + ", " + oVar.y);
        oVar.i = true;
    }
}
