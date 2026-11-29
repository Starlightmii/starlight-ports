package com.oplus.systemui.livealert.classic.source;

import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f implements com.oplus.systemui.plugins.livealert.lib.d, com.oplus.systemui.plugins.baseservice.c {
    public static final com.heytap.log.core.bean.c e = new com.heytap.log.core.bean.c(5);
    public static volatile f f;
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final com.heytap.log.core.bean.c c = new com.heytap.log.core.bean.c(6);
    public final InterfaceC0206ge d;

    public f() {
        ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).a(new e(0, this));
        ((com.oplus.systemui.plugins.baseservice.f) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.f.class)).a(this);
        this.d = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(1));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final void a(EntryType entryType, com.oplus.systemui.plugins.seedling.data.interactor.e dataListener) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(dataListener, "dataListener");
        LinkedHashMap linkedHashMap = this.a;
        Object objP = linkedHashMap.get(entryType);
        if (objP == null) {
            objP = com.heytap.log.a.p(linkedHashMap, entryType);
        }
        ((List) objP).remove(dataListener);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final com.oplus.systemui.plugins.livealert.lib.c b() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final void c(EntryType entryType, com.oplus.systemui.plugins.seedling.data.interactor.e dataListener) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(dataListener, "dataListener");
        LinkedHashMap linkedHashMap = this.a;
        Object objP = linkedHashMap.get(entryType);
        if (objP == null) {
            objP = com.heytap.log.a.p(linkedHashMap, entryType);
        }
        List list = (List) objP;
        if (list.contains(dataListener)) {
            return;
        }
        list.add(dataListener);
    }

    @Override // com.oplus.systemui.plugins.baseservice.c
    public final void dump(PrintWriter pw, String[] args) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        Intrinsics.checkNotNullParameter(args, "args");
        pw.println("DefaultRepository");
        for (Map.Entry entry : this.b.entrySet()) {
            EntryType entryType = (EntryType) entry.getKey();
            List<com.oplus.systemui.livealert.classic.origin.e> list = (List) entry.getValue();
            pw.println("\t entry: " + entryType.name() + " size: " + list.size());
            for (com.oplus.systemui.livealert.classic.origin.e eVar : list) {
                pw.println("\t\t sbn:" + eVar.a);
                pw.println("\t\t extra:" + eVar.a.getNotification().extras);
                pw.println("\t\t uiData:" + eVar.b);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final SourceType getSourceType() {
        return SourceType.SOURCE_COMMON;
    }
}
