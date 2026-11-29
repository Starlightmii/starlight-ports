package com.oplus.systemui.plugins.seedling.data.interactor;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements com.oplus.systemui.plugins.common.util.d {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c(List list, e eVar, List list2) {
        this.b = list;
        this.d = eVar;
        this.c = list2;
    }

    @Override // com.oplus.systemui.plugins.common.util.d
    public final String b() {
        switch (this.a) {
            case 0:
                return "EntryDataListener,onDataChanged originData:" + ((List) this.b) + " " + ((e) this.d).b + " data:" + ((List) this.c);
            default:
                boolean z = ((Ref.BooleanRef) this.b).element;
                boolean z2 = ((com.oplus.systemui.plugins.seedling.notification.j) this.c).l;
                String strG0 = L6.g0((ArrayList) this.d, "\n", null, null, null, 62);
                StringBuilder sbN = AbstractC0517rj.n("onNotificationListChanged, changed = ", z, ", onKeyguard=", z2, ", list = ");
                sbN.append(strG0);
                return sbN.toString();
        }
    }

    public /* synthetic */ c(Ref.BooleanRef booleanRef, com.oplus.systemui.plugins.seedling.notification.j jVar, ArrayList arrayList) {
        this.b = booleanRef;
        this.c = jVar;
        this.d = arrayList;
    }
}
