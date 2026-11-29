package com.oplus.systemui.livealert.template.source;

import com.heytap.log.core.bean.c;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.d;
import com.oplus.systemui.plugins.seedling.data.interactor.e;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {
    public static final c d = new c(12);
    public static volatile a e;
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final c c = new c(13);

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final void a(EntryType entryType, e dataListener) {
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
    public final void c(EntryType entryType, e dataListener) {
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

    @Override // com.oplus.systemui.plugins.livealert.lib.d
    public final SourceType getSourceType() {
        return SourceType.SOURCE_NOTIFICATION;
    }
}
