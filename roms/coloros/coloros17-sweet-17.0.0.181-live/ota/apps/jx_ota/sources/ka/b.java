package ka;

import android.content.Context;
import com.oplus.drs.base.ChannelMode;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f10753h = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f10754a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f10755b = new ConcurrentHashMap();
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public final AtomicLong d = new AtomicLong(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f10756e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f10757f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Context f10758g;

    public static void a(b bVar) {
        Context context = bVar.f10758g;
        if (context == null) {
            context = q8.a.f12647a;
        }
        if (context == null) {
            return;
        }
        try {
            nd.b bVarC = w.c(context);
            int i9 = q8.a.c == ChannelMode.DRS ? 2 : 1;
            long jC = bVar.c(bVarC, i9, bVar.f10754a, true) + bVar.c(bVarC, i9, bVar.f10755b, false);
            bVar.d.set(0L);
            if (jC > 0) {
                v8.d.j("BizTrackDailyStats-Accum", "flush done, totalDelta=" + jC);
            }
        } catch (Throwable th) {
            v8.d.d(5, "BizTrackDailyStats-Accum", "flushAllToDb failed", th);
        }
    }

    public static void b(ConcurrentHashMap concurrentHashMap, long j2, String str, long j3) {
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j2));
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap.putIfAbsent(Long.valueOf(j2), concurrentHashMap2);
            if (concurrentHashMap3 != null) {
                concurrentHashMap2 = concurrentHashMap3;
            }
        }
        AtomicLong atomicLong = (AtomicLong) concurrentHashMap2.get(str);
        if (atomicLong == null) {
            atomicLong = new AtomicLong(0L);
            AtomicLong atomicLong2 = (AtomicLong) concurrentHashMap2.putIfAbsent(str, atomicLong);
            if (atomicLong2 != null) {
                atomicLong = atomicLong2;
            }
        }
        atomicLong.addAndGet(j3);
    }

    public static long f(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public final long c(nd.b bVar, int i9, ConcurrentHashMap concurrentHashMap, boolean z10) {
        Iterator it;
        ConcurrentHashMap concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3;
        long j2;
        long j3;
        long j4;
        long jF = f(System.currentTimeMillis());
        long j10 = 0;
        long j11 = 0;
        for (Iterator it2 = concurrentHashMap.entrySet().iterator(); it2.hasNext(); it2 = it) {
            Map.Entry entry = (Map.Entry) it2.next();
            Long l4 = (Long) entry.getKey();
            long jLongValue = l4.longValue();
            ConcurrentHashMap concurrentHashMap4 = (ConcurrentHashMap) entry.getValue();
            HashMap map = new HashMap(concurrentHashMap4.size());
            for (Map.Entry entry2 : concurrentHashMap4.entrySet()) {
                long andSet = ((AtomicLong) entry2.getValue()).getAndSet(j10);
                if (andSet > j10) {
                    map.put((String) entry2.getKey(), Long.valueOf(andSet));
                    j11 += andSet;
                }
                j10 = 0;
            }
            boolean zIsEmpty = map.isEmpty();
            ConcurrentHashMap concurrentHashMap5 = this.c;
            if (zIsEmpty) {
                it = it2;
                concurrentHashMap2 = concurrentHashMap5;
                concurrentHashMap3 = concurrentHashMap4;
                j3 = jLongValue;
            } else {
                try {
                    Map map2 = (Map) concurrentHashMap5.get(l4);
                    if (z10) {
                        it = it2;
                        concurrentHashMap2 = concurrentHashMap5;
                        concurrentHashMap3 = concurrentHashMap4;
                        j2 = jLongValue;
                        try {
                            bVar.q("UPDATE biz_track_daily_stats SET   cache_count = CASE WHEN cache_count < 0 THEN ?                      ELSE cache_count + ? END,   channel = ?,   app_version = COALESCE(NULLIF(?, ''), app_version),   update_time = ? WHERE day_start_ms = ? AND app_id = ?", jLongValue, i9, map, map2);
                        } catch (Throwable th) {
                            th = th;
                            j3 = j2;
                            v8.d.d(5, "BizTrackDailyStats-Accum", androidx.view.e.k("DAO write failed, dayStart=", j3), th);
                        }
                    } else {
                        it = it2;
                        concurrentHashMap2 = concurrentHashMap5;
                        concurrentHashMap3 = concurrentHashMap4;
                        j2 = jLongValue;
                        bVar.q("UPDATE biz_track_daily_stats SET   upload_count = CASE WHEN upload_count < 0 THEN ?                       ELSE upload_count + ? END,   channel = ?,   app_version = COALESCE(NULLIF(?, ''), app_version),   update_time = ? WHERE day_start_ms = ? AND app_id = ?", j2, i9, map, map2);
                    }
                    j3 = j2;
                } catch (Throwable th2) {
                    th = th2;
                    it = it2;
                    concurrentHashMap2 = concurrentHashMap5;
                    concurrentHashMap3 = concurrentHashMap4;
                    j2 = jLongValue;
                }
            }
            if (j3 < jF) {
                Iterator it3 = concurrentHashMap3.values().iterator();
                do {
                    if (!it3.hasNext()) {
                        j4 = 0;
                        concurrentHashMap.remove(l4, concurrentHashMap3);
                        concurrentHashMap2.remove(l4);
                        break;
                    }
                    j4 = 0;
                } while (((AtomicLong) it3.next()).get() == 0);
            } else {
                j4 = 0;
            }
            j10 = j4;
        }
        return j11;
    }

    public final void d(String str, long j2, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.c;
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j2));
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap.putIfAbsent(Long.valueOf(j2), concurrentHashMap2);
            if (concurrentHashMap3 != null) {
                concurrentHashMap2 = concurrentHashMap3;
            }
        }
        concurrentHashMap2.put(str, str2);
    }

    public final void e(Context context) {
        if (context != null && this.f10757f.compareAndSet(false, true)) {
            this.f10758g = context.getApplicationContext();
            try {
                ((ScheduledThreadPoolExecutor) r8.e.h()).scheduleWithFixedDelay(new db.d(this, 16), 15000L, 15000L, TimeUnit.MILLISECONDS);
                v8.d.j("BizTrackDailyStats-Accum", "started, interval=15000ms");
            } catch (Throwable th) {
                this.f10757f.set(false);
                v8.d.d(5, "BizTrackDailyStats-Accum", "start failed", th);
            }
        }
    }

    public final void g(long j2) {
        if (this.d.addAndGet(j2) < 100) {
            return;
        }
        AtomicBoolean atomicBoolean = this.f10756e;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                r8.e.i(new a(this, 0));
            } catch (Throwable th) {
                atomicBoolean.set(false);
                v8.d.d(5, "BizTrackDailyStats-Accum", "submit immediate flush failed", th);
            }
        }
    }
}
