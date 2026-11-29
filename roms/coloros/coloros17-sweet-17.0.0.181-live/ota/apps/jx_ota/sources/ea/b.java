package ea;

import b9.e;
import com.coui.appcompat.progressbar.o;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.core.ratelimit.QuotaCheckResult$Status;
import com.oplus.drs.core.ratelimit.QuotaType;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import h9.g;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f8722a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile long f8723b = 0;
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public final ConcurrentHashMap d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f8724e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile long f8725f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile String f8726g = o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f8727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f8728i;

    public b(o oVar, e eVar) {
        this.f8727h = oVar;
        this.f8728i = eVar;
        k();
    }

    public static String a(String str, String str2, QuotaType quotaType) {
        return str + ":" + str2 + ":" + quotaType.name();
    }

    public static AtomicLong g(ConcurrentHashMap concurrentHashMap, String str) {
        AtomicLong atomicLong = (AtomicLong) concurrentHashMap.get(str);
        if (atomicLong != null) {
            return atomicLong;
        }
        synchronized (concurrentHashMap) {
            try {
                AtomicLong atomicLong2 = (AtomicLong) concurrentHashMap.get(str);
                if (atomicLong2 != null) {
                    return atomicLong2;
                }
                AtomicLong atomicLong3 = new AtomicLong(0L);
                concurrentHashMap.put(str, atomicLong3);
                return atomicLong3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String o() {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        return String.format(Locale.US, "%04d%02d%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
    }

    public final a b(int i9, String str) {
        if (str == null || str.isEmpty() || i9 <= 0 || q8.a.c == ChannelMode.STANDALONE) {
            return null;
        }
        String strO = o();
        if (!strO.equals(this.f8726g)) {
            l(strO);
        }
        QuotaType quotaType = QuotaType.INGEST;
        String strA = a(strO, str, quotaType);
        if (this.d.containsKey(strA)) {
            return a.a(str, 0L, 0L);
        }
        long j2 = ((long) i9) * 1024;
        AtomicLong atomicLong = (AtomicLong) this.f8724e.get(strA);
        if (atomicLong != null && atomicLong.get() > j2) {
            atomicLong.addAndGet(-j2);
            return null;
        }
        long jI = i(str);
        long j3 = j(strO, str, quotaType);
        if (j2 + j3 > jI) {
            this.d.put(a(strO, str, quotaType), Long.valueOf(System.currentTimeMillis()));
            return a.a(str, j3, jI);
        }
        double d = jI - j3;
        if (d <= jI * 0.8d) {
            return null;
        }
        g(this.f8724e, a(strO, str, quotaType)).set((long) (d * 0.8d));
        return null;
    }

    public final void c(long j2, long j3) {
        if (j2 > this.f8722a || j3 > this.f8723b) {
            String strO = o();
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                String str = (String) ((Map.Entry) it.next()).getKey();
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length == 3) {
                    if (strArrSplit[0].equals(strO)) {
                        String str2 = strArrSplit[1];
                        String str3 = strArrSplit[2];
                        QuotaType quotaType = QuotaType.INGEST;
                        if (!quotaType.name().equals(str3)) {
                            quotaType = QuotaType.UPLOAD;
                        }
                        long j4 = j(strO, str2, quotaType);
                        long jI = "__GLOBAL__".equals(str2) ? j3 : i(str2);
                        if (j4 < jI) {
                            it.remove();
                            d.j("RateLimitManager", "refreshExceededCache: removed " + str + ", used=" + j4 + ", limit=" + jI);
                        }
                    } else {
                        it.remove();
                    }
                }
            }
        }
        this.f8722a = j2;
        this.f8723b = j3;
    }

    public final a d(String str, long j2) {
        if (q8.a.c == ChannelMode.STANDALONE) {
            return new a(QuotaCheckResult$Status.ALLOWED, null, Long.MAX_VALUE);
        }
        QuotaType quotaType = QuotaType.INGEST;
        String strO = o();
        if (!strO.equals(this.f8726g)) {
            l(strO);
        }
        long jI = i(str);
        long jH = h();
        c(i(null), jH);
        String strO2 = o();
        ConcurrentHashMap concurrentHashMap = this.d;
        long j3 = j(strO2, "__GLOBAL__", quotaType);
        if (j2 > 0 && j3 + j2 > jH) {
            concurrentHashMap.put(a(strO2, "__GLOBAL__", quotaType), Long.valueOf(System.currentTimeMillis()));
            return a.b(j3, jH);
        }
        if (j2 > 0) {
            long j4 = j(strO2, str, quotaType);
            if (j4 + j2 > jI) {
                concurrentHashMap.put(a(strO2, str, quotaType), Long.valueOf(System.currentTimeMillis()));
                return a.a(str, j4, jI);
            }
        }
        return new a(QuotaCheckResult$Status.ALLOWED, null, Math.max(0L, (jH - j(strO2, "__GLOBAL__", quotaType)) - Math.max(0L, j2)));
    }

    public final a e(String str, long j2) {
        if (j2 <= 0) {
            return new a(QuotaCheckResult$Status.ALLOWED, null, Long.MAX_VALUE);
        }
        String strO = o();
        if (!strO.equals(this.f8726g)) {
            l(strO);
        }
        QuotaType quotaType = QuotaType.UPLOAD;
        if (this.d.containsKey(a(strO, "__GLOBAL__", quotaType))) {
            return a.b(0L, 0L);
        }
        if (str != null) {
            String strA = a(strO, str, quotaType);
            if (this.d.containsKey(strA)) {
                return a.a(str, 0L, 0L);
            }
            AtomicLong atomicLong = (AtomicLong) this.f8724e.get(strA);
            if (atomicLong != null && atomicLong.get() > j2) {
                atomicLong.addAndGet(-j2);
                return new a(QuotaCheckResult$Status.ALLOWED, null, atomicLong.get());
            }
        }
        long jH = h();
        long jI = i(str);
        c(i(null), jH);
        String strA2 = a(strO, "__GLOBAL__", quotaType);
        long j3 = j(strO, "__GLOBAL__", quotaType);
        long j4 = j3 + j2;
        ConcurrentHashMap concurrentHashMap = this.d;
        if (j4 > jH) {
            concurrentHashMap.put(strA2, Long.valueOf(System.currentTimeMillis()));
            return a.b(j3, jH);
        }
        double d = jH - j3;
        double d10 = jH * 0.8d;
        ConcurrentHashMap concurrentHashMap2 = this.f8724e;
        if (d > d10) {
            g(concurrentHashMap2, strA2).set((long) (d * 0.8d));
        }
        if (str != null) {
            String strA3 = a(strO, str, quotaType);
            long j10 = j(strO, str, quotaType);
            if (j2 + j10 > jI) {
                concurrentHashMap.put(strA3, Long.valueOf(System.currentTimeMillis()));
                return a.a(str, j10, jI);
            }
            double d11 = jI - j10;
            if (d11 > jI * 0.8d) {
                g(concurrentHashMap2, strA3).set((long) (d11 * 0.8d));
            }
        }
        return new a(QuotaCheckResult$Status.ALLOWED, null, Long.MAX_VALUE);
    }

    public final synchronized void f() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                int i9 = 0;
                for (Map.Entry entry : this.c.entrySet()) {
                    String[] strArrSplit = ((String) entry.getKey()).split(":");
                    if (strArrSplit.length == 3) {
                        this.f8727h.k(QuotaType.valueOf(strArrSplit[2]).ordinal(), ((AtomicLong) entry.getValue()).get(), strArrSplit[0], strArrSplit[1]);
                        i9++;
                    }
                }
                this.f8725f = System.currentTimeMillis();
                d.j("RateLimitManager", "flushToDisk: " + i9 + " counters in " + (this.f8725f - jCurrentTimeMillis) + "ms");
            } catch (Exception e3) {
                d.d(5, "RateLimitManager", "flushToDisk error", e3);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final long h() {
        MinCommonConfig minCommonConfig;
        Integer quotaGlobalMB;
        e eVar = this.f8728i;
        if (eVar == null || (minCommonConfig = eVar.f2627g) == null || (quotaGlobalMB = minCommonConfig.getQuotaGlobalMB()) == null || quotaGlobalMB.intValue() <= 0) {
            return 157286400L;
        }
        return ((long) quotaGlobalMB.intValue()) * 1048576;
    }

    public final long i(String str) {
        MinCommonConfig minCommonConfig;
        int iIntValue;
        Map<String, Integer> quotaPerAppMBMap;
        Integer num;
        e eVar = this.f8728i;
        if (eVar == null || (minCommonConfig = eVar.f2627g) == null) {
            return 12582912L;
        }
        if (str == null || (quotaPerAppMBMap = minCommonConfig.getQuotaPerAppMBMap()) == null || (num = quotaPerAppMBMap.get(str)) == null || num.intValue() <= 0) {
            Integer defaultQuotaPerAppMB = minCommonConfig.getDefaultQuotaPerAppMB();
            if (defaultQuotaPerAppMB == null || defaultQuotaPerAppMB.intValue() <= 0) {
                return 12582912L;
            }
            iIntValue = defaultQuotaPerAppMB.intValue();
        } else {
            iIntValue = num.intValue();
        }
        return ((long) iIntValue) * 1048576;
    }

    public final long j(String str, String str2, QuotaType quotaType) {
        AtomicLong atomicLong = (AtomicLong) this.c.get(a(str, str2, quotaType));
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public final void k() {
        try {
            String strO = o();
            ArrayList<g> arrayListE = this.f8727h.e(strO);
            for (g gVar : arrayListE) {
                this.c.put(a(gVar.f9615a, gVar.f9616b, QuotaType.values()[gVar.c]), new AtomicLong(gVar.d));
            }
            d.j("RateLimitManager", "initCacheFromDb: loaded " + arrayListE.size() + " counters for " + strO);
            m(strO);
        } catch (Exception e3) {
            d.d(5, "RateLimitManager", "initCacheFromDb error", e3);
        }
    }

    public final synchronized void l(String str) {
        if (str.equals(this.f8726g)) {
            return;
        }
        d.j("RateLimitManager", "onDateChanged: " + this.f8726g + " -> " + str);
        f();
        this.d.clear();
        this.f8724e.clear();
        this.c.clear();
        this.f8726g = str;
        k();
    }

    public final void m(String str) {
        long jH = h();
        int i9 = 0;
        for (Map.Entry entry : this.c.entrySet()) {
            String str2 = (String) entry.getKey();
            long j2 = ((AtomicLong) entry.getValue()).get();
            String[] strArrSplit = str2.split(":");
            if (strArrSplit.length == 3 && strArrSplit[0].equals(str)) {
                String str3 = strArrSplit[1];
                long jI = "__GLOBAL__".equals(str3) ? jH : i(str3);
                if (j2 >= jI) {
                    this.d.put(str2, Long.valueOf(System.currentTimeMillis()));
                    i9++;
                    d.j("RateLimitManager", "rebuildExceededCache: marked exceeded " + str2 + ", used=" + j2 + ", limit=" + jI);
                }
            }
        }
        if (i9 > 0) {
            d.j("RateLimitManager", "rebuildExceededCache: rebuilt " + i9 + " exceeded entries");
        }
    }

    public final void n(String str, long j2, QuotaType quotaType) {
        if (j2 <= 0) {
            return;
        }
        String strO = o();
        if (!strO.equals(this.f8726g)) {
            l(strO);
        }
        String strO2 = o();
        g(this.c, a(strO2, "__GLOBAL__", quotaType)).addAndGet(j2);
        if (str != null) {
            g(this.c, a(strO2, str, quotaType)).addAndGet(j2);
        }
        if (System.currentTimeMillis() - this.f8725f >= (q8.a.c == ChannelMode.STANDALONE ? 60000L : 300000L)) {
            f();
        }
    }
}
