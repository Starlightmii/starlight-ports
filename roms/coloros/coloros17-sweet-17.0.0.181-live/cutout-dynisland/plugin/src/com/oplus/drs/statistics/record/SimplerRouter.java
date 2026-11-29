package com.oplus.drs.statistics.record;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.a;
import com.oplus.channel.server.factory.AlwaysPuller;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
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
import com.oplus.systemui.plugins.r8.AbstractC0047am;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0292jh;
import com.oplus.systemui.plugins.r8.C0715yl;
import com.oplus.systemui.plugins.r8.Dh;
import com.oplus.systemui.plugins.r8.Dk;
import com.oplus.systemui.plugins.r8.Fk;
import com.oplus.systemui.plugins.r8.Gp;
import com.oplus.systemui.plugins.r8.RunnableC0192g0;
import com.oplus.systemui.plugins.r8.Ti;
import com.oplus.systemui.plugins.r8.Zl;
import com.oplus.systemui.plugins.r8.ar;
import com.oplus.systemui.plugins.r8.fr;
import com.oplus.utrace.lib.SdkConfigData;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SimplerRouter implements IRecorder {
    public static final String i = AbstractC0594uc.i("9<0<:80889");
    public static final String j = AbstractC0594uc.i("\\a\u007fk=M\u007fK[`;ZC`O=");
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public volatile IRecorder b;
    public volatile boolean c;
    public volatile long d;
    public volatile boolean e;
    public volatile long f;
    public volatile long g;
    public volatile boolean h;

    public static OTrackEvent b(Context context, String str, String str2, String str3, Map map) {
        String strValueOf;
        String strI = i(context, map);
        String strJ = j(map);
        try {
            Object obj = map.get("feedbackRegion");
            strValueOf = obj != null ? String.valueOf(obj) : null;
        } catch (Exception e) {
            AbstractC0594uc.h("SimplerRouter", "extractFeedbackRegion error: " + e.getMessage());
        }
        String strG = g(map);
        int iH = h(map);
        String strK = k(context);
        C0292jh c0292jh = new C0292jh(str2, str3, map, str, TrackType.DCS, 40303);
        c0292jh.l = i;
        c0292jh.m = j;
        c0292jh.q = AbstractC0423o8.z(context);
        c0292jh.r = AbstractC0423o8.y(context);
        if (!TextUtils.isEmpty(strI)) {
            c0292jh.y = strI;
        }
        if (!TextUtils.isEmpty(strJ)) {
            c0292jh.z = strJ;
        }
        if (!TextUtils.isEmpty(null)) {
            c0292jh.A = null;
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            c0292jh.C = strValueOf;
        }
        if (!TextUtils.isEmpty(strG)) {
            c0292jh.v = strG;
        }
        if (iH > 0) {
            c0292jh.w = iH;
        }
        if (!TextUtils.isEmpty(strK)) {
            c0292jh.D = strK;
        }
        return new OTrackEvent(c0292jh, 0);
    }

    public static OTrackEvent c(Context context, String str, AppLogBean appLogBean) {
        HashMap map = new HashMap(appLogBean.getTrackInfo());
        String strValueOf = String.valueOf(map.get("eventBody"));
        String strOptString = "";
        if (!TextUtils.isEmpty(strValueOf)) {
            try {
                strOptString = new JSONObject(strValueOf).optString("eventID", "");
            } catch (JSONException e) {
                AbstractC0594uc.h("SimplerRouter", "buildFromAppLogBean parse eventBody error: " + e.getMessage());
            }
        }
        String str2 = strOptString;
        String strI = i(context, map);
        String strJ = j(map);
        C0292jh c0292jh = new C0292jh("KVEvent", str2, map, str, TrackType.DCS, 40303);
        c0292jh.l = i;
        c0292jh.m = j;
        c0292jh.q = AbstractC0423o8.z(context);
        c0292jh.r = AbstractC0423o8.y(context);
        if (!TextUtils.isEmpty(strI)) {
            c0292jh.y = strI;
        }
        if (!TextUtils.isEmpty(strJ)) {
            c0292jh.z = strJ;
        }
        if (!TextUtils.isEmpty(null)) {
            c0292jh.A = null;
        }
        return new OTrackEvent(c0292jh, 0);
    }

    public static OTrackEvent d(Context context, String str, String str2, String str3, HashMap map, boolean z) {
        C0292jh c0292jh = new C0292jh(str2, str3, map, str, TrackType.DCS, 40303);
        c0292jh.l = i;
        c0292jh.m = j;
        c0292jh.q = AbstractC0423o8.z(context);
        c0292jh.r = AbstractC0423o8.y(context);
        if (z) {
            String strI = i(context, map);
            String strJ = j(map);
            String strG = g(map);
            int iH = h(map);
            String strK = k(context);
            if (!TextUtils.isEmpty(strI)) {
                c0292jh.y = strI;
            }
            if (!TextUtils.isEmpty(strJ)) {
                c0292jh.z = strJ;
            }
            if (!TextUtils.isEmpty(null)) {
                c0292jh.A = null;
            }
            if (!TextUtils.isEmpty(strG)) {
                c0292jh.v = strG;
            }
            if (iH > 0) {
                c0292jh.w = iH;
            }
            if (!TextUtils.isEmpty(strK)) {
                c0292jh.D = strK;
            }
        } else {
            String strJ2 = j(map);
            if (!TextUtils.isEmpty(strJ2)) {
                c0292jh.z = strJ2;
            }
        }
        return new OTrackEvent(c0292jh, 0);
    }

    public static boolean e(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            Boolean[] boolArr = {null};
            Thread thread = new Thread(new Dh(boolArr, Ti.d(context), context.getPackageName()), "simpler-drs-check");
            thread.setDaemon(true);
            thread.start();
            thread.join(AlwaysPuller.INTERVAL_REBIND);
            Boolean bool = boolArr[0];
            return bool != null && bool.booleanValue();
        } catch (Throwable unused) {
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
                    oTrackEvent.app_key = i;
                }
                if (TextUtils.isEmpty(oTrackEvent.app_secret)) {
                    oTrackEvent.app_secret = j;
                }
                if (TextUtils.isEmpty(oTrackEvent.pkgName)) {
                    oTrackEvent.pkgName = context.getPackageName();
                }
                if (TextUtils.isEmpty(oTrackEvent.pkgVersionName)) {
                    oTrackEvent.pkgVersionName = AbstractC0423o8.z(context);
                }
                if (oTrackEvent.pkgVersionCode == 0) {
                    oTrackEvent.pkgVersionCode = AbstractC0423o8.y(context);
                }
                if (TextUtils.isEmpty(oTrackEvent.uuid)) {
                    oTrackEvent.uuid = UUID.randomUUID().toString();
                }
            } catch (Throwable th) {
                AbstractC0594uc.h("SimplerRouter", "enrichFieldsForSend error: " + th.getMessage());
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
        } catch (Exception e) {
            AbstractC0594uc.h("SimplerRouter", "extractClientId error: " + e.getMessage());
            return null;
        }
    }

    public static SimplerRouter getInstance() {
        return AbstractC0047am.a;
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
        } catch (Exception e) {
            AbstractC0594uc.h("SimplerRouter", "extractClientType error: " + e.getMessage());
            return 0;
        }
    }

    public static String i(Context context, Map map) {
        String str;
        try {
            Object obj = map.get("logMap");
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
            return AbstractC0510rc.m(context);
        } catch (Exception e) {
            AbstractC0594uc.h("SimplerRouter", "extractEventAccess error: " + e.getMessage());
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
        } catch (Exception e) {
            AbstractC0594uc.h("SimplerRouter", "extractUserId error: " + e.getMessage());
            return null;
        }
    }

    public static String k(Context context) {
        try {
            String strO = AbstractC0510rc.o(context);
            if (TextUtils.isEmpty(strO)) {
                return null;
            }
            return strO;
        } catch (Exception e) {
            AbstractC0594uc.h("SimplerRouter", "extractUserToken error: " + e.getMessage());
            return null;
        }
    }

    public final void a(OTrackEvent oTrackEvent) {
        long jCurrentTimeMillis = oTrackEvent.event_time;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (this.h) {
            oTrackEvent.event_time = jCurrentTimeMillis + this.g;
            oTrackEvent.event_time_type = 1;
        } else {
            oTrackEvent.event_time = jCurrentTimeMillis;
            oTrackEvent.event_time_type = 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0207  */
    /* JADX WARN: Code duplicated, block: B:106:0x0217  */
    /* JADX WARN: Code duplicated, block: B:145:0x02de A[PHI: r2 r3
      0x02de: PHI (r2v3 android.content.Context) = 
      (r2v1 android.content.Context)
      (r2v0 android.content.Context)
      (r2v4 android.content.Context)
      (r2v6 android.content.Context)
     binds: [B:179:0x03ce, B:144:0x02dc, B:208:0x02de, B:174:0x03c1] A[DONT_GENERATE, DONT_INLINE]
      0x02de: PHI (r3v3 java.lang.String) = (r3v1 java.lang.String), (r3v0 java.lang.String), (r3v4 java.lang.String), (r3v6 java.lang.String) binds: [B:179:0x03ce, B:144:0x02dc, B:208:0x02de, B:174:0x03c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:190:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:? A[LOOP:0: B:78:0x0180->B:211:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:80:0x0186 A[Catch: Exception -> 0x0193, TryCatch #8 {Exception -> 0x0193, blocks: (B:71:0x0166, B:74:0x0175, B:77:0x017c, B:78:0x0180, B:80:0x0186, B:82:0x0190), top: B:201:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01db  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e3  */
    @Override // com.oplus.drs.statistics.record.IRecorder
    public void addTrackEvent(Context context, String str, TrackEvent trackEvent) throws Throwable {
        Class<?> cls;
        OTrackEvent oTrackEventC;
        long jCurrentTimeMillis;
        String str2;
        String str3;
        String packageName;
        int iMyPid;
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Context context2 = context;
        String str4 = str;
        int i2 = 1;
        if (this.a.get(str4) == null) {
            if (OTrackContext.get(str4) == null) {
                throw new RuntimeException(a.C("call OplusTrack.init for appId[", str4, "] first."));
            }
            AbstractC0594uc.f("SimplerRouter", "initIfNeeded appCode:" + str4);
            if (this.a.isEmpty()) {
                Context applicationContext = context2.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context2;
                }
                boolean zIsDeviceProtectedStorage = applicationContext.isDeviceProtectedStorage();
                if (applicationContext instanceof Application) {
                    AbstractC0423o8.U0 = applicationContext;
                } else {
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    if (applicationContext2 != null) {
                        applicationContext = applicationContext2;
                    }
                    if (zIsDeviceProtectedStorage) {
                        AbstractC0594uc.f("FBE", "currentBuildVersion is " + Build.VERSION.SDK_INT + ", isFBEVersion:" + fr.y());
                        if (fr.y()) {
                            applicationContext = applicationContext.createDeviceProtectedStorageContext();
                        }
                    }
                    AbstractC0423o8.U0 = applicationContext;
                }
                String str5 = "context de=" + AbstractC0423o8.U0.isDeviceProtectedStorage();
                if (AbstractC0594uc.c) {
                    Log.v("OplusTrack-".concat("DrsSdkCore"), str5);
                }
                Context context3 = AbstractC0423o8.U0;
                String packageName2 = context3.getPackageName();
                if (AbstractC0510rc.c.isEmpty()) {
                    String processName = Application.getProcessName();
                    String strTrim = "";
                    if (processName == null) {
                        processName = "";
                    }
                    AbstractC0510rc.c = processName;
                    if (AbstractC0510rc.c.isEmpty()) {
                        try {
                            Object objInvoke = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null).invoke(null, null);
                            str2 = objInvoke instanceof String ? (String) objInvoke : "";
                        } catch (Exception e) {
                            AbstractC0594uc.h("DRS_SDK_COMMON_ProcessUtil", "Error getting process name by ActivityThread: " + e.getMessage());
                        }
                        AbstractC0510rc.c = str2;
                    }
                    if (AbstractC0510rc.c.isEmpty()) {
                        try {
                            bufferedReader2 = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/cmdline"));
                            try {
                                try {
                                    String line = bufferedReader2.readLine();
                                    if (line != null) {
                                        strTrim = line.trim();
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    AbstractC0594uc.h("DRS_SDK_COMMON_ProcessUtil", "Error getting process name by CMD: " + e.getMessage());
                                    if (bufferedReader2 != null) {
                                    }
                                    AbstractC0510rc.c = strTrim;
                                    if (AbstractC0510rc.c.isEmpty()) {
                                        packageName = context3.getPackageName();
                                        try {
                                            iMyPid = Process.myPid();
                                            activityManager = (ActivityManager) context3.getSystemService("activity");
                                            if (activityManager != null) {
                                                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                                                    if (runningAppProcessInfo.pid == iMyPid) {
                                                        packageName = runningAppProcessInfo.processName;
                                                        break;
                                                    }
                                                }
                                            }
                                        } catch (Exception e3) {
                                            AbstractC0594uc.h("DRS_SDK_COMMON_ProcessUtil", "Error getting current process name: " + e3.getMessage());
                                        }
                                        AbstractC0510rc.c = packageName;
                                    }
                                    str3 = AbstractC0510rc.c;
                                    packageName2.equals(str3);
                                    this.c = e(context2);
                                    if (this.c) {
                                        l(context2, true);
                                    }
                                    StringBuilder sbO = a.o("initIfNeeded appCode:", str4, " drsChannelOn:");
                                    sbO.append(this.c);
                                    AbstractC0594uc.f("SimplerRouter", sbO.toString());
                                    if (this.b == null) {
                                        String str6 = Gp.a;
                                        if (ContentProviderRecorder.isSupport(context2)) {
                                            this.b = new ContentProviderRecorder();
                                        } else {
                                            this.b = new C0715yl();
                                        }
                                    }
                                    this.a.put(str4, Boolean.TRUE);
                                    trackEvent.initBaseTrackInfo(context2, str4);
                                    if (!this.e) {
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                        if (jCurrentTimeMillis - this.d >= SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND) {
                                            this.d = jCurrentTimeMillis;
                                            this.e = true;
                                            new Thread(new RunnableC0192g0(9, this, context2), "SimplerRecheckDrs").start();
                                        }
                                    }
                                    if (this.c) {
                                    }
                                    this.b.addTrackEvent(context2, str4, trackEvent);
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            bufferedReader2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = null;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            throw th;
                        }
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused2) {
                        }
                        AbstractC0510rc.c = strTrim;
                    }
                    if (AbstractC0510rc.c.isEmpty()) {
                        packageName = context3.getPackageName();
                        iMyPid = Process.myPid();
                        activityManager = (ActivityManager) context3.getSystemService("activity");
                        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                            while (r7.hasNext()) {
                                if (runningAppProcessInfo.pid == iMyPid) {
                                    packageName = runningAppProcessInfo.processName;
                                    break;
                                }
                            }
                        }
                        AbstractC0510rc.c = packageName;
                    }
                    str3 = AbstractC0510rc.c;
                } else {
                    str3 = AbstractC0510rc.c;
                }
                packageName2.equals(str3);
                this.c = e(context2);
                if (this.c) {
                    l(context2, true);
                }
                StringBuilder sbO2 = a.o("initIfNeeded appCode:", str4, " drsChannelOn:");
                sbO2.append(this.c);
                AbstractC0594uc.f("SimplerRouter", sbO2.toString());
            }
            if (this.b == null) {
                String str7 = Gp.a;
                if (ContentProviderRecorder.isSupport(context2)) {
                    this.b = new ContentProviderRecorder();
                } else {
                    this.b = new C0715yl();
                }
            }
            this.a.put(str4, Boolean.TRUE);
        }
        trackEvent.initBaseTrackInfo(context2, str4);
        if (!this.e) {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.d >= SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND) {
                this.d = jCurrentTimeMillis;
                this.e = true;
                new Thread(new RunnableC0192g0(9, this, context2), "SimplerRecheckDrs").start();
            }
        }
        if (this.c || !(CommonBean.class == (cls = trackEvent.getClass()) || CommonBatchBean.class == cls || PageVisitBean.class == cls || ExceptionBean.class == cls || AppStartBean.class == cls || PeriodDataBean.class == cls || SettingKeyDataBean.class == cls || AppLogBean.class == cls)) {
            this.b.addTrackEvent(context2, str4, trackEvent);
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
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null) {
                        HashMap map = new HashMap(commonBatchBean.getTrackInfo());
                        map.remove("mapList");
                        map.put("logMap", jSONObjectOptJSONObject.toString());
                        OTrackEvent oTrackEventB = b(context2, str4, commonBatchBean.getLogTag(), commonBatchBean.getEventID(), map);
                        f(context2, oTrackEventB);
                        a(oTrackEventB);
                        ScheduledExecutorService scheduledExecutorService = Fk.j;
                        Fk fk = Dk.a;
                        fk.c(context2, str4);
                        if (fk.j(str4, oTrackEventB.event_group, oTrackEventB.event_id, oTrackEventB.duid)) {
                            ar.a(new Zl(oTrackEventB, context2, str4, i2));
                        }
                    }
                }
                return;
            } catch (Exception e5) {
                StringBuilder sbO3 = a.o("sendBatchViaDrs error, dropped. appCode=", str4, " err=");
                sbO3.append(e5.getMessage());
                AbstractC0594uc.h("SimplerRouter", sbO3.toString());
                return;
            }
        }
        try {
            if (trackEvent instanceof CommonBatchBean) {
                oTrackEventC = null;
            } else {
                try {
                    if (trackEvent instanceof PeriodDataBean) {
                        HashMap map2 = new HashMap(trackEvent.getTrackInfo());
                        map2.put("eventType", "period_data");
                        oTrackEventC = d(context2, str4, String.valueOf(map2.get("logTag")), String.valueOf(map2.get("eventID")), map2, false);
                    } else if (trackEvent instanceof SettingKeyDataBean) {
                        HashMap map3 = new HashMap(trackEvent.getTrackInfo());
                        map3.put("eventType", SettingKeyBean.SETTING_KEY);
                        context2 = context;
                        str4 = str;
                        oTrackEventC = d(context2, str4, String.valueOf(map3.get("logTag")), String.valueOf(map3.get("eventID")), map3, false);
                    } else {
                        context2 = context;
                        str4 = str;
                        if (trackEvent instanceof CommonBean) {
                            CommonBean commonBean = (CommonBean) trackEvent;
                            oTrackEventC = b(context2, str4, commonBean.getLogTag(), commonBean.getEventID(), commonBean.getTrackInfo());
                        } else if (trackEvent instanceof PageVisitBean) {
                            HashMap map4 = new HashMap(trackEvent.getTrackInfo());
                            map4.put("eventType", "page_visit");
                            oTrackEventC = d(context2, str4, "page_visit", "page_visit", map4, true);
                        } else if (trackEvent instanceof ExceptionBean) {
                            oTrackEventC = d(context, str, "APPException", "APPException", new HashMap(trackEvent.getTrackInfo()), true);
                        } else if (trackEvent instanceof AppStartBean) {
                            context2 = context;
                            str4 = str;
                            oTrackEventC = d(context2, str4, "ClientStart", "ClientStart", new HashMap(trackEvent.getTrackInfo()), true);
                        } else {
                            context2 = context;
                            str4 = str;
                            if (trackEvent instanceof AppLogBean) {
                                oTrackEventC = c(context2, str4, (AppLogBean) trackEvent);
                            } else {
                                oTrackEventC = null;
                            }
                        }
                    }
                    context2 = context;
                    str4 = str;
                } catch (Throwable th3) {
                    context2 = context;
                    str4 = str;
                    AbstractC0594uc.h("SimplerRouter", "buildOTrackEvent error: " + th3);
                }
            }
        } catch (Throwable th4) {
            AbstractC0594uc.h("SimplerRouter", "buildOTrackEvent error: " + th4);
        }
        if (oTrackEventC == null) {
            AbstractC0594uc.K("SimplerRouter", "buildOTrackEvent failed, dropped. appCode=" + str4);
            return;
        }
        f(context2, oTrackEventC);
        a(oTrackEventC);
        ScheduledExecutorService scheduledExecutorService2 = Fk.j;
        Fk fk2 = Dk.a;
        fk2.c(context2, str4);
        if (fk2.j(str4, oTrackEventC.event_group, oTrackEventC.event_id, oTrackEventC.duid)) {
            ar.a(new Zl(oTrackEventC, context2, str4, 0));
            return;
        }
        StringBuilder sbO4 = a.o("event filtered by SdkRuleManager, dropped. appCode=", str4, " group=");
        sbO4.append(oTrackEventC.event_group);
        sbO4.append(" eventId=");
        sbO4.append(oTrackEventC.event_id);
        AbstractC0594uc.m("SimplerRouter", sbO4.toString());
    }

    public final void l(Context context, boolean z) {
        if (context == null || !this.c) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - this.f >= SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND) {
            try {
                Long lE = Ti.d(context).e();
                this.f = jCurrentTimeMillis;
                if (lE == null || lE.longValue() <= 0) {
                    this.h = false;
                    AbstractC0594uc.K("SimplerRouter", "refreshServerTimeOffset failed: empty server time");
                    return;
                }
                this.g = lE.longValue() - jCurrentTimeMillis;
                this.h = true;
                AbstractC0594uc.f("SimplerRouter", "refreshServerTimeOffset success, offsetMs=" + this.g);
            } catch (Throwable th) {
                this.f = jCurrentTimeMillis;
                this.h = false;
                AbstractC0594uc.K("SimplerRouter", "refreshServerTimeOffset error: " + th.getMessage());
            }
        }
    }
}
