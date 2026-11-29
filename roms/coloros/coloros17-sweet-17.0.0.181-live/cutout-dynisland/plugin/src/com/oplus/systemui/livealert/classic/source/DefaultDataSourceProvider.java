package com.oplus.systemui.livealert.classic.source;

import android.content.res.Configuration;
import android.os.Looper;
import com.oplus.systemui.livealert.classic.origin.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.l;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultDataSourceProvider implements com.oplus.systemui.plugins.livealert.lib.e {
    private com.oplus.systemui.plugins.livealert.lib.d defaultRepository;
    private com.oplus.systemui.plugins.livealert.lib.g defaultViewBuilder;
    private final SourceType sourceType = SourceType.SOURCE_COMMON;

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void attach(l context, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "liveAlertContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        com.oplus.systemui.livealert.classic.common.c cVarI = com.oplus.systemui.livealert.classic.common.c.b.i();
        Intrinsics.checkNotNullParameter(context, "context");
        cVarI.a = context;
        Object obj = com.oplus.systemui.livealert.classic.common.b.c;
        com.oplus.systemui.livealert.classic.common.b bVarW = com.heytap.log.strategy.f.w();
        bVarW.getClass();
        Looper bgLooper = context.d;
        Intrinsics.checkNotNullParameter(bgLooper, "bgLooper");
        bVarW.b = bgLooper;
        this.defaultRepository = getLiveAlertRepository();
        this.defaultViewBuilder = getLiveAlertViewBuilder();
        callback.invoke(Boolean.TRUE);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void create() {
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void destroy() {
        f fVarJ = f.e.j();
        LinkedHashMap linkedHashMap = fVarJ.b;
        EntryType entryType = EntryType.ENTRY_STATUS_BAR;
        Object objP = linkedHashMap.get(entryType);
        if (objP == null) {
            objP = com.heytap.log.a.p(linkedHashMap, entryType);
        }
        List list = (List) objP;
        EntryType entryType2 = EntryType.ENTRY_NOTIFICATION;
        Object objP2 = linkedHashMap.get(entryType2);
        if (objP2 == null) {
            objP2 = com.heytap.log.a.p(linkedHashMap, entryType2);
        }
        List list2 = (List) objP2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.oplus.systemui.livealert.classic.origin.e) it.next()).x();
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            ((com.oplus.systemui.livealert.classic.origin.e) it2.next()).x();
        }
        list.clear();
        list2.clear();
        LinkedHashMap linkedHashMap2 = fVarJ.a;
        List list3 = (List) linkedHashMap2.get(EntryType.ENTRY_STATUS_BAR);
        if (list3 != null) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                ((com.oplus.systemui.plugins.seedling.data.interactor.e) it3.next()).b(list);
            }
        }
        List list4 = (List) linkedHashMap2.get(EntryType.ENTRY_NOTIFICATION);
        if (list4 != null) {
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                ((com.oplus.systemui.plugins.seedling.data.interactor.e) it4.next()).b(list2);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void detach() {
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public com.oplus.systemui.plugins.livealert.lib.d getLiveAlertRepository() {
        com.oplus.systemui.plugins.livealert.lib.d dVar = this.defaultRepository;
        return dVar == null ? f.e.j() : dVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public com.oplus.systemui.plugins.livealert.lib.g getLiveAlertViewBuilder() {
        com.oplus.systemui.plugins.livealert.lib.g gVar = this.defaultViewBuilder;
        return gVar == null ? new h(0) : gVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public SourceType getSourceType() {
        return this.sourceType;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void notifyConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        f fVarJ = f.e.j();
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Iterator it = fVarJ.b.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
            while (it2.hasNext()) {
                for (com.oplus.systemui.plugins.livealert.lib.h hVar : ((com.oplus.systemui.livealert.classic.origin.e) it2.next()).j()) {
                    o oVar = hVar instanceof o ? (o) hVar : null;
                    if (oVar != null) {
                        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                        if (!oVar.h) {
                            oVar.c.notifyConfigurationChanged(newConfig);
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void notifyProcessDied(int i, int i2, String str) {
    }
}
