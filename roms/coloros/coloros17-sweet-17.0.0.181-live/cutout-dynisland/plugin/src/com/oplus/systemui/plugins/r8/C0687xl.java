package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.util.SparseArray;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.utils.Constants;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0687xl extends AbstractC0112d3 {
    public final int e;

    public C0687xl(int i) {
        this.e = i;
        String str = "entranceType:" + i;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public static void n(C0687xl c0687xl, List list, int i, int i2) {
        ConcurrentHashMap concurrentHashMap;
        if ((i2 & 2) != 0) {
            list = null;
        }
        c0687xl.getClass();
        Oh oh = Oh.b;
        String str = c0687xl.d;
        CopyOnWriteArrayList copyOnWriteArrayList = c0687xl.c;
        ILog.DefaultImpls.v$default(oh, "ServiceDecisionTrackEvent", str + " filterService processListSize:" + copyOnWriteArrayList.size() + " serviceIds:" + ((String) null) + " filtered serviceIds:" + list, false, null, false, 0, false, null, 252, null);
        if (copyOnWriteArrayList.isEmpty()) {
            c0687xl.i("ums_notity");
        }
        c0687xl.h(43);
        if (list != null && (concurrentHashMap = c0687xl.b) != null) {
            concurrentHashMap.put("filtered_services", Vh.e(list.toString()));
        }
        ConcurrentHashMap concurrentHashMap2 = c0687xl.b;
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.put("callback_size", Integer.valueOf(i));
        }
        Context context = com.pantanal.fundation.internal.track.a.f.i().b;
        if (context != null) {
            c0687xl.m(context);
        }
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
        m(context);
    }

    public final void h(int i) {
        a(1300, i, true);
    }

    public final void i(String triggerMode) {
        Intrinsics.checkNotNullParameter(triggerMode, "triggerMode");
        Context context = com.pantanal.fundation.internal.track.a.f.i().b;
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        if (context != null) {
            if (!copyOnWriteArrayList.isEmpty()) {
                m(context);
            }
            Intrinsics.checkNotNullParameter(context, "context");
            this.b = new ConcurrentHashMap();
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        if (concurrentHashMap != null) {
            concurrentHashMap.put("trigger_mode", triggerMode);
            int i = this.e;
            concurrentHashMap.put("entrance_type", Integer.valueOf(i));
            concurrentHashMap.put("entrance_name", Constants.EntranceType.Companion.getDES_SUPPORT_ENTRANCE_MAP().get(Integer.valueOf(i)));
            concurrentHashMap.put("start_time", Long.valueOf(System.currentTimeMillis()));
        }
        copyOnWriteArrayList.add(new Pair(1300, new SparseArray()));
    }

    public final void j(String str, List list, int i) {
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        Oh oh = Oh.b;
        String str2 = this.d;
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        ILog.DefaultImpls.v$default(oh, "ServiceDecisionTrackEvent", str2 + " filterService processListSize:" + copyOnWriteArrayList.size() + " serviceIds:" + str + " filtered serviceIds:" + list, false, null, false, 0, false, null, 252, null);
        if (copyOnWriteArrayList.isEmpty()) {
            i("ums_notity");
        }
        h(i + 40);
        if (list != null && (concurrentHashMap2 = this.b) != null) {
            concurrentHashMap2.put("filtered_services", Vh.e(list.toString()));
        }
        if (str == null || (concurrentHashMap = this.b) == null) {
            return;
        }
        concurrentHashMap.put("serviceIds", str);
    }

    public final void k(int i) {
        if (this.c.isEmpty()) {
            i("ums_notity");
        }
        h(i + 20);
        if (1 == i) {
            f();
        }
    }

    public final void l(int i, int i2, String str) {
        if (com.pantanal.fundation.internal.track.a.f.i().b != null) {
            i(str);
        }
        h(10);
        ConcurrentHashMap concurrentHashMap = this.b;
        if (concurrentHashMap != null) {
            concurrentHashMap.put("recomd_type", Integer.valueOf(i2));
        }
        ConcurrentHashMap concurrentHashMap2 = this.b;
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.put("observerMapSize", Integer.valueOf(i));
        }
    }

    public final void m(Context context) {
        c();
        e(context, "pantanal_service_decision_update");
        this.c.clear();
        d();
    }

    public final void o(Integer num, int i, String str) {
        i(str);
        h(50);
        ConcurrentHashMap concurrentHashMap = this.b;
        if (concurrentHashMap != null) {
            concurrentHashMap.put("recomd_type", Integer.valueOf(i));
        }
        ConcurrentHashMap concurrentHashMap2 = this.b;
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.put("observerMapSize", Integer.valueOf(num != null ? num.intValue() : 0));
        }
        Context context = com.pantanal.fundation.internal.track.a.f.i().b;
        if (context != null) {
            m(context);
        }
    }
}
