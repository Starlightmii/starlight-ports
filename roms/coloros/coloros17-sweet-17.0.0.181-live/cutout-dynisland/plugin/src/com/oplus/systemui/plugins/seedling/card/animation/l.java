package com.oplus.systemui.plugins.seedling.card.animation;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l implements InterfaceC0750a0 {
    public final List b;
    public final CardContainer c;
    public final boolean d;
    public final C0819i e;

    public l(List cardList, CardContainer cardContainer, C0819i c0819i, int i) {
        c0819i = (i & 8) != 0 ? null : c0819i;
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        Intrinsics.checkNotNullParameter(cardContainer, "cardContainer");
        this.b = cardList;
        this.c = cardContainer;
        this.d = true;
        this.e = c0819i;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        List list = this.b;
        if (list.isEmpty()) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("card_appear", this.d);
        ArrayList arrayList = new ArrayList();
        List listM0 = L6.m0(this.c.getItemViewsCenter());
        int i = 0;
        for (CardView cardView : L6.m0(list)) {
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new H(cardView, ((Number) listM0.get(i)).intValue(), AbstractC0517rj.h(i, "cardScene"), this.e).k();
            hVarK.f(new com.oplus.systemui.plugins.seedling.animatorscenes.I(cardView, 3));
            arrayList.add(hVarK);
            i++;
        }
        Object obj = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        com.heytap.log.collect.auto.d dVarT = hVar.t((com.oplus.systemui.plugins.seedling.engine.animatorengine.k) obj);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                Object obj2 = arrayList.get(i2);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                dVarT.S((com.oplus.systemui.plugins.seedling.engine.animatorengine.k) obj2, ((long) i2) * 33);
            }
        }
        return hVar;
    }
}
