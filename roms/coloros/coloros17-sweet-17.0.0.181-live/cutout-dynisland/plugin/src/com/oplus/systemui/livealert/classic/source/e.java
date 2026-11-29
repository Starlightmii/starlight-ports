package com.oplus.systemui.livealert.classic.source;

import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.oplus.systemui.plugins.baseservice.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void c() {
        int i = 0;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                f fVar = (f) obj;
                List list = (List) fVar.b.get(EntryType.ENTRY_STATUS_BAR);
                if (list == null) {
                    list = EmptyList.b;
                }
                List list2 = (List) fVar.b.get(EntryType.ENTRY_NOTIFICATION);
                if (list2 == null) {
                    list2 = EmptyList.b;
                }
                ArrayList arrayListL0 = L6.l0(list, list2);
                int size = arrayListL0.size();
                while (i < size) {
                    Object obj2 = arrayListL0.get(i);
                    i++;
                    Object obj3 = com.oplus.systemui.livealert.classic.common.b.c;
                    com.heytap.log.strategy.f.w().a().post(new d(1, fVar, (com.oplus.systemui.livealert.classic.origin.e) obj2));
                }
                break;
            default:
                com.oplus.systemui.livealert.notification.source.f fVar2 = (com.oplus.systemui.livealert.notification.source.f) obj;
                List list3 = (List) fVar2.b.get(EntryType.ENTRY_STATUS_BAR);
                if (list3 == null) {
                    list3 = EmptyList.b;
                }
                LinkedHashMap linkedHashMap = fVar2.b;
                List list4 = (List) linkedHashMap.get(EntryType.ENTRY_NOTIFICATION);
                if (list4 == null) {
                    list4 = EmptyList.b;
                }
                List list5 = (List) linkedHashMap.get(EntryType.ENTRY_AOD);
                if (list5 == null) {
                    list5 = EmptyList.b;
                }
                ArrayList arrayListL1 = L6.l0(L6.l0(list3, list4), list5);
                int size2 = arrayListL1.size();
                while (i < size2) {
                    Object obj4 = arrayListL1.get(i);
                    i++;
                    Object obj5 = com.oplus.systemui.livealert.notification.common.a.c;
                    com.heytap.log.core.bean.b.n().a().post(new d(3, fVar2, (com.oplus.systemui.livealert.notification.origin.d) obj4));
                }
                break;
        }
    }
}
