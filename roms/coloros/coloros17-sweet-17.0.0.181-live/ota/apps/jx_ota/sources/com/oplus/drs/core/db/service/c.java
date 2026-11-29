package com.oplus.drs.core.db.service;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sc.c f7403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ra.a f7404b;
    public final w9.a c;
    public final fa.j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences f7405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile j8.c f7406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile w1.j f7407g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile ScheduledFuture f7412l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f7408h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f7409i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayDeque f7410j = new ArrayDeque();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile long f7411k = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f7413m = false;

    public c(sc.c cVar, ra.a aVar, w9.a aVar2, com.oplus.nearx.track.internal.db.c cVar2) {
        this.f7403a = cVar;
        this.f7404b = aVar;
        this.c = aVar2;
        this.d = cVar2 != null ? new fa.j(cVar2, 5) : null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e1  */
    public static void a(c cVar, CapacityGovernor$CleanupTriggerReason capacityGovernor$CleanupTriggerReason) throws Throwable {
        long j2;
        int iB;
        int iB2;
        long j3;
        long j4;
        int iB3;
        long jD;
        int iB4;
        Integer maxStorageMB;
        cVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        v8.d.j("CapacityGovernor", "Starting capacity cleanup, reason=" + capacityGovernor$CleanupTriggerReason);
        long jD2 = cVar.d();
        j8.c cVar2 = cVar.f7406f;
        if (cVar2 == null) {
            j2 = 367001600;
        } else {
            MinCommonConfig minCommonConfig = ((b9.e) cVar2.f10402a).f2627g;
            int iIntValue = (minCommonConfig == null || (maxStorageMB = minCommonConfig.getMaxStorageMB()) == null || maxStorageMB.intValue() <= 0) ? 0 : maxStorageMB.intValue();
            if (iIntValue > 0) {
                j2 = ((long) iIntValue) * 1048576;
            } else {
                j2 = 367001600;
            }
        }
        long j10 = (long) (j2 * 0.8d);
        v8.d.j("CapacityGovernor", String.format("DB size check: current=%dMB, max=%dMB, target=%dMB", Long.valueOf(jD2 / 1048576), Long.valueOf(j2 / 1048576), Long.valueOf(j10 / 1048576)));
        b bVar = new b(capacityGovernor$CleanupTriggerReason, jD2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - 604800000;
        try {
            HashMap mapM = cVar.f7403a.m(jCurrentTimeMillis2);
            HashMap mapI = cVar.f7404b.i(jCurrentTimeMillis2);
            iB = b(mapM) + b(mapI);
            try {
                bVar.d = iB;
                i("TTL_EXPIRED", mapM);
                i("TTL_EXPIRED", mapI);
            } catch (Exception e3) {
                e = e3;
                v8.d.d(5, "CapacityGovernor", "Failed to cleanup expired data", e);
            }
        } catch (Exception e10) {
            e = e10;
            iB = 0;
        }
        v8.d.j("CapacityGovernor", "Phase 1 (expired): deleted " + iB + " rows");
        long jD3 = cVar.d();
        if (jD3 <= j10) {
            v8.d.j("CapacityGovernor", "Target reached after phase 1, cleanup complete");
            cVar.c(bVar, jCurrentTimeMillis);
            return;
        }
        try {
            long jMin = Math.min((jD3 - j10) / 1024, 5000L);
            HashMap mapO = cVar.f7403a.o(jMin);
            HashMap mapK = cVar.f7404b.k(jMin);
            iB2 = b(mapO) + b(mapK);
            try {
                bVar.f7394e = iB2;
                i("PENDING_DATA_CLEANUP", mapO);
                i("PENDING_DATA_CLEANUP", mapK);
            } catch (Exception e11) {
                e = e11;
                v8.d.d(5, "CapacityGovernor", "Failed to cleanup pending data", e);
            }
        } catch (Exception e12) {
            e = e12;
            iB2 = 0;
        }
        v8.d.j("CapacityGovernor", "Phase 2 (pending): deleted " + iB2 + " rows");
        long jD4 = cVar.d();
        if (jD4 <= j10) {
            v8.d.j("CapacityGovernor", "Target reached after phase 2, cleanup complete");
            cVar.c(bVar, jCurrentTimeMillis);
            return;
        }
        long j11 = jD4 - j10;
        ra.a aVar = cVar.f7404b;
        HashMap map = new HashMap();
        try {
            long jMax = Math.max(1L, j11 / 1024);
            j3 = jCurrentTimeMillis;
            try {
                Map mapJ = aVar.j(3, (int) Math.min(jMax, 5000L));
                try {
                    f(map, mapJ);
                    iB3 = b(mapJ);
                    long j12 = iB3;
                    if (j12 >= jMax) {
                        try {
                            bVar.f7395f = iB3;
                            i("PRIORITY_CLEANUP", map);
                            j4 = j10;
                        } catch (Exception e13) {
                            e = e13;
                            j4 = j10;
                            v8.d.d(5, "CapacityGovernor", "Failed to cleanup by priority", e);
                        }
                    } else {
                        j4 = j10;
                        try {
                            Map mapJ2 = aVar.j(2, (int) Math.min(jMax - j12, 5000L));
                            f(map, mapJ2);
                            iB3 += b(mapJ2);
                            long j13 = iB3;
                            if (j13 >= jMax) {
                                bVar.f7395f = iB3;
                                i("PRIORITY_CLEANUP", map);
                            } else {
                                Map mapJ3 = aVar.j(1, (int) Math.min(jMax - j13, 5000L));
                                f(map, mapJ3);
                                iB3 += b(mapJ3);
                                bVar.f7395f = iB3;
                                i("PRIORITY_CLEANUP", map);
                            }
                        } catch (Exception e14) {
                            e = e14;
                            v8.d.d(5, "CapacityGovernor", "Failed to cleanup by priority", e);
                        }
                    }
                } catch (Exception e15) {
                    e = e15;
                    j4 = j10;
                    iB3 = 0;
                    v8.d.d(5, "CapacityGovernor", "Failed to cleanup by priority", e);
                    v8.d.j("CapacityGovernor", "Phase 3 (priority): deleted " + iB3 + " rows");
                    jD = cVar.d();
                    if (jD <= j4) {
                        v8.d.j("CapacityGovernor", "Target reached after phase 3, cleanup complete");
                        cVar.c(bVar, j3);
                        return;
                    }
                    long j14 = j3;
                    try {
                        Map mapN = cVar.f7403a.n((int) Math.min(Math.max(1L, (jD - j4) / 1024), 5000L));
                        iB4 = b(mapN);
                        try {
                            bVar.f7396g = iB4;
                            i("DB_CAPACITY_FULL", mapN);
                        } catch (Exception e16) {
                            e = e16;
                            v8.d.d(5, "CapacityGovernor", "Failed to cleanup realtime data", e);
                        }
                    } catch (Exception e17) {
                        e = e17;
                        iB4 = 0;
                    }
                    v8.d.j("CapacityGovernor", "Phase 4 (realtime): deleted " + iB4 + " rows");
                    cVar.c(bVar, j14);
                }
            } catch (Exception e18) {
                e = e18;
            }
        } catch (Exception e19) {
            e = e19;
            j3 = jCurrentTimeMillis;
        }
        v8.d.j("CapacityGovernor", "Phase 3 (priority): deleted " + iB3 + " rows");
        jD = cVar.d();
        if (jD <= j4) {
            v8.d.j("CapacityGovernor", "Target reached after phase 3, cleanup complete");
            cVar.c(bVar, j3);
            return;
        }
        long j15 = j3;
        Map mapN2 = cVar.f7403a.n((int) Math.min(Math.max(1L, (jD - j4) / 1024), 5000L));
        iB4 = b(mapN2);
        bVar.f7396g = iB4;
        i("DB_CAPACITY_FULL", mapN2);
        v8.d.j("CapacityGovernor", "Phase 4 (realtime): deleted " + iB4 + " rows");
        cVar.c(bVar, j15);
    }

    public static int b(Map map) {
        int size = 0;
        if (map != null && !map.isEmpty()) {
            for (List list : map.values()) {
                if (list != null) {
                    size = list.size() + size;
                }
            }
        }
        return size;
    }

    public static void f(HashMap map, Map map2) {
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            List arrayList = (List) map.get(entry.getKey());
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put((String) entry.getKey(), arrayList);
            }
            arrayList.addAll((Collection) entry.getValue());
        }
    }

    public static void i(String str, Map map) {
        fa.f fVarP;
        if (map == null || map.isEmpty() || (fVarP = s4.a.p()) == null) {
            return;
        }
        int size = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list != null && !list.isEmpty()) {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        fVarP.i(1, ((Long) it.next()).longValue(), str2, str);
                    }
                    size += list.size();
                    v8.d.j("CapacityGovernor", "Recorded cleanup: appId=" + str2 + ", count=" + list.size() + ", reason=" + str);
                } catch (Exception e3) {
                    v8.d.d(5, "CapacityGovernor", "Failed to record cleanup for appId=" + str2, e3);
                }
            }
        }
        v8.d.j("CapacityGovernor", "Total cleanup records: " + size + ", reason=" + str);
    }

    public final void c(b bVar, long j2) {
        Cursor cursorRawQuery;
        String str;
        int i9 = bVar.f7396g + bVar.d + bVar.f7394e + bVar.f7395f;
        if (i9 <= 0) {
            v8.d.e("CapacityGovernor", "No data deleted, skip post-cleanup optimization");
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j9.b.f10405a != null) {
                try {
                    SQLiteDatabase writableDatabase = j9.b.f10405a.getWritableDatabase();
                    if (writableDatabase != null && writableDatabase.isOpen() && (cursorRawQuery = writableDatabase.rawQuery("PRAGMA wal_checkpoint(PASSIVE)", null)) != null) {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                cursorRawQuery.getInt(2);
                            }
                            cursorRawQuery.close();
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                } catch (Exception e3) {
                    v8.d.d(5, "DbConnectionProvider", "Failed to perform WAL checkpoint(PASSIVE)", e3);
                }
            }
            bVar.f7398i = System.currentTimeMillis() - jCurrentTimeMillis;
            int iMax = Math.max(100, Math.min((i9 * Segment.SHARE_MINIMUM) / 4096, 1000));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (j9.b.f10405a != null) {
                try {
                    SQLiteDatabase writableDatabase2 = j9.b.f10405a.getWritableDatabase();
                    if (writableDatabase2 != null && writableDatabase2.isOpen()) {
                        if (iMax > 0) {
                            str = "PRAGMA incremental_vacuum(" + iMax + ")";
                        } else {
                            str = "PRAGMA incremental_vacuum";
                        }
                        Cursor cursorRawQuery2 = writableDatabase2.rawQuery(str, null);
                        if (cursorRawQuery2 != null) {
                            cursorRawQuery2.close();
                        }
                        v8.d.e("DbConnectionProvider", "Incremental vacuum executed: pages=" + iMax);
                    }
                } catch (Exception e10) {
                    v8.d.d(5, "DbConnectionProvider", "Failed to perform incremental vacuum", e10);
                }
            }
            bVar.f7399j = System.currentTimeMillis() - jCurrentTimeMillis2;
            bVar.f7400k = iMax;
            w9.a aVar = this.c;
            int i10 = 0;
            if (aVar != null) {
                try {
                    int iN = aVar.n();
                    if (iN > 0) {
                        v8.d.e("CapacityGovernor", "Trimmed header_index: deleted " + iN + " old templates");
                    }
                    i10 = iN;
                } catch (Exception e11) {
                    v8.d.d(5, "CapacityGovernor", "Failed to trim header_index", e11);
                }
            }
            bVar.f7402m = i10;
            if (i9 > 10000) {
                if (j9.b.f10405a != null) {
                    try {
                        SQLiteDatabase writableDatabase3 = j9.b.f10405a.getWritableDatabase();
                        if (writableDatabase3 != null && writableDatabase3.isOpen()) {
                            Cursor cursorRawQuery3 = writableDatabase3.rawQuery("PRAGMA wal_checkpoint(PASSIVE)", null);
                            if (cursorRawQuery3 != null) {
                                cursorRawQuery3.close();
                            }
                            Cursor cursorRawQuery4 = writableDatabase3.rawQuery("PRAGMA shrink_memory", null);
                            if (cursorRawQuery4 != null) {
                                cursorRawQuery4.close();
                            }
                            v8.d.j("DbConnectionProvider", "Memory released due to system pressure");
                        }
                    } catch (Exception e12) {
                        v8.d.d(5, "DbConnectionProvider", "Failed to release memory", e12);
                    }
                }
                bVar.f7401l = true;
            }
            v8.d.j("CapacityGovernor", "Post-cleanup optimization done: checkpoint=" + bVar.f7398i + "ms, vacuum=" + bVar.f7399j + "ms, pages=" + bVar.f7400k);
        }
        bVar.f7397h = System.currentTimeMillis() - j2;
        bVar.c = d();
        v8.d.j("CapacityGovernor", String.format("Cleanup complete: reason=%s, expired=%d, pending=%d, priority=%d, realtime=%d, duration=%dms, before=%dMB, after=%dMB, checkpoint=%dms, vacuum=%dms(%d pages), shrink=%b, headerTrim=%d", bVar.f7392a, Integer.valueOf(bVar.d), Integer.valueOf(bVar.f7394e), Integer.valueOf(bVar.f7395f), Integer.valueOf(bVar.f7396g), Long.valueOf(bVar.f7397h), Long.valueOf(bVar.f7393b / 1048576), Long.valueOf(bVar.c / 1048576), Long.valueOf(bVar.f7398i), Long.valueOf(bVar.f7399j), Integer.valueOf(bVar.f7400k), Boolean.valueOf(bVar.f7401l), Integer.valueOf(bVar.f7402m)));
        if (this.f7407g != null) {
            try {
                v8.d.j("DrsCore", "Capacity cleanup stats: " + (bVar.d + bVar.f7394e + bVar.f7395f + bVar.f7396g) + " rows deleted");
            } catch (Throwable th2) {
                try {
                    v8.d.d(5, "DrsCore", "CapacityGovernor reconciliation callback error", th2);
                } catch (Exception e13) {
                    v8.d.d(5, "CapacityGovernor", "Failed to notify reconciliation", e13);
                }
            }
        }
    }

    public final long d() {
        fa.j jVar = this.d;
        if (jVar == null) {
            return 0L;
        }
        SQLiteDatabase readableDatabase = ((com.oplus.nearx.track.internal.db.c) jVar.f8911b).getReadableDatabase();
        long jC = j9.b.c(readableDatabase, "PRAGMA page_count");
        long jC2 = j9.b.c(readableDatabase, "PRAGMA page_size");
        if (jC < 0 || jC2 < 0) {
            return -1L;
        }
        return jC * jC2;
    }

    public final void e() {
        synchronized (this.f7409i) {
            try {
                this.f7410j.clear();
                SharedPreferences sharedPreferences = this.f7405e;
                if (sharedPreferences == null) {
                    return;
                }
                String string = sharedPreferences.getString("cleanup_trigger_history", null);
                if (string == null || string.isEmpty()) {
                    return;
                }
                try {
                    for (String str : string.split(",")) {
                        if (str != null) {
                            String strTrim = str.trim();
                            if (!strTrim.isEmpty()) {
                                try {
                                    long j2 = Long.parseLong(strTrim);
                                    if (j2 > 0) {
                                        this.f7410j.addLast(Long.valueOf(j2));
                                    }
                                } catch (NumberFormatException unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                h(System.currentTimeMillis());
                while (this.f7410j.size() > 12) {
                    this.f7410j.pollFirst();
                }
                g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        if (this.f7405e == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (Long l4 : this.f7410j) {
            if (l4 != null && l4.longValue() > 0) {
                if (sb2.length() > 0) {
                    sb2.append(',');
                }
                sb2.append(l4);
            }
        }
        this.f7405e.edit().putString("cleanup_trigger_history", sb2.toString()).apply();
    }

    public final void h(long j2) {
        long j3 = j2 - 43200000;
        while (true) {
            ArrayDeque arrayDeque = this.f7410j;
            if (arrayDeque.isEmpty()) {
                return;
            }
            Long l4 = (Long) arrayDeque.peekFirst();
            if (l4 != null && l4.longValue() > j3) {
                return;
            } else {
                arrayDeque.pollFirst();
            }
        }
    }

    public final void j() {
        if (this.f7412l == null || this.f7412l.isCancelled()) {
            SharedPreferences sharedPreferences = this.f7405e;
            long j2 = 43200000;
            if (sharedPreferences != null) {
                long j3 = sharedPreferences.getLong("last_check_time", 0L);
                long jCurrentTimeMillis = System.currentTimeMillis() - j3;
                j2 = (j3 == 0 || jCurrentTimeMillis >= 43200000) ? 60000L : 43200000 - jCurrentTimeMillis;
            }
            this.f7412l = ((ScheduledThreadPoolExecutor) r8.e.h()).scheduleWithFixedDelay(new a2.k(this, 18), j2, 43200000L, TimeUnit.MILLISECONDS);
            v8.d.j("CapacityGovernor", "Capacity governance scheduled check started, interval=12h, initialDelay=" + ((j2 / 1000) / 60) + "min");
        }
    }

    public final boolean k(CapacityGovernor$CleanupTriggerReason capacityGovernor$CleanupTriggerReason) {
        long jLongValue;
        Long l4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.f7411k;
        if (j2 > 0 && jCurrentTimeMillis < j2) {
            return false;
        }
        if (!this.f7408h.compareAndSet(false, true)) {
            v8.d.j("CapacityGovernor", "Cleanup already in progress, skipping trigger: " + capacityGovernor$CleanupTriggerReason);
            return false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (this.f7409i) {
            try {
                h(jCurrentTimeMillis2);
                int size = this.f7410j.size();
                long j3 = jCurrentTimeMillis2 - 600000;
                int i9 = 0;
                for (Long l10 : this.f7410j) {
                    if (l10 != null && l10.longValue() > j3) {
                        i9++;
                    }
                }
                if (i9 < 3 && size < 12) {
                    this.f7410j.addLast(Long.valueOf(jCurrentTimeMillis2));
                    while (this.f7410j.size() > 12) {
                        this.f7410j.pollFirst();
                    }
                    this.f7411k = 0L;
                    g();
                    r8.e.i(new a(0, this, capacityGovernor$CleanupTriggerReason));
                    return true;
                }
                long jMax = (size < 12 || (l4 = (Long) this.f7410j.peekFirst()) == null || l4.longValue() <= 0) ? 0L : Math.max(0L, l4.longValue() + 43200000);
                if (i9 >= 3) {
                    Iterator it = this.f7410j.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            jLongValue = 0;
                            break;
                        }
                        Long l11 = (Long) it.next();
                        if (l11 != null && l11.longValue() > j3) {
                            jLongValue = l11.longValue();
                            break;
                        }
                    }
                    if (jLongValue > 0) {
                        jMax = Math.max(jMax, jLongValue + 600000);
                    }
                }
                if (jMax <= jCurrentTimeMillis2) {
                    jMax = 30000 + jCurrentTimeMillis2;
                }
                this.f7411k = jMax;
                v8.d.k("CapacityGovernor", "Cleanup trigger rate limited: reason=" + capacityGovernor$CleanupTriggerReason + ", last5m=" + i9 + "/3, last12h=" + size + "/12, blockedUntil=" + jMax + ", waitMs=" + Math.max(0L, jMax - jCurrentTimeMillis2));
                this.f7408h.set(false);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
