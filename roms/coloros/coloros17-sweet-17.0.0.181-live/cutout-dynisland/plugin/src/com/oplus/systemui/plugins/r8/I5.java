package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.util.SparseArray;
import com.oplus.seedling.sdk.utils.Constants;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class I5 extends AbstractC0112d3 {
    public final int e;

    public I5(int i) {
        this.e = i;
        String str = "entranceType:" + i;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0112d3
    public final void g() {
        Context context;
        d();
        if (this.c.isEmpty() || (context = com.pantanal.fundation.internal.track.a.f.i().b) == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        if (concurrentHashMap != null) {
            concurrentHashMap.put("trigger_mode", "timeout");
        }
        j(context);
    }

    public final void h(int i) {
        a(1400, i, true);
    }

    public final void i(String triggerMode) {
        Intrinsics.checkNotNullParameter(triggerMode, "triggerMode");
        Context context = com.pantanal.fundation.internal.track.a.f.i().b;
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            this.b = concurrentHashMap;
            int i = this.e;
            concurrentHashMap.put("entrance_type", Integer.valueOf(i));
            concurrentHashMap.put("entrance_name", Constants.EntranceType.Companion.getDES_SUPPORT_ENTRANCE_MAP().get(Integer.valueOf(i)));
            concurrentHashMap.put("start_time", Long.valueOf(System.currentTimeMillis()));
        }
        ConcurrentHashMap concurrentHashMap2 = this.b;
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.put("trigger_mode", triggerMode);
        }
        this.c.add(new Pair(1400, new SparseArray()));
    }

    public final void j(Context context) {
        c();
        e(context, "pantanl_card_config_update");
        this.c.clear();
        d();
    }
}
