package com.oplus.drs.statistics.record;

import a.a;
import ab.f;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.statistics.OTrackContext;
import com.oplus.drs.statistics.data.AppLogBean;
import com.oplus.drs.statistics.data.AppStartBean;
import com.oplus.drs.statistics.data.CommonBatchBean;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.drs.statistics.data.ExceptionBean;
import com.oplus.drs.statistics.data.PageVisitBean;
import com.oplus.drs.statistics.data.PeriodDataBean;
import com.oplus.drs.statistics.data.SettingKeyBean;
import com.oplus.drs.statistics.data.SettingKeyDataBean;
import com.oplus.drs.statistics.data.TrackEvent;
import db.h;
import gb.c;
import gb.e;
import hg.k;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.reflect.w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t9.b;
import u4.d;

/* JADX INFO: loaded from: classes.dex */
public class SimplerRouter implements IRecorder {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7766i = w.k("9<0<:80889");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f7767j = w.k("\\a\u007fk=M\u007fK[`;ZC`O=");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f7768a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile IRecorder f7769b;
    public volatile boolean c;
    public volatile long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f7770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile long f7771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f7772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f7773h;

    public static OTrackEvent b(Context context, String str, String str2, String str3, Map map) {
        String strValueOf;
        String strI = i(context, map);
        String strJ = j(map);
        try {
            Object obj = map.get("feedbackRegion");
            strValueOf = obj != null ? String.valueOf(obj) : null;
        } catch (Exception e3) {
            a.r("SimplerRouter", "extractFeedbackRegion error: " + e3.getMessage());
        }
        String strG = g(map);
        int iH = h(map);
        String strK = k(context);
        b bVar = new b(str2, str3, map, str, TrackType.DCS, 40303);
        bVar.f13164l = f7766i;
        bVar.f13165m = f7767j;
        bVar.f13169q = d.N(context);
        bVar.f13170r = d.M(context);
        if (!TextUtils.isEmpty(strI)) {
            bVar.f13176y = strI;
        }
        if (!TextUtils.isEmpty(strJ)) {
            bVar.f13177z = strJ;
        }
        if (!TextUtils.isEmpty(null)) {
            bVar.A = null;
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            bVar.C = strValueOf;
        }
        if (!TextUtils.isEmpty(strG)) {
            bVar.f13174v = strG;
        }
        if (iH > 0) {
            bVar.f13175w = iH;
        }
        if (!TextUtils.isEmpty(strK)) {
            bVar.D = strK;
        }
        return bVar.a();
    }

    public static OTrackEvent c(Context context, String str, TrackEvent trackEvent) {
        String strOptString;
        HashMap map = new HashMap(trackEvent.getTrackInfo());
        String strValueOf = String.valueOf(map.get("eventBody"));
        if (TextUtils.isEmpty(strValueOf)) {
            strOptString = "";
        } else {
            try {
                strOptString = new JSONObject(strValueOf).optString("eventID", "");
            } catch (JSONException e3) {
                a.r("SimplerRouter", "buildFromAppLogBean parse eventBody error: " + e3.getMessage());
                strOptString = "";
            }
        }
        String strI = i(context, map);
        String strJ = j(map);
        b bVar = new b("KVEvent", strOptString, map, str, TrackType.DCS, 40303);
        bVar.f13164l = f7766i;
        bVar.f13165m = f7767j;
        bVar.f13169q = d.N(context);
        bVar.f13170r = d.M(context);
        if (!TextUtils.isEmpty(strI)) {
            bVar.f13176y = strI;
        }
        if (!TextUtils.isEmpty(strJ)) {
            bVar.f13177z = strJ;
        }
        if (!TextUtils.isEmpty(null)) {
            bVar.A = null;
        }
        return bVar.a();
    }

