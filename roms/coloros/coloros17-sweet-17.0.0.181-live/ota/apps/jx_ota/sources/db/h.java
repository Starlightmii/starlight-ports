package db;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.appcompat.app.z;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.core.provider.DrsTrackProvider;
import hg.k;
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
public final class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f8582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f8583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f8584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f8585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ScheduledExecutorService f8586j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f8587a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f8588b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public volatile long d = f8582f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f8589e = new z(this, 2);

    static {
        TimeUnit timeUnit = TimeUnit.HOURS;
        f8582f = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        f8583g = timeUnit2.toMillis(30L);
        f8584h = timeUnit.toMillis(2L);
        f8585i = timeUnit2.toMillis(1L);
        f8586j = Executors.newSingleThreadScheduledExecutor(new com.oplus.ota.enterprise.download.c(1));
    }

    public static String a(h hVar, e eVar) {
        hVar.getClass();
        if (d(eVar.f8565i)) {
            return eVar.f8565i;
        }
        if (d(eVar.f8564h)) {
            return eVar.f8564h;
        }
        return null;
    }

    public static boolean d(String str) {
        return (TextUtils.isEmpty(str) || "0000".equals(str)) ? false : true;
    }

    public static void f(e eVar) {
        ArrayList arrayList = new ArrayList(Math.max(eVar.f8566j != null ? eVar.f8566j.size() : 0, 0));
        ArrayList arrayList2 = new ArrayList(Math.max(eVar.f8566j != null ? eVar.f8566j.size() : 0, 0));
        if (eVar.f8566j != null) {
            for (Map.Entry entry : eVar.f8566j.entrySet()) {
                if (entry != null && entry.getValue() != null && !TextUtils.isEmpty((CharSequence) entry.getKey())) {
                    g gVar = (g) entry.getValue();
                    boolean z10 = gVar.f8580a;
                    int i9 = !z10 ? 1 : 0;
                    boolean z11 = gVar.f8581b;
                    int i10 = !z11 ? 1 : 0;
                    if (z10 || z11) {
                        arrayList.add(((String) entry.getKey()) + "|" + i9 + "|" + i10);
                    }
                    if (gVar.c == 2) {
                        arrayList2.add((String) entry.getKey());
                    }
                }
            }
        }
        eVar.f8567k = a8.e.m(arrayList);
        eVar.f8568l = a8.e.m(arrayList2);
    }

    public static void g(int i9, String str, String str2) {
        String strB;
        try {
            t9.a aVar = new t9.a(str, "sdk_prefilter", str2, System.currentTimeMillis(), str2 + "|" + i9);
            Context context = k.f9724a;
            if (context != null && (strB = aVar.b()) != null && !strB.isEmpty()) {
                cb.b.d(context).k(strB.getBytes(StandardCharsets.UTF_8));
            }
            a.a.C("DRS_SDK_COMMON_SdkRuleManager", "reportFiltered: appId=" + str + ", reason=" + str2 + ", count=" + i9);
        } catch (Throwable th) {
            StringBuilder sbL = dc.a.l("reportFiltered failed: appId=", str, ", reason=", str2, ", error=");
            sbL.append(th.getMessage());
            a.a.T("DRS_SDK_COMMON_SdkRuleManager", sbL.toString());
        }
    }

    public final void b(e eVar, String str, String str2) {
        long j2;
        JSONObject jSONObject = new JSONObject(str2);
        eVar.f8562f = jSONObject.optBoolean("prefilterEnabled", true);
        int i9 = 0;
        eVar.f8563g = jSONObject.optBoolean("debugMode", false);
        eVar.d = jSONObject.optInt(DrsTrackProvider.ARG_EVENT_VERSION, 0);
        eVar.f8561e = jSONObject.optInt(DrsTrackProvider.ARG_SAMPLE_VERSION, 0);
        if (jSONObject.has("ruleSyncIntervalMs")) {
            long jOptLong = jSONObject.optLong("ruleSyncIntervalMs", 0L);
            if (jOptLong > 0) {
                long jMax = Math.max(f8583g, jOptLong);
                if (jMax != this.d) {
                    long j3 = this.d;
                    this.d = jMax;
                    StringBuilder sbK = dc.a.k("ruleSyncIntervalMs updated: old=", j3, ", new=");
                    sbK.append(jMax);
                    a.a.C("DRS_SDK_COMMON_SdkRuleManager", sbK.toString());
                    long j4 = this.d;
                    for (e eVar2 : this.f8587a.values()) {
                        if (eVar2 != null) {
                            synchronized (eVar2) {
                                try {
                                    if (eVar2.f8574r != null) {
                                        eVar2.f8574r.cancel(false);
                                        eVar2.f8574r = null;
                                    }
                                    j2 = j4;
                                    eVar2.f8574r = f8586j.scheduleWithFixedDelay(new b(this, eVar2, 2), j4, j4, TimeUnit.MILLISECONDS);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            j4 = j2;
                        }
                    }
                }
            }
        }
        if (!eVar.f8562f) {
            eVar.f8566j = Collections.emptyMap();
            boolean zIsEmpty = TextUtils.isEmpty(str);
            boolean z10 = !zIsEmpty;
            if (!zIsEmpty) {
                eVar.f8564h = str;
            }
            f(eVar);
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", "applySnapshot: prefilter disabled, appId=" + eVar.f8559a + ", duidUpdated=" + z10);
            return;
        }
        if (jSONObject.optBoolean("notModified", false)) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str);
            boolean z11 = !zIsEmpty2;
            if (!zIsEmpty2) {
                eVar.f8564h = str;
            }
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", "applySnapshot: notModified, appId=" + eVar.f8559a + ", duidUpdated=" + z11 + ", lastSyncedDuidValid=" + d(eVar.f8564h));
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
                            g gVar = new g();
                            gVar.c = -1;
                            gVar.f8580a = iOptInt == 0;
                            gVar.f8581b = iOptInt2 == 0;
                            gVar.c = iOptInt3;
                            StringBuilder sb2 = new StringBuilder();
                            if (strOptString == null) {
                                strOptString = "";
                            }
                            sb2.append(strOptString);
                            sb2.append("#");
                            if (strOptString2 == null) {
                                strOptString2 = "";
                            }
                            sb2.append(strOptString2);
                            map.put(sb2.toString(), gVar);
                        }
                    }
                }
            }
            i9 = i10;
        }
        eVar.f8566j = map.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(map);
        boolean zIsEmpty3 = TextUtils.isEmpty(str);
        boolean z12 = !zIsEmpty3;
        if (!zIsEmpty3) {
            eVar.f8564h = str;
        }
        f(eVar);
        a.a.C("DRS_SDK_COMMON_SdkRuleManager", "applySnapshot: appId=" + eVar.f8559a + ", totalFromServer=" + length + ", loadedRules=" + map.size() + ", skippedAllAllow=" + i9 + ", requestDuidValid=" + d(str) + ", duidUpdated=" + z12 + ", lastSyncedDuidValid=" + d(eVar.f8564h));
    }

    public final void c(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (this.f8588b.compareAndSet(false, true)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.oplus.framework.network.drs.action.DEBUG_MODE_CHANGED");
            context.registerReceiver(this.f8589e, intentFilter, 2);
        }
        ConcurrentHashMap concurrentHashMap = this.f8587a;
        e eVar = (e) concurrentHashMap.get(str);
        if (eVar == null) {
            eVar = new e(str);
            e eVar2 = (e) concurrentHashMap.putIfAbsent(str, eVar);
            if (eVar2 != null) {
                eVar = eVar2;
            }
        }
        if (eVar.f8560b.compareAndSet(false, true)) {
            StringBuilder sbV = androidx.view.e.v("init rule manager state, appId=", str, ", appStateCount=");
            sbV.append(this.f8587a.size());
            a.a.C("DRS_SDK_COMMON_SdkRuleManager", sbV.toString());
            if (eVar.c.compareAndSet(false, true)) {
                f8586j.execute(new b(this, eVar, 0));
            }
            long j2 = this.d;
            synchronized (eVar) {
                try {
                    if (eVar.f8574r == null) {
                        eVar.f8574r = f8586j.scheduleWithFixedDelay(new b(this, eVar, 1), j2, j2, TimeUnit.MILLISECONDS);
                        a.a.C("DRS_SDK_COMMON_SdkRuleManager", "schedulePeriodicSync appId=" + eVar.f8559a + ", intervalMs=" + j2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.c.compareAndSet(false, true)) {
                d dVar = new d(this, 0);
                long j3 = f8585i;
                f8586j.scheduleWithFixedDelay(dVar, j3, j3, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final void e(e eVar) {
        boolean z10;
        synchronized (eVar) {
            if (eVar.f8570n) {
                z10 = true;
            } else {
                z10 = false;
                eVar.f8569m = false;
            }
        }
        if (z10) {
            i(eVar);
        }
    }

    public final void h(e eVar, String str, boolean z10, String str2) {
        boolean z11;
        if (TextUtils.isEmpty(eVar.f8559a)) {
            return;
        }
        synchronized (eVar) {
            try {
                eVar.f8571o = str;
                z11 = false;
                eVar.f8572p = eVar.f8572p || z10;
                eVar.f8573q = str2;
                if (eVar.f8569m) {
                    eVar.f8570n = true;
                } else {
                    eVar.f8569m = true;
                    z11 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z11) {
            i(eVar);
        }
    }

    public final void i(e eVar) {
        String str;
        boolean z10;
        String str2;
        synchronized (eVar) {
            str = eVar.f8571o;
            z10 = eVar.f8572p;
            str2 = eVar.f8573q;
            eVar.f8570n = false;
            eVar.f8572p = false;
        }
        f8586j.execute(new c(this, eVar, str, z10, str2, 0));
    }

    public final boolean j(String str, String str2, String str3, String str4) {
        long j2;
        boolean z10;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            StringBuilder sbL = dc.a.l("shouldUpload: pass, empty params, appId=", str, ", group=", str2, ", eventId=");
            sbL.append(str3);
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", sbL.toString());
            return true;
        }
        e eVar = (e) this.f8587a.get(str);
        if (eVar == null) {
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, no state for appId=" + str);
            return true;
        }
        if (d(str4)) {
            eVar.f8565i = str4;
        }
        if (eVar.f8563g) {
            StringBuilder sbL2 = dc.a.l("shouldUpload: pass, DRS debugMode active, appId=", str, ", group=", str2, ", eventId=");
            sbL2.append(str3);
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", sbL2.toString());
            return true;
        }
        if (!eVar.f8562f) {
            StringBuilder sbL3 = dc.a.l("shouldUpload: pass, prefilter disabled, appId=", str, ", group=", str2, ", eventId=");
            sbL3.append(str3);
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", sbL3.toString());
            return true;
        }
        Map map = eVar.f8566j;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2 == null ? "" : str2);
        sb2.append("#");
        sb2.append(str3 != null ? str3 : "");
        g gVar = (g) map.get(sb2.toString());
        if (gVar == null) {
            StringBuilder sbL4 = dc.a.l("shouldUpload: pass, rule not found, appId=", str, ", group=", str2, ", eventId=");
            sbL4.append(str3);
            sbL4.append(", ruleMapSize=");
            sbL4.append(map.size());
            sbL4.append(", duidValid=");
            sbL4.append(d(str4));
            sbL4.append(", lastSyncedDuidValid=");
            sbL4.append(d(eVar.f8564h));
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", sbL4.toString());
            return true;
        }
        boolean z11 = false;
        if (gVar.f8580a) {
            StringBuilder sbL5 = dc.a.l("shouldUpload: DROP by statusDecision, appId=", str, ", group=", str2, ", eventId=");
            sbL5.append(str3);
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", sbL5.toString());
            eVar.f8577u.incrementAndGet();
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (eVar) {
            try {
                long j3 = jCurrentTimeMillis - eVar.f8575s;
                j2 = f8584h;
                if (j3 >= j2) {
                    eVar.f8575s = jCurrentTimeMillis;
                    eVar.f8576t = 0;
                    z10 = false;
                } else {
                    z10 = eVar.f8576t >= 3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            StringBuilder sbL6 = dc.a.l("shouldUpload: pass, duid sampling suppressed, appId=", str, ", group=", str2, ", eventId=");
            sbL6.append(str3);
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", sbL6.toString());
            return true;
        }
        if (!d(str4)) {
            StringBuilder sbL7 = dc.a.l("shouldUpload: pass, duid is empty or invalid, appId=", str, ", group=", str2, ", eventId=");
            sbL7.append(str3);
            sbL7.append(", dropBySampling=");
            sbL7.append(gVar.f8581b);
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", sbL7.toString());
            return true;
        }
        if (TextUtils.equals(str4, eVar.f8564h)) {
            if (!gVar.f8581b) {
                StringBuilder sbL8 = dc.a.l("shouldUpload: pass, rule allows, appId=", str, ", group=", str2, ", eventId=");
                sbL8.append(str3);
                a.a.o("DRS_SDK_COMMON_SdkRuleManager", sbL8.toString());
                return true;
            }
            StringBuilder sbL9 = dc.a.l("shouldUpload: DROP by samplingDecision, appId=", str, ", group=", str2, ", eventId=");
            sbL9.append(str3);
            sbL9.append(", duidValid=");
            sbL9.append(d(str4));
            a.a.o("DRS_SDK_COMMON_SdkRuleManager", sbL9.toString());
            eVar.f8578v.incrementAndGet();
            return false;
        }
        StringBuilder sbL10 = dc.a.l("shouldUpload: pass, duid mismatch, appId=", str, ", group=", str2, ", eventId=");
        sbL10.append(str3);
        sbL10.append(", duidValid=");
        sbL10.append(d(str4));
        sbL10.append(", lastSyncedDuidValid=");
        sbL10.append(d(eVar.f8564h));
        a.a.o("DRS_SDK_COMMON_SdkRuleManager", sbL10.toString());
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (eVar) {
            try {
                if (jCurrentTimeMillis2 - eVar.f8575s >= j2) {
                    eVar.f8575s = jCurrentTimeMillis2;
                    eVar.f8576t = 0;
                }
                int i9 = eVar.f8576t;
                if (i9 >= 3) {
                    a.a.T("DRS_SDK_COMMON_SdkRuleManager", "duid change full sync suppressed, appId=" + eVar.f8559a + ", duidValid=" + d(str4) + ", syncCount=" + eVar.f8576t + ", windowMs=" + j2);
                } else {
                    eVar.f8576t = i9 + 1;
                    a.a.C("DRS_SDK_COMMON_SdkRuleManager", "duid change full sync granted, appId=" + eVar.f8559a + ", duidValid=" + d(str4) + ", syncCount=" + eVar.f8576t + ", windowMs=" + j2);
                    z11 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11 && !TextUtils.isEmpty(str)) {
            ConcurrentHashMap concurrentHashMap = this.f8587a;
            e eVar2 = (e) concurrentHashMap.get(str);
            if (eVar2 == null) {
                eVar2 = new e(str);
                e eVar3 = (e) concurrentHashMap.putIfAbsent(str, eVar2);
                if (eVar3 != null) {
                    eVar2 = eVar3;
                }
            }
            h(eVar2, str4, true, "duid_changed");
        }
        return true;
    }
}
