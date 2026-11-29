package com.oplus.systemui.plugins.seedling.card.animation;

import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m implements InterfaceC0750a0 {
    public final List b;
    public final CardContainer c;
    public final boolean d;
    public final boolean e;
    public final String f;

    public /* synthetic */ m(List list, CardContainer cardContainer, boolean z, int i) {
        this(list, cardContainer, (i & 8) == 0, (i & 16) != 0 ? false : z);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        List<CardView> listM0 = this.b;
        if (listM0.isEmpty()) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.f, false);
        ArrayList arrayList = new ArrayList();
        CardContainer cardContainer = this.c;
        boolean z = this.d;
        List<Integer> itemViewsCenter = cardContainer.getItemViewsCenter();
        if (z) {
            itemViewsCenter = L6.m0(itemViewsCenter);
        }
        if (z) {
            listM0 = L6.m0(listM0);
        }
        int i = 0;
        for (CardView cardView : listM0) {
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new I(cardView, i, itemViewsCenter.get(i).intValue(), this.d, this.e).k();
            hVarK.f(new com.oplus.systemui.plugins.seedling.animatorscenes.I(cardView, 4));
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
                dVarT.S((com.oplus.systemui.plugins.seedling.engine.animatorengine.k) obj2, z ? 0L : 33 * ((long) i2));
            }
        }
        return hVar;
    }

    public m(List cardList, CardContainer cardContainer, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        Intrinsics.checkNotNullParameter(cardContainer, "cardContainer");
        this.b = cardList;
        this.c = cardContainer;
        this.d = z;
        this.e = z2;
        this.f = "card_disappear";
    }
}
