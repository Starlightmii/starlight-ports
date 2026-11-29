package va;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.appcompat.app.z;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.core.provider.DrsTrackProvider;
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
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f13442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f13443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f13444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ScheduledExecutorService f13445h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f13446a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f13447b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final z d = new z(this, 5);

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f13442e = timeUnit.toMillis(30L);
        f13443f = TimeUnit.HOURS.toMillis(2L);
        f13444g = timeUnit.toMillis(1L);
        f13445h = Executors.newSingleThreadScheduledExecutor(new com.oplus.ota.enterprise.download.c(4));
    }

    public static void a(c cVar, String str, String str2) {
        int i9;
        JSONObject jSONObject = new JSONObject(str2);
        cVar.f13423f = jSONObject.optBoolean("prefilterEnabled", true);
        cVar.f13424g = jSONObject.optBoolean("debugMode", false);
        cVar.d = jSONObject.optInt(DrsTrackProvider.ARG_EVENT_VERSION, 0);
        cVar.f13422e = jSONObject.optInt(DrsTrackProvider.ARG_SAMPLE_VERSION, 0);
        if (!cVar.f13423f) {
            cVar.f13427j = Collections.emptyMap();
            boolean zIsEmpty = TextUtils.isEmpty(str);
            boolean z10 = !zIsEmpty;
            if (!zIsEmpty) {
                cVar.f13425h = str;
            }
            cVar.f13428k = true;
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "applySnapshot: prefilter disabled, appId=%s, duidUpdated=%s", cVar.f13420a, Boolean.valueOf(z10));
            return;
        }
        if (jSONObject.optBoolean("notModified", false)) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str);
            boolean z11 = !zIsEmpty2;
            if (!zIsEmpty2) {
                cVar.f13425h = str;
            }
            cVar.f13428k = true;
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "applySnapshot: notModified, appId=%s, duidUpdated=%s, lastSyncedDuid=%s", cVar.f13420a, Boolean.valueOf(z11), g(cVar.f13425h));
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rules");
        int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
        HashMap map = new HashMap(length);
        if (jSONArrayOptJSONArray != null) {
            int i10 = 0;
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("eventGroup", "");
                    String strOptString2 = jSONObjectOptJSONObject.optString(DcsCompatEventConverter.EVT_EVENT_ID, "");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        int iOptInt = jSONObjectOptJSONObject.optInt("statusDecision", 1);
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("samplingDecision", 1);
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("uploadType", -1);
                        if (iOptInt == 1 && iOptInt2 == 1 && iOptInt3 < 0) {
                            i10++;
                        } else {
                            e eVar = new e();
                            eVar.c = -1;
                            eVar.f13440a = iOptInt == 0;
                            eVar.f13441b = iOptInt2 == 0;
                            eVar.c = iOptInt3;
                            map.put(b(strOptString, strOptString2), eVar);
                        }
                    }
                }
            }
            i9 = i10;
        } else {
            i9 = 0;
        }
        cVar.f13427j = map.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(map);
        boolean zIsEmpty3 = TextUtils.isEmpty(str);
        boolean z12 = !zIsEmpty3;
        if (!zIsEmpty3) {
            cVar.f13425h = str;
        }
        cVar.f13428k = true;
        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "applySnapshot: appId=%s, totalFromServer=%s, loadedRules=%s, skippedAllAllow=%s, requestDuid=%s, duidUpdated=%s, lastSyncedDuid=%s", cVar.f13420a, Integer.valueOf(length), Integer.valueOf(map.size()), Integer.valueOf(i9), g(str), Boolean.valueOf(z12), g(cVar.f13425h));
    }

    public static String b(String str, String str2) {
        return dc.a.e(str, "#", str2);
    }

    public static String d(c cVar) {
        if (f(cVar.f13426i)) {
            return cVar.f13426i;
        }
        if (f(cVar.f13425h)) {
            return cVar.f13425h;
        }
        try {
            Context context = a8.e.c;
            if (context != null) {
                String strE = com.oplus.drs.rom.sdk.comm.util.c.e(context);
                if (f(strE)) {
                    return strE;
                }
            }
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_SdkRuleManager", "getBestEffortDuid fallback failed: %s", null, th.getMessage());
        }
        return null;
    }

    public static boolean f(String str) {
        return (TextUtils.isEmpty(str) || "0000".equals(str)) ? false : true;
    }

    public static String g(String str) {
        if (TextUtils.isEmpty(str)) {
            return "(empty)";
        }
        if (str.length() <= 8) {
            return str;
        }
        return "***" + str.substring(str.length() - 8);
    }

    public static void i(int i9, String str, String str2) {
        try {
            t9.a aVar = new t9.a(str, "sdk_prefilter", str2, System.currentTimeMillis(), str2 + "|" + i9);
            ra.a.m().getClass();
            ra.a.u(aVar);
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "reportFiltered: appId=%s, reason=%s, count=%s", str, str2, Integer.valueOf(i9));
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_SdkRuleManager", "reportFiltered failed: appId=%s, reason=%s, error=%s", null, str, str2, th.getMessage());
        }
    }

    public final int c() {
        int size = 0;
        for (c cVar : this.f13446a.values()) {
            if (cVar != null && cVar.f13427j != null) {
                size = cVar.f13427j.size() + size;
            }
        }
        return size;
    }

    public final void e(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (this.f13447b.compareAndSet(false, true)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.oplus.framework.network.drs.action.EVENT_RULES_UPDATED");
            intentFilter.addAction("com.oplus.framework.network.drs.action.DEBUG_MODE_CHANGED");
            context.registerReceiver(this.d, intentFilter, 2);
        }
        ConcurrentHashMap concurrentHashMap = this.f13446a;
        c cVar = (c) concurrentHashMap.get(str);
        if (cVar == null) {
            cVar = new c(str);
            c cVar2 = (c) concurrentHashMap.putIfAbsent(str, cVar);
            if (cVar2 != null) {
                cVar = cVar2;
            }
        }
        if (cVar.f13421b.compareAndSet(false, true)) {
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "init rule manager state, appId=%s, appStateCount=%s", str, Integer.valueOf(this.f13446a.size()));
            if (cVar.c.compareAndSet(false, true)) {
                f13445h.execute(new b(this, cVar, 0));
            }
            if (cVar.f13434q == null) {
                synchronized (cVar) {
                    try {
                        if (cVar.f13434q == null) {
                            ScheduledExecutorService scheduledExecutorService = f13445h;
                            b bVar = new b(this, cVar, 1);
                            long j2 = f13442e;
                            cVar.f13434q = scheduledExecutorService.scheduleWithFixedDelay(bVar, j2, j2, TimeUnit.MILLISECONDS);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (this.c.compareAndSet(false, true)) {
                db.d dVar = new db.d(this, 27);
                long j3 = f13444g;
                f13445h.scheduleWithFixedDelay(dVar, j3, j3, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final void h(c cVar) {
        boolean z10;
        synchronized (cVar) {
            if (cVar.f13430m) {
                z10 = true;
            } else {
                z10 = false;
                cVar.f13429l = false;
            }
        }
        if (z10) {
            k(cVar);
        }
    }

    public final void j(c cVar, String str, boolean z10, String str2) {
        boolean z11;
        if (TextUtils.isEmpty(cVar.f13420a)) {
            return;
        }
        synchronized (cVar) {
            try {
                cVar.f13431n = str;
                z11 = false;
                cVar.f13432o = cVar.f13432o || z10;
                cVar.f13433p = str2;
                if (cVar.f13429l) {
                    cVar.f13430m = true;
                } else {
                    cVar.f13429l = true;
                    z11 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z11) {
            k(cVar);
        }
    }

    public final void k(c cVar) {
        String str;
        boolean z10;
        String str2;
        synchronized (cVar) {
            str = cVar.f13431n;
            z10 = cVar.f13432o;
            str2 = cVar.f13433p;
            cVar.f13430m = false;
            cVar.f13432o = false;
        }
        f13445h.execute(new db.c(this, cVar, str, z10, str2, 2));
    }

    public final boolean l(String str, String str2, String str3, String str4) {
        long j2;
        boolean z10;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, empty params, appId=%s, group=%s, eventId=%s", str, str2, str3);
            return true;
        }
        c cVar = (c) this.f13446a.get(str);
        if (cVar == null) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, no state for appId=%s", str);
            return true;
        }
        if (f(str4)) {
            cVar.f13426i = str4;
        }
        if (cVar.f13424g) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, DRS debugMode active, appId=%s, group=%s, eventId=%s", str, str2, str3);
            return true;
        }
        if (!cVar.f13423f) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, prefilter disabled, appId=%s, group=%s, eventId=%s", str, str2, str3);
            return true;
        }
        Map map = cVar.f13427j;
        e eVar = (e) map.get(b(str2, str3));
        if (eVar == null) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, rule not found, appId=%s, group=%s, eventId=%s, ruleMapSize=%s, duid=%s, lastSyncedDuid=%s", str, str2, str3, Integer.valueOf(map.size()), g(str4), g(cVar.f13425h));
            return true;
        }
        boolean z11 = false;
        if (eVar.f13440a) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: DROP by statusDecision, appId=%s, group=%s, eventId=%s", str, str2, str3);
            cVar.f13437t.incrementAndGet();
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (cVar) {
            try {
                long j3 = jCurrentTimeMillis - cVar.f13435r;
                j2 = f13443f;
                if (j3 >= j2) {
                    cVar.f13435r = jCurrentTimeMillis;
                    cVar.f13436s = 0;
                    z10 = false;
                } else {
                    z10 = cVar.f13436s >= 3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, duid sampling suppressed, appId=%s, group=%s, eventId=%s", str, str2, str3);
            return true;
        }
        if (!f(str4)) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, duid is empty or invalid, appId=%s, group=%s, eventId=%s, duid=%s, dropBySampling=%s", str, str2, str3, g(str4), Boolean.valueOf(eVar.f13441b));
            return true;
        }
        if (TextUtils.equals(str4, cVar.f13425h)) {
            if (!eVar.f13441b) {
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, rule allows, appId=%s, group=%s, eventId=%s", str, str2, str3);
                return true;
            }
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: DROP by samplingDecision, appId=%s, group=%s, eventId=%s, duid=%s", str, str2, str3, g(str4));
            cVar.f13438u.incrementAndGet();
            return false;
        }
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, duid mismatch, appId=%s, group=%s, eventId=%s, duid=%s, lastSyncedDuid=%s", str, str2, str3, g(str4), g(cVar.f13425h));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (cVar) {
            try {
                if (jCurrentTimeMillis2 - cVar.f13435r >= j2) {
                    cVar.f13435r = jCurrentTimeMillis2;
                    cVar.f13436s = 0;
                }
                int i9 = cVar.f13436s;
                if (i9 >= 3) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_SdkRuleManager", "duid change full sync suppressed, appId=%s, duid=%s, syncCount=%s, windowMs=%s", null, cVar.f13420a, str4, Integer.valueOf(i9), Long.valueOf(j2));
                } else {
                    int i10 = i9 + 1;
                    cVar.f13436s = i10;
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "duid change full sync granted, appId=%s, duid=%s, syncCount=%s, windowMs=%s", cVar.f13420a, str4, Integer.valueOf(i10), Long.valueOf(j2));
                    z11 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11 && !TextUtils.isEmpty(str)) {
            ConcurrentHashMap concurrentHashMap = this.f13446a;
            c cVar2 = (c) concurrentHashMap.get(str);
            if (cVar2 == null) {
                cVar2 = new c(str);
                c cVar3 = (c) concurrentHashMap.putIfAbsent(str, cVar2);
                if (cVar3 != null) {
                    cVar2 = cVar3;
                }
            }
            j(cVar2, str4, true, "duid_changed");
        }
        return true;
    }
}
