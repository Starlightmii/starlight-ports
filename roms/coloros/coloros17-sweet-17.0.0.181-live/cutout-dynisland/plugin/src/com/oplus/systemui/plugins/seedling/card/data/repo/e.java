package com.oplus.systemui.plugins.seedling.card.data.repo;

import android.content.Context;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.seedling.data.interactor.m;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.oplus.systemui.plugins.seedling.common.share.a {
    public static volatile e g;
    public final Context a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final com.oplus.systemui.plugins.seedling.aod.b e;
    public static final com.heytap.log.core.bean.c f = new com.heytap.log.core.bean.c(29);
    public static final boolean h = com.oplus.systemui.plugins.common.config.b.d.q().a;

    public e(Context context) {
        this.a = context;
        com.oplus.systemui.plugins.seedling.aod.b bVar = new com.oplus.systemui.plugins.seedling.aod.b(2, this);
        this.e = bVar;
        m.o.d(EntryType.ENTRY_STATUS_BAR, bVar, false);
    }
}