    public static OTrackEvent d(Context context, String str, String str2, String str3, HashMap map, boolean z10) {
        b bVar = new b(str2, str3, map, str, TrackType.DCS, 40303);
        bVar.f13164l = f7766i;
        bVar.f13165m = f7767j;
        bVar.f13169q = d.N(context);
        bVar.f13170r = d.M(context);
        if (z10) {
            String strI = i(context, map);
            String strJ = j(map);
            String strG = g(map);
            int iH = h(map);
            String strK = k(context);
            if (!TextUtils.isEmpty(strI)) {
                bVar.f13176y = strI;
            }
            if (!TextUtils.isEmpty(strJ)) {
                bVar.f13177z = strJ;
            }
            if (!TextUtils.isEmpty(null)) {
                bVar.A = null;
            }
            if (!TextUtils.isEmpty(strG)) {
                bVar.f13174v = strG;
            }
            if (iH > 0) {
                bVar.f13175w = iH;
            }
            if (!TextUtils.isEmpty(strK)) {
                bVar.D = strK;
            }
        } else {
            String strJ2 = j(map);
            if (!TextUtils.isEmpty(strJ2)) {
                bVar.f13177z = strJ2;
            }
        }
        return bVar.a();
    }

    public static boolean e(Context context) {
        try {
            Context contextQ = k.q(context);
            Boolean[] boolArr = {null};
            Thread thread = new Thread(new f(boolArr, cb.b.d(contextQ), contextQ.getPackageName()), "simpler-drs-check");
            thread.setDaemon(true);
            thread.start();
            thread.join(2000L);
            Boolean bool = boolArr[0];
            return bool != null && bool.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void f(Context context, OTrackEvent oTrackEvent) {
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                if (TextUtils.isEmpty(oTrackEvent.app_key)) {
                    oTrackEvent.app_key = f7766i;
                }
                if (TextUtils.isEmpty(oTrackEvent.app_secret)) {
                    oTrackEvent.app_secret = f7767j;
                }
                if (TextUtils.isEmpty(oTrackEvent.pkgName)) {
                    oTrackEvent.pkgName = context.getPackageName();
                }
                if (TextUtils.isEmpty(oTrackEvent.pkgVersionName)) {
                    oTrackEvent.pkgVersionName = d.N(context);
                }
                if (oTrackEvent.pkgVersionCode == 0) {
                    oTrackEvent.pkgVersionCode = d.M(context);
                }
                if (TextUtils.isEmpty(oTrackEvent.uuid)) {
                    oTrackEvent.uuid = UUID.randomUUID().toString();
                }
            } catch (Throwable th) {
                a.r("SimplerRouter", "enrichFieldsForSend error: " + th.getMessage());
            }
        }
    }

    public static String g(Map map) {
        try {
            Object obj = map.get("clientID");
            if (obj == null || TextUtils.isEmpty(String.valueOf(obj))) {
                return null;
            }
            return String.valueOf(obj);
        } catch (Exception e3) {
            a.r("SimplerRouter", "extractClientId error: " + e3.getMessage());
            return null;
        }
    }

    public static SimplerRouter getInstance() {
        return e.f9211a;
    }

    public static int h(Map map) {
        try {
            Object obj = map.get("clientType");
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
            return 0;
        } catch (Exception e3) {
            a.r("SimplerRouter", "extractClientType error: " + e3.getMessage());
            return 0;
        }
    }

