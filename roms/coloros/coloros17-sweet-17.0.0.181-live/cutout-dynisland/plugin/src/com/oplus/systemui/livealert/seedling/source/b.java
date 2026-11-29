package com.oplus.systemui.livealert.seedling.source;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.m;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.oplus.systemui.plugins.livealert.lib.c {
    @Override // com.oplus.systemui.plugins.livealert.lib.c
    public final void a(m model) {
        Intrinsics.checkNotNullParameter(model, "model");
        o.d("Origin", "SeedlingRepository", "close service, entryType:" + Entrance.Companion.findByType(com.heytap.log.core.bean.b.O(model.k())) + ", serviceId:" + model.q(), null, 8);
        Object obj = com.oplus.systemui.livealert.seedling.common.a.c;
        com.heytap.log.strategy.f.x().a().post(new a(model, 0));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.c
    public final void d(m model) {
        Intrinsics.checkNotNullParameter(model, "model");
        o.d("Origin", "SeedlingRepository", "disable service, entryType:" + Entrance.Companion.findByType(com.heytap.log.core.bean.b.O(model.k())) + ", serviceId:" + model.q(), null, 8);
        Object obj = com.oplus.systemui.livealert.seedling.common.a.c;
        com.heytap.log.strategy.f.x().a().post(new a(model, 1));
    }
}
