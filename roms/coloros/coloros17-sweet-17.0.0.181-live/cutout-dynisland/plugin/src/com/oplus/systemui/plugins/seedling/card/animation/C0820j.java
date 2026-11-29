package com.oplus.systemui.plugins.seedling.card.animation;

import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.card.animation.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0820j implements InterfaceC0750a0 {
    public final List b;
    public final CardContainer c;

    public C0820j(List cardList, CardContainer cardContainer) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        Intrinsics.checkNotNullParameter(cardContainer, "cardContainer");
        this.b = cardList;
        this.c = cardContainer;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        List list = this.b;
        if (list.isEmpty()) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("card_appear_by_interrupt", true);
        ArrayList arrayList = new ArrayList();
        List listM0 = L6.m0(this.c.getItemViewsCenter());
        List<CardView> listM1 = L6.m0(list);
        int i = 0;
        int i2 = 0;
        for (CardView cardView : listM1) {
            ((Number) listM0.get(i2)).intValue();
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new G(cardView, i2).k();
            hVarK.f(new com.oplus.systemui.plugins.seedling.animatorscenes.I(cardView, 1));
            arrayList.add(hVarK);
            i2++;
        }
        int i3 = 0;
        int i4 = 0;
        for (Object obj : listM1) {
            int i5 = i3 + 1;
            if (i3 < 0) {
                H6.V();
                throw null;
            }
            if (((CardView) obj).getAlpha() == 0.0f) {
                i4 = i3;
            }
            i3 = i5;
        }
        Object obj2 = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        com.heytap.log.collect.auto.d dVarT = hVar.t((com.oplus.systemui.plugins.seedling.engine.animatorengine.k) obj2);
        int size = arrayList.size();
        while (i < size) {
            long j = i < i4 ? 0L : ((long) ((i - i4) + 1)) * 33;
            Object obj3 = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
            dVarT.S((com.oplus.systemui.plugins.seedling.engine.animatorengine.k) obj3, j);
            i++;
        }
        return hVar;
    }
}
