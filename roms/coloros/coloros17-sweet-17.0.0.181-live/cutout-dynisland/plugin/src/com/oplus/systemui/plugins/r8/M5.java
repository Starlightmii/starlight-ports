package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.util.SparseArray;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.utrace.hlog.HLogFilesCollector;
import com.oplus.utrace.lib.HLogConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class M5 extends AbstractC0112d3 {
    public final int e;
    public final int f;
    public final int g;
    public final String h;
    public final int i;
    public final int j;
    public final LinkedList k = new LinkedList();
    public final AtomicBoolean l = new AtomicBoolean(false);

    public M5(int i, int i2, int i3, String str, int i4, int i5) {
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = str;
        this.i = i4;
        this.j = i5;
        String str2 = i + "&" + i3 + "&" + i4;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        this.d = str2;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0112d3
    public final void g() {
        d();
        Context context = com.pantanal.fundation.internal.track.a.f.i().b;
        if (context != null) {
            o(context, this.d + " loading timeout, report loading event");
        }
    }

    public final M5 h(int i) {
        Object objA;
        ConcurrentHashMap concurrentHashMap = this.b;
        if (concurrentHashMap != null) {
            concurrentHashMap.put("status", Integer.valueOf(i));
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : copyOnWriteArrayList) {
                if (((Number) ((Pair) obj).c()).intValue() == i) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 5) {
                copyOnWriteArrayList.remove(L6.b0(arrayList));
            }
            SparseArray sparseArray = new SparseArray();
            copyOnWriteArrayList.add(new Pair(Integer.valueOf(i), sparseArray));
            b(10, sparseArray, true, i);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "BaseTrackEvent", this.d + " buildProcessField error " + thA, true, null, false, 0, false, null, 248, null);
        }
        return this;
    }

    public final void i() {
        Object objA;
        try {
            StringBuilder sb = new StringBuilder();
            for (Pair pair : this.k) {
                sb.append('[');
                sb.append(StatisticsTrackUtil.getDateText(((Number) pair.c()).longValue()));
                sb.append("-");
                sb.append(((Number) pair.d()).intValue());
                sb.append(']');
            }
            ConcurrentHashMap concurrentHashMap = this.b;
            objA = concurrentHashMap != null ? concurrentHashMap.put("ui_data_info", sb.toString()) : null;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "CardLoadTrackEvent", this.d + " buildUIDateInfoField error " + thA, true, null, false, 0, false, null, 248, null);
        }
    }

    public final void j(int i) {
        a(HLogConst.DEFAULT_MAX_LOG_FILES_MB, i + 10, false);
    }

    public final void k(int i) {
        Object objA;
        Context context;
        a(i, 20, false);
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : copyOnWriteArrayList) {
                if (i == ((Number) ((Pair) obj).c()).intValue()) {
                    arrayList.add(obj);
                }
            }
            arrayList.size();
            if (i == 600 && this.l.get()) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : copyOnWriteArrayList) {
                    if (i == ((Number) ((Pair) obj2).c()).intValue()) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() >= 5 && (context = com.pantanal.fundation.internal.track.a.f.i().b) != null) {
                    n(context);
                }
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "BaseTrackEvent", this.d + " buildProcessField error " + thA, true, null, false, 0, false, null, 248, null);
        }
    }

    public final void l(int i) {
        a(this.l.get() ? VibrateUtils.STRENGTH_MIN_EDGE : 100, i + 40, false);
    }

    public final void m() {
        ConcurrentHashMap concurrentHashMap = this.b;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(StatisticsTrackUtil.KEY_CARD_TYPE, Integer.valueOf(this.e));
            concurrentHashMap.put("card_category", Integer.valueOf(this.f));
            concurrentHashMap.put("card_Id", Integer.valueOf(this.g));
            concurrentHashMap.put("service_id", this.h);
            concurrentHashMap.put("entrance_type", Integer.valueOf(this.j));
            concurrentHashMap.put("entrance_type", Integer.valueOf(this.i));
            concurrentHashMap.put("start_time", Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void n(Context context) {
        if (this.l.get()) {
            c();
            e(context, "pantanal_card_active");
            this.c.clear();
            this.k.clear();
            d();
        }
    }

    public final void o(Context context, String message) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ConcurrentHashMap concurrentHashMap = this.b;
            if (concurrentHashMap != null) {
                if (concurrentHashMap.get("start_time") == null) {
                    concurrentHashMap.put("start_time", Long.valueOf(System.currentTimeMillis()));
                }
                concurrentHashMap.put(HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_RESULT_CODE, "Failed");
            }
            ConcurrentHashMap concurrentHashMap2 = this.b;
            if (concurrentHashMap2 != null) {
                concurrentHashMap2.put("message", Vh.e(message));
            }
            c();
            i();
            e(context, "pantanal_card_load");
            d();
            this.l.set(true);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "BaseTrackEvent", this.d + " reportFailed error " + thA, true, null, false, 0, false, null, 248, null);
        }
    }

    public final void p(Context context) {
        Object objA;
        try {
            c();
            i();
            ConcurrentHashMap concurrentHashMap = this.b;
            if (concurrentHashMap != null) {
                if (concurrentHashMap.get("start_time") == null) {
                    concurrentHashMap.put("start_time", Long.valueOf(System.currentTimeMillis()));
                }
                concurrentHashMap.put(HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_RESULT_CODE, "Success");
            }
            e(context, "pantanal_card_load");
            this.c.clear();
            this.k.clear();
            d();
            m();
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "BaseTrackEvent", this.d + " reportLoadEvent error " + thA, true, null, false, 0, false, null, 248, null);
        }
    }

    public final void q(int i, int i2) {
        Object objA;
        Object next;
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        try {
            Iterator it = copyOnWriteArrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Number) ((Pair) next).c()).intValue() != i);
            if (((Pair) next) == null) {
                copyOnWriteArrayList.add(new Pair(Integer.valueOf(i), new SparseArray()));
            }
            a(i, i2, true);
            objA = this;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "BaseTrackEvent", this.d + " buildProcessField error " + thA, true, null, false, 0, false, null, 248, null);
        }
    }
}