    public static String i(Context context, Map map) {
        int subtype;
        String str;
        try {
            Object obj = map.get(DcsCompatEventConverter.EVT_LOG_MAP);
            if (obj != null) {
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    if (obj instanceof Map) {
                        Map map2 = (Map) obj;
                        Object obj2 = map2.get("network");
                        if (obj2 != null) {
                            return String.valueOf(obj2);
                        }
                        Object obj3 = map2.get("event_access");
                        if (obj3 != null) {
                            return String.valueOf(obj3);
                        }
                    }
                    str = null;
                }
                if (str != null && str.startsWith("{")) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("network")) {
                            return jSONObject.optString("network");
                        }
                        if (jSONObject.has("event_access")) {
                            return jSONObject.optString("event_access");
                        }
                    } catch (JSONException unused) {
                    }
                }
            }
            if (v6.a.f13366b == null) {
                try {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    if (connectivityManager != null) {
                        v6.a.f13366b = connectivityManager.getActiveNetworkInfo();
                    }
                } catch (Exception unused2) {
                }
            }
            NetworkInfo networkInfo = v6.a.f13366b;
            if (networkInfo == null) {
                return "UNKNOWN";
            }
            if (!networkInfo.isAvailable() && !networkInfo.isConnected()) {
                return "UNKNOWN";
            }
            int type = networkInfo.getType();
            byte b4 = 0;
            if (type == 1) {
                subtype = -101;
            } else {
                subtype = type == 0 ? networkInfo.getSubtype() : 0;
            }
            if (subtype == -101) {
                b4 = -101;
            } else if (subtype != 20) {
                switch (subtype) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        b4 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        b4 = 2;
                        break;
                    case 13:
                        b4 = 3;
                        break;
                }
            } else {
                b4 = 4;
            }
            if (b4 == -101) {
                return "WIFI";
            }
            if (b4 == 1) {
                return "2G";
            }
            if (b4 == 2) {
                return "3G";
            }
            if (b4 != 3) {
                return b4 != 4 ? "UNKNOWN" : "5G";
            }
            return "4G";
        } catch (Exception e3) {
            a.r("SimplerRouter", "extractEventAccess error: " + e3.getMessage());
            return null;
        }
    }

    public static String j(Map map) {
        try {
            Object obj = map.get("ssoid");
            if (obj != null) {
                return String.valueOf(obj);
            }
            return null;
        } catch (Exception e3) {
            a.r("SimplerRouter", "extractUserId error: " + e3.getMessage());
            return null;
        }
    }

    public static String k(Context context) {
        try {
            if (TextUtils.isEmpty(a8.e.f171f) && context != null) {
                if (a8.e.f172g == null) {
                    a8.e.f172g = w8.b.a(context, "drs_sdk_storage");
                }
                a8.e.I();
            }
            if (TextUtils.isEmpty(a8.e.f171f) && a8.e.f172g != null) {
                a8.e.I();
            }
            String str = a8.e.f171f;
            if (str == null) {
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return str;
        } catch (Exception e3) {
            a.r("SimplerRouter", "extractUserToken error: " + e3.getMessage());
            return null;
        }
    }

    public final void a(OTrackEvent oTrackEvent) {
        long jCurrentTimeMillis = oTrackEvent.event_time;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (this.f7773h) {
            oTrackEvent.event_time = jCurrentTimeMillis + this.f7772g;
            oTrackEvent.event_time_type = 1;
        } else {
            oTrackEvent.event_time = jCurrentTimeMillis;
            oTrackEvent.event_time_type = 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0213  */
    /* JADX WARN: Code duplicated, block: B:141:0x02da  */
    /* JADX WARN: Code duplicated, block: B:182:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:? A[LOOP:0: B:74:0x017c->B:196:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x015e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0182 A[Catch: Exception -> 0x018f, TryCatch #0 {Exception -> 0x018f, blocks: (B:67:0x0162, B:70:0x0171, B:73:0x0178, B:74:0x017c, B:76:0x0182, B:78:0x018c), top: B:178:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:93:0x01df  */
    /* JADX WARN: Code duplicated, block: B:99:0x0203  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:167:0x03b7 -> B:141:0x02da). Please report as a decompilation issue!!! */
    @Override // com.oplus.drs.statistics.record.IRecorder
    public void addTrackEvent(Context context, String str, TrackEvent trackEvent) {
        Class<?> cls;
        OTrackEvent oTrackEventC;
        long jCurrentTimeMillis;
        ?? r15;
        String str2;
        String str3;
        String packageName;
        int iMyPid;
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ?? r11;
        BufferedReader bufferedReader;
        int i9 = 1;
        if (this.f7768a.get(str) == null) {
            if (OTrackContext.get(str) == null) {
                throw new RuntimeException(dc.a.u("call OplusTrack.init for appId[", str, "] first."));
            }
            a.o("SimplerRouter", "initIfNeeded appCode:" + str);
            if (this.f7768a.isEmpty()) {
                Context contextQ = k.q(context);
                boolean zIsDeviceProtectedStorage = contextQ.isDeviceProtectedStorage();
                if (contextQ instanceof Application) {
                    k.f9724a = contextQ;
                } else {
                    Context applicationContext = contextQ.getApplicationContext();
                    if (applicationContext != null) {
                        contextQ = applicationContext;
                    }
                    if (zIsDeviceProtectedStorage) {
                        a.o("FBE", "currentBuildVersion is " + Build.VERSION.SDK_INT + ", isFBEVersion:" + d.R());
                        if (d.R()) {
                            contextQ = contextQ.createDeviceProtectedStorageContext();
                        }
                    }
                    k.f9724a = contextQ;
                }
                String str4 = "context de=" + k.f9724a.isDeviceProtectedStorage();
                if (a.f15o) {
                    Log.v("OplusTrack-".concat("DrsSdkCore"), str4);
                }
                Context context2 = k.f9724a;
                String packageName2 = context2.getPackageName();
                if (a.f14n.isEmpty()) {
                    String processName = Application.getProcessName();
                    String strTrim = "";
                    if (processName == null) {
                        processName = "";
                    }
                    a.f14n = processName;
                    if (a.f14n.isEmpty()) {
                        try {
                            Object objInvoke = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null).invoke(null, null);
                            str2 = objInvoke instanceof String ? (String) objInvoke : "";
                        } catch (Exception e3) {
                            r15 = "Error getting process name by ActivityThread: ";
                            a.r("DRS_SDK_COMMON_ProcessUtil", "Error getting process name by ActivityThread: " + e3.getMessage());
                        }
                        a.f14n = str2;
                    }
                    if (a.f14n.isEmpty()) {
                        try {
                            try {
                                bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/cmdline"));
                                try {
                                    String line = bufferedReader.readLine();
                                    r15 = bufferedReader;
                                    if (line != null) {
                                        strTrim = line.trim();
                                        r15 = bufferedReader;
                                    }
                                } catch (IOException e10) {
                                    e = e10;
                                    a.r("DRS_SDK_COMMON_ProcessUtil", "Error getting process name by CMD: " + e.getMessage());
                                    r15 = bufferedReader;
                                    if (bufferedReader != null) {
                                    }
                                    a.f14n = strTrim;
                                    if (a.f14n.isEmpty()) {
                                        packageName = context2.getPackageName();
                                        try {
                                            iMyPid = Process.myPid();
                                            activityManager = (ActivityManager) context2.getSystemService("activity");
                                            if (activityManager != null) {
                                                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                                                    if (runningAppProcessInfo.pid == iMyPid) {
                                                        packageName = runningAppProcessInfo.processName;
                                                        break;
                                                    }
                                                }
                                            }
                                        } catch (Exception e11) {
                                            a.r("DRS_SDK_COMMON_ProcessUtil", "Error getting current process name: " + e11.getMessage());
                                        }
                                        a.f14n = packageName;
                                    }
                                    str3 = a.f14n;
                                    packageName2.equals(str3);
                                    this.c = e(context);
                                    if (this.c) {
                                        l(context, true);
                                    }
                                    StringBuilder sbV = androidx.view.e.v("initIfNeeded appCode:", str, " drsChannelOn:");
                                    sbV.append(this.c);
                                    a.o("SimplerRouter", sbV.toString());
                                    if (this.f7769b == null) {
                                        String str5 = jb.a.f10412a;
                                        if (ContentProviderRecorder.isSupport(context)) {
                                            this.f7769b = new ContentProviderRecorder();
                                        } else {
                                            this.f7769b = new c();
                                        }
                                    }
                                    this.f7768a.put(str, Boolean.TRUE);
                                    trackEvent.initBaseTrackInfo(context, str);
                                    if (!this.f7770e) {
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                        if (jCurrentTimeMillis - this.d >= 300000) {
                                            this.d = jCurrentTimeMillis;
                                            this.f7770e = true;
                                            new Thread(new a5.e(20, this, context), "SimplerRecheckDrs").start();
                                        }
                                    }
                                    if (this.c) {
                                    }
                                    this.f7769b.addTrackEvent(context, str, trackEvent);
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                r11 = r15;
                                if (r11 != 0) {
                                    try {
                                        r11.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException e12) {
                            e = e12;
                            bufferedReader = null;
                        } catch (Throwable th2) {
                            th = th2;
                            r11 = 0;
                            if (r11 != 0) {
                                r11.close();
                            }
                            throw th;
                        }
                        try {
                            r15.close();
                        } catch (IOException unused2) {
                        }
                        a.f14n = strTrim;
                    }
                    if (a.f14n.isEmpty()) {
                        packageName = context2.getPackageName();
                        iMyPid = Process.myPid();
                        activityManager = (ActivityManager) context2.getSystemService("activity");
                        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                            while (r5.hasNext()) {
                                if (runningAppProcessInfo.pid == iMyPid) {
                                    packageName = runningAppProcessInfo.processName;
                                    break;
                                }
                            }
                        }
                        a.f14n = packageName;
                    }
                    str3 = a.f14n;
                } else {
                    str3 = a.f14n;
                }
                packageName2.equals(str3);
                this.c = e(context);
                if (this.c) {
                    l(context, true);
                }
                StringBuilder sbV2 = androidx.view.e.v("initIfNeeded appCode:", str, " drsChannelOn:");
                sbV2.append(this.c);
                a.o("SimplerRouter", sbV2.toString());
            }
            if (this.f7769b == null) {
                String str6 = jb.a.f10412a;
                if (ContentProviderRecorder.isSupport(context)) {
                    this.f7769b = new ContentProviderRecorder();
                } else {
                    this.f7769b = new c();
                }
            }
            this.f7768a.put(str, Boolean.TRUE);
        }
        trackEvent.initBaseTrackInfo(context, str);
        if (!this.f7770e) {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.d >= 300000) {
                this.d = jCurrentTimeMillis;
                this.f7770e = true;
                new Thread(new a5.e(20, this, context), "SimplerRecheckDrs").start();
            }
        }
        if (this.c || !(CommonBean.class == (cls = trackEvent.getClass()) || CommonBatchBean.class == cls || PageVisitBean.class == cls || ExceptionBean.class == cls || AppStartBean.class == cls || PeriodDataBean.class == cls || SettingKeyDataBean.class == cls || AppLogBean.class == cls)) {
            this.f7769b.addTrackEvent(context, str, trackEvent);
            return;
        }
        if (trackEvent instanceof CommonBatchBean) {
            CommonBatchBean commonBatchBean = (CommonBatchBean) trackEvent;
            String logMap = commonBatchBean.getLogMap();
            if (TextUtils.isEmpty(logMap)) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(logMap);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        HashMap map = new HashMap(commonBatchBean.getTrackInfo());
                        map.remove("mapList");
                        map.put(DcsCompatEventConverter.EVT_LOG_MAP, jSONObjectOptJSONObject.toString());
                        OTrackEvent oTrackEventB = b(context, str, commonBatchBean.getLogTag(), commonBatchBean.getEventID(), map);
                        f(context, oTrackEventB);
                        a(oTrackEventB);
                        ScheduledExecutorService scheduledExecutorService = h.f8586j;
                        h hVar = db.f.f8579a;
                        hVar.c(context, str);
                        if (hVar.j(str, oTrackEventB.event_group, oTrackEventB.event_id, oTrackEventB.duid)) {
                            ib.f.a(new gb.d(oTrackEventB, context, str, i9));
                        }
                    }
                }
                return;
            } catch (Exception e13) {
                StringBuilder sbV3 = androidx.view.e.v("sendBatchViaDrs error, dropped. appCode=", str, " err=");
                sbV3.append(e13.getMessage());
                a.r("SimplerRouter", sbV3.toString());
                return;
            }
        }
        try {
            if (trackEvent instanceof CommonBatchBean) {
                oTrackEventC = null;
            } else if (trackEvent instanceof PeriodDataBean) {
                HashMap map2 = new HashMap(trackEvent.getTrackInfo());
                map2.put("eventType", "period_data");
                oTrackEventC = d(context, str, String.valueOf(map2.get(DcsCompatEventConverter.EVT_LOG_TAG)), String.valueOf(map2.get("eventID")), map2, false);
            } else if (trackEvent instanceof SettingKeyDataBean) {
                HashMap map3 = new HashMap(trackEvent.getTrackInfo());
                map3.put("eventType", SettingKeyBean.SETTING_KEY);
                oTrackEventC = d(context, str, String.valueOf(map3.get(DcsCompatEventConverter.EVT_LOG_TAG)), String.valueOf(map3.get("eventID")), map3, false);
            } else if (trackEvent instanceof CommonBean) {
                CommonBean commonBean = (CommonBean) trackEvent;
                oTrackEventC = b(context, str, commonBean.getLogTag(), commonBean.getEventID(), commonBean.getTrackInfo());
            } else if (trackEvent instanceof PageVisitBean) {
                HashMap map4 = new HashMap(trackEvent.getTrackInfo());
                map4.put("eventType", "page_visit");
                oTrackEventC = d(context, str, "page_visit", "page_visit", map4, true);
            } else if (trackEvent instanceof ExceptionBean) {
                oTrackEventC = d(context, str, "APPException", "APPException", new HashMap(trackEvent.getTrackInfo()), true);
            } else if (trackEvent instanceof AppStartBean) {
                oTrackEventC = d(context, str, "ClientStart", "ClientStart", new HashMap(trackEvent.getTrackInfo()), true);
            } else if (trackEvent instanceof AppLogBean) {
                oTrackEventC = c(context, str, trackEvent);
            } else {
                oTrackEventC = null;
            }
        } catch (Throwable th3) {
            a.r("SimplerRouter", "buildOTrackEvent error: " + th3);
        }
        if (oTrackEventC == null) {
            a.T("SimplerRouter", "buildOTrackEvent failed, dropped. appCode=" + str);
            return;
        }
        f(context, oTrackEventC);
        a(oTrackEventC);
        ScheduledExecutorService scheduledExecutorService2 = h.f8586j;
        h hVar2 = db.f.f8579a;
        hVar2.c(context, str);
        if (hVar2.j(str, oTrackEventC.event_group, oTrackEventC.event_id, oTrackEventC.duid)) {
            ib.f.a(new gb.d(oTrackEventC, context, str, 0));
            return;
        }
        StringBuilder sbV4 = androidx.view.e.v("event filtered by SdkRuleManager, dropped. appCode=", str, " group=");
        sbV4.append(oTrackEventC.event_group);
        sbV4.append(" eventId=");
        sbV4.append(oTrackEventC.event_id);
        a.C("SimplerRouter", sbV4.toString());
    }

    public final void l(Context context, boolean z10) {
        if (context == null || !this.c) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z10 || jCurrentTimeMillis - this.f7771f >= 300000) {
            try {
                Long lE = cb.b.d(context).e();
                this.f7771f = jCurrentTimeMillis;
                if (lE == null || lE.longValue() <= 0) {
                    this.f7773h = false;
                    a.T("SimplerRouter", "refreshServerTimeOffset failed: empty server time");
                } else {
                    this.f7772g = lE.longValue() - jCurrentTimeMillis;
                    this.f7773h = true;
                    a.o("SimplerRouter", "refreshServerTimeOffset success, offsetMs=" + this.f7772g);
                }
            } catch (Throwable th) {
                this.f7771f = jCurrentTimeMillis;
                this.f7773h = false;
                a.T("SimplerRouter", "refreshServerTimeOffset error: " + th.getMessage());
            }
        }
    }
}
