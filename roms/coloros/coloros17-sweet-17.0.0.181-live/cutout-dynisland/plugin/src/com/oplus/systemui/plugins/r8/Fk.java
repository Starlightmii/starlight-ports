package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Fk {
    public static final long f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final ScheduledExecutorService j;
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public volatile long d = f;
    public final com.oplus.systemui.livealert.seedling.origin.q e = new com.oplus.systemui.livealert.seedling.origin.q(4, this);

    static {
        TimeUnit timeUnit = TimeUnit.HOURS;
        f = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        g = timeUnit2.toMillis(30L);
        h = timeUnit.toMillis(2L);
        i = timeUnit2.toMillis(1L);
        j = Executors.newSingleThreadScheduledExecutor(new Ij(1));
    }

    public static String a(Fk fk, Ck ck) {
        fk.getClass();
        if (d(ck.i)) {
            return ck.i;
        }
        if (d(ck.h)) {
            return ck.h;
        }
        return null;
    }

    public static boolean d(String str) {
        return (TextUtils.isEmpty(str) || "0000".equals(str)) ? false : true;
    }

    public static void f(Ck ck) {
        ArrayList arrayList = new ArrayList(Math.max(ck.j != null ? ck.j.size() : 0, 0));
        ArrayList arrayList2 = new ArrayList(Math.max(ck.j != null ? ck.j.size() : 0, 0));
        if (ck.j != null) {
            for (Map.Entry entry : ck.j.entrySet()) {
                if (entry != null && entry.getValue() != null && !TextUtils.isEmpty((CharSequence) entry.getKey())) {
                    Ek ek = (Ek) entry.getValue();
                    boolean z = ek.a;
                    int i2 = !z ? 1 : 0;
                    boolean z2 = ek.b;
                    int i3 = !z2 ? 1 : 0;
                    if (z || z2) {
                        StringBuilder sb = new StringBuilder();
                        com.heytap.log.a.y(sb, (String) entry.getKey(), "|", i2, "|");
                        sb.append(i3);
                        arrayList.add(sb.toString());
                    }
                    if (ek.c == 2) {
                        arrayList2.add((String) entry.getKey());
                    }
                }
            }
        }
        ck.k = AbstractC0594uc.g(arrayList);
        ck.l = AbstractC0594uc.g(arrayList2);
    }

    public static void g(int i2, String str, String str2) {
        String strA;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0230ha c0230ha = new C0230ha();
            c0230ha.a = str;
            c0230ha.b = "sdk_prefilter";
            c0230ha.c = str2;
            c0230ha.d = jCurrentTimeMillis;
            c0230ha.e = str2 + "|" + i2;
            Context context = AbstractC0423o8.U0;
            if (context != null && (strA = c0230ha.a()) != null && !strA.isEmpty()) {
                Ti.d(context).j(strA.getBytes(StandardCharsets.UTF_8));
            }
            AbstractC0594uc.m("DRS_SDK_COMMON_SdkRuleManager", "reportFiltered: appId=" + str + ", reason=" + str2 + ", count=" + i2);
        } catch (Throwable th) {
            StringBuilder sbM = AbstractC0517rj.m("reportFiltered failed: appId=", str, ", reason=", str2, ", error=");
            sbM.append(th.getMessage());
            AbstractC0594uc.K("DRS_SDK_COMMON_SdkRuleManager", sbM.toString());
        }
    }

    public final void b(Ck ck, String str, String str2) {
        JSONObject jSONObject = new JSONObject(str2);
        ck.f = jSONObject.optBoolean("prefilterEnabled", true);
        int i2 = 0;
        ck.g = jSONObject.optBoolean("debugMode", false);
        ck.d = jSONObject.optInt("eventVersion", 0);
        ck.e = jSONObject.optInt("sampleVersion", 0);
        if (jSONObject.has("ruleSyncIntervalMs")) {
            long jOptLong = jSONObject.optLong("ruleSyncIntervalMs", 0L);
            if (jOptLong > 0) {
                long jMax = Math.max(g, jOptLong);
                if (jMax != this.d) {
                    long j2 = this.d;
                    this.d = jMax;
                    AbstractC0594uc.m("DRS_SDK_COMMON_SdkRuleManager", "ruleSyncIntervalMs updated: old=" + j2 + ", new=" + jMax);
                    long j3 = this.d;
                    for (Ck ck2 : this.a.values()) {
                        if (ck2 != null) {
                            synchronized (ck2) {
                                try {
                                    if (ck2.r != null) {
                                        ck2.r.cancel(false);
                                        ck2.r = null;
                                    }
                                    ck2.r = j.scheduleWithFixedDelay(new Ak(this, ck2, 2), j3, j3, TimeUnit.MILLISECONDS);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!ck.f) {
            ck.j = Collections.EMPTY_MAP;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            boolean z = !zIsEmpty;
            if (!zIsEmpty) {
                ck.h = str;
            }
            f(ck);
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", "applySnapshot: prefilter disabled, appId=" + ck.a + ", duidUpdated=" + z);
            return;
        }
        if (jSONObject.optBoolean("notModified", false)) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str);
            boolean z2 = !zIsEmpty2;
            if (!zIsEmpty2) {
                ck.h = str;
            }
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", "applySnapshot: notModified, appId=" + ck.a + ", duidUpdated=" + z2 + ", lastSyncedDuidValid=" + d(ck.h));
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rules");
        int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
        HashMap map = new HashMap(length);
        if (jSONArrayOptJSONArray != null) {
            int i3 = 0;
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("eventGroup", "");
                    String strOptString2 = jSONObjectOptJSONObject.optString("eventId", "");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        int iOptInt = jSONObjectOptJSONObject.optInt("statusDecision", 1);
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("samplingDecision", 1);
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("uploadType", -1);
                        if (iOptInt == 1 && iOptInt2 == 1 && iOptInt3 < 0) {
                            i3++;
                        } else {
                            Ek ek = new Ek();
                            ek.c = -1;
                            ek.a = iOptInt == 0;
                            ek.b = iOptInt2 == 0;
                            ek.c = iOptInt3;
                            StringBuilder sb = new StringBuilder();
                            if (strOptString == null) {
                                strOptString = "";
                            }
                            sb.append(strOptString);
                            sb.append("#");
                            if (strOptString2 == null) {
                                strOptString2 = "";
                            }
                            sb.append(strOptString2);
                            map.put(sb.toString(), ek);
                        }
                    }
                }
            }
            i2 = i3;
        }
        ck.j = map.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(map);
        boolean zIsEmpty3 = TextUtils.isEmpty(str);
        boolean z3 = !zIsEmpty3;
        if (!zIsEmpty3) {
            ck.h = str;
        }
        f(ck);
        StringBuilder sb2 = new StringBuilder("applySnapshot: appId=");
        com.heytap.log.a.y(sb2, ck.a, ", totalFromServer=", length, ", loadedRules=");
        sb2.append(map.size());
        sb2.append(", skippedAllAllow=");
        sb2.append(i2);
        sb2.append(", requestDuidValid=");
        sb2.append(d(str));
        sb2.append(", duidUpdated=");
        sb2.append(z3);
        sb2.append(", lastSyncedDuidValid=");
        sb2.append(d(ck.h));
        AbstractC0594uc.m("DRS_SDK_COMMON_SdkRuleManager", sb2.toString());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036 A[PHI: r0
      0x0036: PHI (r0v15 com.oplus.systemui.plugins.r8.Ck) = (r0v5 com.oplus.systemui.plugins.r8.Ck), (r0v6 com.oplus.systemui.plugins.r8.Ck) binds: [B:14:0x0034, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    public final void c(Context context, String str) {
        Ck ck;
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (this.b.compareAndSet(false, true)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.oplus.framework.network.drs.action.DEBUG_MODE_CHANGED");
            context.registerReceiver(this.e, intentFilter, 2);
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        Ck ck2 = (Ck) concurrentHashMap.get(str);
        if (ck2 != null) {
            ck = ck2;
        } else {
            ck2 = new Ck(str);
            ck = (Ck) concurrentHashMap.putIfAbsent(str, ck2);
            if (ck == null) {
                ck = ck2;
            }
        }
        if (ck.b.compareAndSet(false, true)) {
            StringBuilder sbO = com.heytap.log.a.o("init rule manager state, appId=", str, ", appStateCount=");
            sbO.append(this.a.size());
            AbstractC0594uc.m("DRS_SDK_COMMON_SdkRuleManager", sbO.toString());
            if (ck.c.compareAndSet(false, true)) {
                j.execute(new Ak(this, ck, 0));
            }
            long j2 = this.d;
            synchronized (ck) {
                try {
                    if (ck.r == null) {
                        ck.r = j.scheduleWithFixedDelay(new Ak(this, ck, 1), j2, j2, TimeUnit.MILLISECONDS);
                        AbstractC0594uc.m("DRS_SDK_COMMON_SdkRuleManager", "schedulePeriodicSync appId=" + ck.a + ", intervalMs=" + j2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.c.compareAndSet(false, true)) {
                M2 m2 = new M2(7, this);
                long j3 = i;
                j.scheduleWithFixedDelay(m2, j3, j3, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final void e(Ck ck) {
        boolean z;
        synchronized (ck) {
            if (ck.n) {
                z = true;
            } else {
                z = false;
                ck.m = false;
            }
        }
        if (z) {
            i(ck);
        }
    }

    public final void h(Ck ck, String str, boolean z, String str2) {
        boolean z2;
        if (TextUtils.isEmpty(ck.a)) {
            return;
        }
        synchronized (ck) {
            try {
                ck.o = str;
                z2 = false;
                ck.p = ck.p || z;
                ck.q = str2;
                if (ck.m) {
                    ck.n = true;
                } else {
                    ck.m = true;
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            i(ck);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x001f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(com.oplus.systemui.plugins.r8.Ck r8) throws java.lang.Throwable {
        /*
            r7 = this;
            monitor-enter(r8)
            java.lang.String r3 = r8.o     // Catch: java.lang.Throwable -> L1a
            boolean r4 = r8.p     // Catch: java.lang.Throwable -> L1a
            java.lang.String r5 = r8.q     // Catch: java.lang.Throwable -> L1a
            r0 = 0
            r8.n = r0     // Catch: java.lang.Throwable -> L1a
            r8.p = r0     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L1a
            java.util.concurrent.ScheduledExecutorService r6 = com.oplus.systemui.plugins.r8.Fk.j
            com.oplus.systemui.plugins.r8.Bk r0 = new com.oplus.systemui.plugins.r8.Bk
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r6.execute(r0)
            return
        L1a:
            r0 = move-exception
            r2 = r8
        L1c:
            r7 = r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r7
        L1f:
            r0 = move-exception
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.r8.Fk.i(com.oplus.systemui.plugins.r8.Ck):void");
    }

    public final boolean j(String str, String str2, String str3, String str4) {
        long j2;
        boolean z;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            StringBuilder sbM = AbstractC0517rj.m("shouldUpload: pass, empty params, appId=", str, ", group=", str2, ", eventId=");
            sbM.append(str3);
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", sbM.toString());
            return true;
        }
        Ck ck = (Ck) this.a.get(str);
        if (ck == null) {
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, no state for appId=" + str);
            return true;
        }
        if (d(str4)) {
            ck.i = str4;
        }
        if (ck.g) {
            StringBuilder sbM2 = AbstractC0517rj.m("shouldUpload: pass, DRS debugMode active, appId=", str, ", group=", str2, ", eventId=");
            sbM2.append(str3);
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", sbM2.toString());
            return true;
        }
        if (!ck.f) {
            StringBuilder sbM3 = AbstractC0517rj.m("shouldUpload: pass, prefilter disabled, appId=", str, ", group=", str2, ", eventId=");
            sbM3.append(str3);
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", sbM3.toString());
            return true;
        }
        Map map = ck.j;
        StringBuilder sb = new StringBuilder();
        sb.append(str2 == null ? "" : str2);
        sb.append("#");
        sb.append(str3 != null ? str3 : "");
        Ek ek = (Ek) map.get(sb.toString());
        if (ek == null) {
            StringBuilder sbM4 = AbstractC0517rj.m("shouldUpload: pass, rule not found, appId=", str, ", group=", str2, ", eventId=");
            sbM4.append(str3);
            sbM4.append(", ruleMapSize=");
            sbM4.append(map.size());
            sbM4.append(", duidValid=");
            sbM4.append(d(str4));
            sbM4.append(", lastSyncedDuidValid=");
            sbM4.append(d(ck.h));
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", sbM4.toString());
            return true;
        }
        boolean z2 = false;
        if (ek.a) {
            StringBuilder sbM5 = AbstractC0517rj.m("shouldUpload: DROP by statusDecision, appId=", str, ", group=", str2, ", eventId=");
            sbM5.append(str3);
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", sbM5.toString());
            ck.u.incrementAndGet();
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (ck) {
            try {
                long j3 = jCurrentTimeMillis - ck.s;
                j2 = h;
                if (j3 >= j2) {
                    ck.s = jCurrentTimeMillis;
                    ck.t = 0;
                    z = false;
                } else {
                    z = ck.t >= 3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            StringBuilder sbM6 = AbstractC0517rj.m("shouldUpload: pass, duid sampling suppressed, appId=", str, ", group=", str2, ", eventId=");
            sbM6.append(str3);
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", sbM6.toString());
            return true;
        }
        if (!d(str4)) {
            StringBuilder sbM7 = AbstractC0517rj.m("shouldUpload: pass, duid is empty or invalid, appId=", str, ", group=", str2, ", eventId=");
            sbM7.append(str3);
            sbM7.append(", dropBySampling=");
            sbM7.append(ek.b);
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", sbM7.toString());
            return true;
        }
        if (TextUtils.equals(str4, ck.h)) {
            if (!ek.b) {
                StringBuilder sbM8 = AbstractC0517rj.m("shouldUpload: pass, rule allows, appId=", str, ", group=", str2, ", eventId=");
                sbM8.append(str3);
                AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", sbM8.toString());
                return true;
            }
            StringBuilder sbM9 = AbstractC0517rj.m("shouldUpload: DROP by samplingDecision, appId=", str, ", group=", str2, ", eventId=");
            sbM9.append(str3);
            sbM9.append(", duidValid=");
            sbM9.append(d(str4));
            AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", sbM9.toString());
            ck.v.incrementAndGet();
            return false;
        }
        StringBuilder sbM10 = AbstractC0517rj.m("shouldUpload: pass, duid mismatch, appId=", str, ", group=", str2, ", eventId=");
        sbM10.append(str3);
        sbM10.append(", duidValid=");
        sbM10.append(d(str4));
        sbM10.append(", lastSyncedDuidValid=");
        sbM10.append(d(ck.h));
        AbstractC0594uc.f("DRS_SDK_COMMON_SdkRuleManager", sbM10.toString());
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (ck) {
            try {
                if (jCurrentTimeMillis2 - ck.s >= j2) {
                    ck.s = jCurrentTimeMillis2;
                    ck.t = 0;
                }
                int i2 = ck.t;
                if (i2 >= 3) {
                    AbstractC0594uc.K("DRS_SDK_COMMON_SdkRuleManager", "duid change full sync suppressed, appId=" + ck.a + ", duidValid=" + d(str4) + ", syncCount=" + ck.t + ", windowMs=" + j2);
                } else {
                    ck.t = i2 + 1;
                    AbstractC0594uc.m("DRS_SDK_COMMON_SdkRuleManager", "duid change full sync granted, appId=" + ck.a + ", duidValid=" + d(str4) + ", syncCount=" + ck.t + ", windowMs=" + j2);
                    z2 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z2 || TextUtils.isEmpty(str)) {
            return true;
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        Ck ck2 = (Ck) concurrentHashMap.get(str);
        if (ck2 == null) {
            ck2 = new Ck(str);
            Ck ck3 = (Ck) concurrentHashMap.putIfAbsent(str, ck2);
            if (ck3 != null) {
                ck2 = ck3;
            }
        }
        h(ck2, str4, true, "duid_changed");
        return true;
    }
}
