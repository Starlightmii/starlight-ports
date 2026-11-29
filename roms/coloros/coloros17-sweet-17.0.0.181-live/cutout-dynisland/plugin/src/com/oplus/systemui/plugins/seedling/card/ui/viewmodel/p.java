package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import android.app.PendingIntent;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p implements com.oplus.systemui.plugins.seedling.base.a, com.oplus.systemui.plugins.seedling.card.data.model.b {
    public final /* synthetic */ s a;

    public /* synthetic */ p(s sVar) {
        this.a = sVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.a
    public void a(Object obj) {
        com.oplus.systemui.plugins.seedling.card.data.model.a item = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "onFailed, key: " + item.a, null, 8);
    }

    @Override // com.oplus.systemui.plugins.seedling.card.data.model.b
    public boolean b(String key, View view, List intentList, boolean z, boolean z2, PendingIntent pendingIntent, Bundle bundle) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        int iM = com.heytap.log.core.bean.b.m(intentList, pendingIntent, bundle);
        s sVar = this.a;
        ArrayList arrayList = sVar.d;
        int size = arrayList.size();
        int i = 0;
        do {
            obj = null;
            if (i >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i);
            i++;
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).a, key));
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj2;
        sVar.r(3, key, com.heytap.log.core.bean.b.e(iM, key, aVar != null ? aVar.G : null, aVar != null ? Integer.valueOf(aVar.C) : null));
        ArrayList arrayList2 = sVar.d;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            if (Intrinsics.areEqual(key, ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj3).a)) {
                obj = obj3;
                break;
            }
        }
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
        if (aVar2 != null) {
            return this.a.c(aVar2, view, intentList, z, z2, pendingIntent, bundle);
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.card.data.model.b
    public boolean c(String key, View view, List intentList, boolean z, boolean z2, PendingIntent pendingIntent, Bundle bundle) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        ArrayList arrayList = this.a.d;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!Intrinsics.areEqual(key, ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).a));
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
        if (aVar != null) {
            return this.a.c(aVar, view, intentList, z, z2, pendingIntent, bundle);
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.a
    public void d(Object obj) {
        com.oplus.systemui.plugins.seedling.card.data.model.a item = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "onSuccess, key: " + item.a, null, 8);
        s sVar = this.a;
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_DATA_INSTANT", s.i(sVar, item, 5, false, 8), new c(2, sVar, item)));
    }
}
