package com.oplus.systemui.plugins.seedling.data.interactor;

import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final EntryType a;
    public ArrayList b;
    public final /* synthetic */ m c;

    public e(m mVar, EntryType entryType) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        this.c = mVar;
        this.a = entryType;
        this.b = new ArrayList();
    }

    public final void a(EntryType entryType) {
        Object next;
        m mVar = this.c;
        Iterator it = mVar.a(entryType).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((n) next).f);
        mVar.c(entryType, next != null);
    }

    public final void b(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = this.c.h;
        EntryType entryType = this.a;
        Object objP = linkedHashMap.get(entryType);
        if (objP == null) {
            objP = com.heytap.log.a.p(linkedHashMap, entryType);
        }
        List list = (List) objP;
        list.removeAll(this.b);
        list.addAll(data);
        com.oplus.systemui.plugins.common.util.o.c("Origin", "LiveAlertInteractorImpl", null, new c(list, this, data));
        this.b = L6.s0(data);
        a(entryType);
    }

    public final void c(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = this.c.h;
        EntryType entryType = this.a;
        Object objP = linkedHashMap.get(entryType);
        if (objP == null) {
            objP = com.heytap.log.a.p(linkedHashMap, entryType);
        }
        List list = (List) objP;
        com.oplus.systemui.plugins.common.util.o.c("Origin", "LiveAlertInteractorImpl", null, new d(list, data, 1));
        Iterator it = data.iterator();
        while (it.hasNext()) {
            com.oplus.systemui.plugins.livealert.lib.m mVar = (com.oplus.systemui.plugins.livealert.lib.m) it.next();
            if (!this.b.contains(mVar)) {
                this.b.add(mVar);
            }
            if (!list.contains(mVar)) {
                list.add(mVar);
            }
        }
        a(entryType);
    }

    public final void d(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = this.c.h;
        EntryType entryType = this.a;
        Object objP = linkedHashMap.get(entryType);
        if (objP == null) {
            objP = com.heytap.log.a.p(linkedHashMap, entryType);
        }
        List list = (List) objP;
        this.b.removeAll(data);
        list.removeAll(data);
        com.oplus.systemui.plugins.common.util.o.c("Origin", "LiveAlertInteractorImpl", null, new d(list, data, 0));
        a(entryType);
    }
}
