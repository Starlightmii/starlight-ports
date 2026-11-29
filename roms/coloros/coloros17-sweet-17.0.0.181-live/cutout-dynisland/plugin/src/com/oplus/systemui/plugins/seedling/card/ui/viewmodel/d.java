package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import android.app.PendingIntent;
import android.os.Bundle;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.oplus.systemui.plugins.seedling.base.a, com.oplus.systemui.plugins.seedling.card.data.model.b {
    public final /* synthetic */ h a;

    public /* synthetic */ d(h hVar) {
        this.a = hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.a
    public void a(Object obj) {
        com.oplus.systemui.plugins.seedling.card.ui.model.o item = (com.oplus.systemui.plugins.seedling.card.ui.model.o) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", com.heytap.log.a.j(new StringBuilder("onFailed:"), item.a, " "), null, 8);
        h hVar = this.a;
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CARD_CLICK", h.j(hVar, false, item, 6), hVar.n));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Iterable, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.seedling.card.data.model.b
    public boolean b(String key, View view, List intentList, boolean z, boolean z2, PendingIntent pendingIntent, Bundle bundle) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        h hVar = this.a;
        Iterator it = hVar.f.a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(key, ((com.oplus.systemui.plugins.seedling.card.ui.model.o) next).a));
        com.oplus.systemui.plugins.seedling.card.ui.model.o oVar = (com.oplus.systemui.plugins.seedling.card.ui.model.o) next;
        int iM = com.heytap.log.core.bean.b.m(intentList, pendingIntent, bundle);
        Iterator it2 = hVar.e.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) next2).a, key));
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) next2;
        hVar.q(3, key, com.heytap.log.core.bean.b.e(iM, key, aVar != null ? aVar.G : null, aVar != null ? Integer.valueOf(aVar.C) : null));
        if (oVar != null) {
            return this.a.c(oVar, view, intentList, z, z2, pendingIntent, bundle);
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.card.data.model.b
    public boolean c(String key, View view, List intentList, boolean z, boolean z2, PendingIntent pendingIntent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.seedling.base.a
    public void d(Object obj) {
        com.oplus.systemui.plugins.seedling.card.ui.model.o item = (com.oplus.systemui.plugins.seedling.card.ui.model.o) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        StringBuilder sb = new StringBuilder("onSuccess:");
        String str = item.a;
        Object obj2 = null;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", com.heytap.log.a.j(sb, str, " "), null, 8);
        h hVar = this.a;
        for (Object obj3 : hVar.e) {
            if (Intrinsics.areEqual(str, ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj3).a)) {
                obj2 = obj3;
                break;
            }
        }
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CARD_CLICK", h.j(hVar, true, item, 6), new c(0, hVar, (com.oplus.systemui.plugins.seedling.card.data.model.a) obj2)));
    }
}
