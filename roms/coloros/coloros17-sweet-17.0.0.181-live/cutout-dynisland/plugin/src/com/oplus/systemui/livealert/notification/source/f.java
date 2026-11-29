package com.oplus.systemui.livealert.notification.source;

import android.content.Context;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.l;
import com.oplus.systemui.plugins.seedling.common.transition.k;
import com.oplus.systemui.plugins.seedling.data.config.n;
import com.oplus.systemui.plugins.shared.data.parse.LiteAnim;
import com.oplus.systemui.plugins.shared.data.parse.r;
import com.oplus.systemui.plugins.shared.data.protocol.m;
import com.oplus.systemui.plugins.shared.data.protocol.p;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes.dex */
public final class f implements com.oplus.systemui.plugins.livealert.lib.d, com.oplus.systemui.plugins.baseservice.c {
    public static final com.heytap.log.core.bean.c e = new com.heytap.log.core.bean.c(8);
    public static volatile f f;
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final com.heytap.log.core.bean.c c;
    public final SourceType d;

    public f() {
        com.oplus.systemui.livealert.classic.source.e eVar = new com.oplus.systemui.livealert.classic.source.e(1, this);
        this.c = new com.heytap.log.core.bean.c(9);
        this.d = SourceType.SOURCE_NOTIFICATION;
        com.oplus.systemui.plugins.baseservice.config.a aVar = (com.oplus.systemui.plugins.baseservice.config.a) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.config.a.class);
        aVar.getClass();
        Intrinsics.checkNotNullParameter(this, "listener");
        synchronized (aVar.a) {
            try {
                if (aVar.a.contains(this)) {
                    aVar.a.remove(this);
                    aVar.a.add(this);
                } else {
                    aVar.a.add(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).a(eVar);
        ((com.oplus.systemui.plugins.baseservice.f) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.f.class)).a(this);
    }

    public static r d() {
        l lVar = com.oplus.systemui.livealert.notification.common.b.b.k().a;
        if (lVar == null) {
            return null;
        }
        Object obj = com.oplus.systemui.livealert.notification.common.a.c;
        Handler workHandler = com.heytap.log.core.bean.b.n().a();
        Context context = lVar.b;
        Intrinsics.checkNotNullParameter(context, "context");
        Context hostContext = lVar.a;
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(workHandler, "workHandler");
        Intrinsics.checkNotNullParameter(StatusBarNotification.class, "clazz");
        if (Intrinsics.areEqual(StatusBarNotification.class, StatusBarNotification.class)) {
            return new r(context, hostContext);
        }
        return null;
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
        EntryType entryType2 = EntryType.ENTRY_AOD;
        if (entryType == entryType2) {
            LinkedHashMap linkedHashMap2 = this.b;
            Object objP2 = linkedHashMap2.get(entryType2);
            if (objP2 == null) {
                objP2 = com.heytap.log.a.p(linkedHashMap2, entryType2);
            }
            List list2 = (List) objP2;
            dataListener.b(list2);
            o.t("Origin", "NotificationRepository", "addDataListener, onDataChanged: aodModelList=" + list2);
        }
    }

    @Override // com.oplus.systemui.plugins.baseservice.c
    public final void dump(PrintWriter pw, String[] args) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        Intrinsics.checkNotNullParameter(args, "args");
        pw.println("NotificationRepository");
        for (Map.Entry entry : this.b.entrySet()) {
            EntryType entryType = (EntryType) entry.getKey();
            List<com.oplus.systemui.livealert.notification.origin.d> list = (List) entry.getValue();
            pw.println("\t entry: " + entryType.name() + " size: " + list.size());
            for (com.oplus.systemui.livealert.notification.origin.d dVar : list) {
                pw.println("\t\t sbn:" + dVar.a);
                pw.println("\t\t extra:" + dVar.a.getNotification().extras);
                pw.println("\t\t uiData:" + dVar.b);
            }
        }
    }

    public final void e() {
        String strB;
        ((com.oplus.systemui.plugins.baseservice.config.a) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.config.a.class)).getClass();
        Object obj = n.h;
        n nVarZ = com.heytap.log.strategy.f.z();
        nVarZ.getClass();
        LinkedHashMap config = new LinkedHashMap();
        for (Map.Entry entry : nVarZ.e.entrySet()) {
            if (StringsKt__StringsJVMKt.startsWith$default((String) entry.getKey(), "laid_", false, 2, null) && (strB = n.b((String) entry.getKey())) != null) {
                config.put(strB, Integer.valueOf(((com.oplus.systemui.plugins.seedling.data.config.e) entry.getValue()).v));
            }
        }
        o.t("Base", "NotificationRepository", "onChanged: " + config);
        r rVarD = d();
        if (rVarD != null) {
            Intrinsics.checkNotNullParameter(config, "config");
            LinkedHashMap types = new LinkedHashMap(kotlin.collections.a.H(config.size()));
            for (Map.Entry entry2 : config.entrySet()) {
                Object key = entry2.getKey();
                ArrayList arrayList = new ArrayList();
                if ((((Number) entry2.getValue()).intValue() & LiteAnim.ANIM_ANDROID.a()) == 0) {
                    arrayList.add(com.oplus.systemui.plugins.shared.data.protocol.f.e);
                }
                if ((((Number) entry2.getValue()).intValue() & LiteAnim.ANIM_RAW.a()) == 0) {
                    arrayList.add(p.e);
                }
                if ((((Number) entry2.getValue()).intValue() & LiteAnim.ANIM_JSON.a()) == 0) {
                    arrayList.add(m.e);
                }
                if ((((Number) entry2.getValue()).intValue() & LiteAnim.ANIM_DRAWABLE.a()) == 0) {
                    arrayList.add(com.oplus.systemui.plugins.shared.data.protocol.e.e);
                }
                types.put(key, arrayList);
            }
            o.d("Base", "NotificationDataParser", "setDisabledResourceTypes: " + types + ", config: " + config, null, 8);
            com.oplus.systemui.plugins.shared.data.parse.n nVar = rVarD.d;
            nVar.getClass();
            Intrinsics.checkNotNullParameter(types, "types");
            com.oplus.systemui.plugins.shared.data.protocol.a aVarG = nVar.g();
            aVarG.getClass();
            Intrinsics.checkNotNullParameter(types, "types");
            k kVar = aVarG.a;
            kVar.getClass();
            Intrinsics.checkNotNullParameter(types, "types");
            kVar.a = types;
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final SourceType getSourceType() {
        return this.d;
    }
}
