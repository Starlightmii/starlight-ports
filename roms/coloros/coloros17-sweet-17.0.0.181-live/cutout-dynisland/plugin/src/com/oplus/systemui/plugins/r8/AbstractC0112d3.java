package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.util.SparseArray;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0112d3 {
    public InterfaceC0066bd a;
    public ConcurrentHashMap b;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public String d = "";

    public final void a(int i, int i2, boolean z) {
        Object objA;
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = this.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : copyOnWriteArrayList) {
                if (((Number) ((Pair) obj).c()).intValue() == i) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            b(i2, (SparseArray) ((Pair) arrayList.get(arrayList.size() - 1)).d(), z, i);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "BaseTrackEvent", this.d + " addStep error " + thA, true, null, false, 0, false, null, 248, null);
        }
    }

    public final synchronized void b(int i, SparseArray processList, boolean z, int i2) {
        Object objA;
        Intrinsics.checkNotNullParameter(processList, "processList");
        try {
            int i3 = i - (i % 10);
            Q5 q5 = (Q5) processList.get(i3);
            if (q5 == null) {
                q5 = new Q5(i2, i3, z);
                processList.set(i3, q5);
            }
            if (q5.d.size() < 10) {
                q5.d.add(Integer.valueOf(i));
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

    public final synchronized void c() {
        Object objA;
        try {
            StringBuilder sb = new StringBuilder();
            try {
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    SparseArray sparseArray = (SparseArray) ((Pair) it.next()).d();
                    int i = 0;
                    while (i < sparseArray.size()) {
                        int i2 = i + 1;
                        Q5 q5 = (Q5) sparseArray.valueAt(i);
                        if (q5.e) {
                            sb.append(StatisticsTrackUtil.getDateText(q5.c));
                        }
                        sb.append('[');
                        if (!q5.d.isEmpty()) {
                            int i3 = 0;
                            for (Object obj : q5.d) {
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    H6.V();
                                    throw null;
                                }
                                Integer code = (Integer) obj;
                                int i5 = q5.a;
                                Intrinsics.checkNotNullExpressionValue(code, "code");
                                sb.append(StatisticsTrackUtil.formatInt4(i5 + code.intValue()));
                                if (i3 < q5.d.size() - 1) {
                                    sb.append('-');
                                }
                                i3 = i4;
                            }
                        }
                        sb.append(']');
                        i = i2;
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
            ConcurrentHashMap concurrentHashMap = this.b;
            if (concurrentHashMap != null) {
                concurrentHashMap.put("process_detail", sb);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void d() {
        Object objA;
        try {
            InterfaceC0066bd interfaceC0066bd = this.a;
            if (interfaceC0066bd != null) {
                interfaceC0066bd.b(null);
            }
            this.a = null;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.i$default(Oh.b, "BaseTrackEvent", com.heytap.log.a.g(this.d, " cancelTimeoutJob error ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    public final void e(Context context, String eventId) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        try {
            ConcurrentHashMap concurrentHashMap = this.b;
            if (concurrentHashMap != null) {
                concurrentHashMap.putAll(com.pantanal.fundation.internal.track.a.f.i().a);
            }
            ConcurrentHashMap concurrentHashMap2 = this.b;
            if (concurrentHashMap2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : concurrentHashMap2.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    linkedHashMap.put(key, value.toString());
                }
                ILog.DefaultImpls.i$default(Oh.b, "BaseTrackEvent", this.d + " " + eventId + " reportEvent infoMap : " + linkedHashMap, false, null, false, 0, false, null, 252, null);
                StatisticsTrackUtil.uploadTechTrack$default(context, eventId, kotlin.collections.a.N(linkedHashMap), null, 8, null);
                objA = linkedHashMap;
            } else {
                objA = null;
            }
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.i$default(Oh.b, "BaseTrackEvent", com.heytap.log.a.g(this.d, " reportEvent error ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    public final void f() {
        Object objA;
        if (this.a == null) {
            try {
                this.a = StatisticsTrackUtil.delayTask(10200L, new com.oplus.systemui.livealert.seedling.origin.x(4, this));
                objA = Unit.a;
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                ILog.DefaultImpls.i$default(Oh.b, "BaseTrackEvent", com.heytap.log.a.g(this.d, " cancelTimeoutJob error ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
            }
        }
    }

    public abstract void g();
}
