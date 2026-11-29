package com.oplus.drs.statistics;

import a.a;
import ab.b;
import ab.e;
import ab.g;
import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.google.crypto.tink.shaded.protobuf.d;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.drs.statistics.agent.PageVisitAgent;
import com.oplus.drs.statistics.data.CommonBatchBean;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.drs.statistics.data.PeriodDataBean;
import com.oplus.drs.statistics.data.SettingKeyBean;
import com.oplus.drs.statistics.data.SettingKeyDataBean;
import hg.k;
import ib.c;
import ib.f;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class OplusTrack {
    public static final int FLAG_SEND_TO_ATOM = 2;
    public static final int FLAG_SEND_TO_DCS = 1;
    public static volatile long d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f7754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile StatisticsExceptionHandler f7755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConcurrentHashMap f7756h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f7752b = Pattern.compile("^[a-zA-Z0-9\\_\\-]{1,64}$");
    public static volatile int c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PageVisitAgent f7753e = new PageVisitAgent();

    static {
        c cVar = new c();
        d dVar = new d();
        dVar.f6814a = cVar.f9921a;
        dVar.f6815b = cVar.f9922b;
        dVar.c = new LruCache(100);
        f7754f = dVar;
        f7756h = new ConcurrentHashMap();
    }

    public static boolean b(String str, String str2) {
        if (str == null) {
            a.r("OplusTrack", "EventID is null!");
            return false;
        }
        if (!f7752b.matcher(str).find()) {
            a.r("OplusTrack", "EventID format error!");
            return false;
        }
        if (str2 != null) {
            return true;
        }
        a.r("OplusTrack", "EventTag format error!");
        return false;
    }

    public static String c(CommonBean commonBean) {
        if (commonBean == null) {
            a.T("OplusTrack", "read logMap for dump skipped: commonBean is null");
            return "<dump_err:bean_null>";
        }
        try {
            String logMap = commonBean.getLogMap();
            if (logMap != null) {
                return logMap;
            }
            a.T("OplusTrack", "read logMap for dump: logMap is null");
            return "null";
        } catch (Exception e3) {
            a.T("OplusTrack", "read logMap for dump failed: " + e3);
            return "<dump_err:" + e3.getClass().getSimpleName() + ">";
        }
    }

    public static void d(String str, String str2) {
        if (str == null) {
            a.T("OplusTrack", "logDumpInLines skipped: header is null");
            return;
        }
        if (str2 == null) {
            a.T("OplusTrack", "logDumpInLines skipped: logMap is null");
            return;
        }
        try {
            String str3 = str + ", logMap=" + str2;
            if (str3.length() <= 3072) {
                Log.i("OplusTrack-OplusTrack", str3);
                return;
            }
            Log.i("OplusTrack-OplusTrack", str + ", logMapLen=" + str2.length());
            int length = (str2.length() + MspSdkCode.CODE_FAILED_DOWNLOAD_BY_INSUFFICIENT_STORAGE) / MspSdkCode.CODE_DOWNLOADING_OR_INSTALLING;
            int i9 = 0;
            while (i9 < length) {
                int i10 = i9 * MspSdkCode.CODE_DOWNLOADING_OR_INSTALLING;
                int iMin = Math.min(i10 + MspSdkCode.CODE_DOWNLOADING_OR_INSTALLING, str2.length());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("onCommon dump logMap[");
                i9++;
                sb2.append(i9);
                sb2.append("/");
                sb2.append(length);
                sb2.append("]: ");
                sb2.append(str2.substring(i10, iMin));
                Log.i("OplusTrack-OplusTrack", sb2.toString());
            }
        } catch (Exception e3) {
            a.r("OplusTrack", "logDumpInLines failed: " + e3);
        }
    }

    public static OplusTrack getInstance(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("appCode is empty.");
        }
        ConcurrentHashMap concurrentHashMap = f7756h;
        OplusTrack oplusTrack = (OplusTrack) concurrentHashMap.get(str);
        if (oplusTrack == null) {
            synchronized (OplusTrack.class) {
                try {
                    oplusTrack = (OplusTrack) concurrentHashMap.get(str);
                    if (oplusTrack == null) {
                        oplusTrack = new OplusTrack();
                        oplusTrack.f7757a = str;
                        concurrentHashMap.put(str, oplusTrack);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oplusTrack;
    }

    public static void onDebug(Context context, String str, boolean z10) {
        try {
            a.f15o = z10;
            a.o("OplusTrack", "packageName:" + context.getPackageName() + ",isDebug:" + z10);
            if (a.f15o) {
                f.a(new ab.d(context, str, z10));
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public static synchronized void onError(Context context, String str) {
        try {
            a.o("OplusTrack", "onError...");
            if (f7755g == null) {
                f7755g = new StatisticsExceptionHandler(context, str);
                f7755g.setStatisticsExceptionHandler();
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public static void removeSsoID(Context context) {
        try {
            a.o("OplusTrack", "removeSsoID");
            hb.a.f9617a.p("ssoid", "0");
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public static void setDebug(boolean z10) {
        try {
            a.f15o = z10;
            a.o("OplusTrack", "onDebug (no context) sdk and dcs isDebug:" + z10);
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public static void setSessionTimeOut(Context context, int i9) {
        a.o("OplusTrack", "setSession timeout is " + i9);
        if (i9 > 0) {
            try {
                ((HashMap) hb.a.f9617a.f10402a).put("session.timeout", String.valueOf(i9));
            } catch (Exception e3) {
                a.r("OplusTrack", e3.toString());
            }
        }
    }

    public static void setSsoID(Context context, String str) {
        a.o("OplusTrack", "setSsoid ssoid is " + str);
        if (TextUtils.isEmpty(str) || str.equals("null")) {
            str = "0";
        }
        try {
            hb.a.f9617a.p("ssoid", str);
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public final void a(CommonBean commonBean, int i9) {
        if (commonBean == null) {
            a.T("OplusTrack", "onCommon dump skipped: commonBean is null");
            return;
        }
        Context context = commonBean.getContext();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i10 = c;
        if (i10 == -1 || jCurrentTimeMillis - d >= 60000) {
            if (context != null) {
                try {
                    int i11 = Settings.Global.getInt(context.getContentResolver(), "drs_track_log", 0) == 1 ? 1 : 0;
                    c = i11;
                    d = jCurrentTimeMillis;
                    if (i11 != 1) {
                        return;
                    }
                } catch (Exception e3) {
                    a.T("OplusTrack", "read dump switch failed: " + e3);
                    c = 0;
                    d = jCurrentTimeMillis;
                    return;
                }
            } else {
                if (i10 == -1) {
                    a.T("OplusTrack", "read dump switch skipped: context is null, no cache");
                    return;
                }
                a.T("OplusTrack", "read dump switch skipped: context is null, use stale cache=" + i10);
                if (i10 != 1) {
                    return;
                }
            }
        } else if (i10 != 1) {
            return;
        }
        try {
            d("onCommon dump: appCode=" + this.f7757a + ", logTag=" + commonBean.getLogTag() + ", eventID=" + commonBean.getEventID() + ", flagSendTo=" + i9, c(commonBean));
        } catch (Exception e10) {
            a.r("OplusTrack", "onCommon dump failed: " + e10);
        }
    }

    public void init(Context context, boolean z10) {
        init(context, null, z10);
    }

    public boolean isSupportStaticData(Context context) {
        return jb.a.a(context);
    }

    public boolean onCommon(Context context, String str, String str2, Map<String, String> map) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setLogTag(str);
        commonBean.setEventID(str2);
        commonBean.setLogMap(map);
        return onCommon(commonBean, 1);
    }

    public boolean onCommonBatch(Context context, String str, String str2, List<Map<String, String>> list, int i9) throws DataOverSizeException {
        return onCommonBatch(context, "", str, str2, list, i9);
    }

    @Deprecated
    public void onDynamicEvent(Context context, int i9, int i10, Map<String, String> map, Map<String, String> map2) {
        try {
            a.o("OplusTrack", "onDynamicEvent uploadMode:" + i9 + ",statId:" + i10);
            f.a(new g(this, context, i9, i10, map, map2));
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    @Deprecated
    public void onEventEnd(Context context, String str, String str2) {
        try {
            a.o("OplusTrack", "onEventEnd eventID:" + str + ",eventTag:" + str2);
            if (b(str, str2)) {
                f.a(new b(this, context, str, str2, 2));
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    @Deprecated
    public void onEventStart(Context context, String str, String str2) {
        try {
            a.o("OplusTrack", "onEventStart eventID:" + str + ",eventTag:" + str2);
            if (b(str, str2)) {
                f.a(new b(this, context, str, str2, 1));
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public void onKVEventEnd(Context context, String str, String str2) {
        try {
            a.o("OplusTrack", "onKVEventEnd eventID:" + str + ",eventTag:" + str2);
            if (b(str, str2)) {
                f.a(new b(this, context, str, str2, 0));
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public void onKVEventStart(Context context, String str, Map<String, String> map, String str2) {
        try {
            a.o("OplusTrack", "onKVEventStart eventID:" + str + ",eventTag:" + str2 + ",eventMap:" + map);
            if (b(str, str2)) {
                f.a(new aa.f(this, context, str, map, str2));
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public void onPause(Context context) {
        try {
            a.o("OplusTrack", "onPause...");
            f7753e.onPause(context, this.f7757a);
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public void onResume(Context context) {
        try {
            a.o("OplusTrack", "onResume...");
            f7753e.onResume(context, this.f7757a);
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public void onSettingKeyUpdate(Context context, String str, String str2, List<SettingKeyBean> list) {
        SettingKeyDataBean settingKeyDataBean = new SettingKeyDataBean(context);
        settingKeyDataBean.setLogTag(str);
        settingKeyDataBean.setEventID(str2);
        settingKeyDataBean.setLogMap(list);
        onSettingKeyUpdate(context, settingKeyDataBean);
    }

    @Deprecated
    public boolean onSpecialAppStart(Context context) {
        a.o("OplusTrack", "onSpecialAppStart appCode:" + this.f7757a);
        return onCommon(context, "ClientStart", "ClientStart", null);
    }

    public void onStaticDataUpdate(Context context, String str, String str2, Map<String, String> map) {
        PeriodDataBean periodDataBean = new PeriodDataBean(context);
        periodDataBean.setLogTag(str);
        periodDataBean.setEventID(str2);
        periodDataBean.setLogMap(map);
        onStaticDataUpdate(context, periodDataBean);
    }

    @Deprecated
    public void onStaticEvent(Context context, int i9, int i10, String str, String str2, String str3, Map<String, String> map) {
        try {
            a.o("OplusTrack", "onStaticEvent uploadMode:" + i9 + ",statId:" + i10 + ",setId:" + str + ",setValue:" + str2 + ",remark:" + str3);
            f.a(new ab.a(this, context, i9, i10, str, str2, str3, map));
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public void init(Context context, OTrackConfig oTrackConfig, boolean z10) {
        Application application;
        if (context instanceof Application) {
            application = (Application) context;
        } else {
            Context contextQ = k.q(context);
            application = contextQ instanceof Application ? (Application) contextQ : null;
        }
        if (application != null) {
            gb.b bVar = gb.a.f9204a;
            synchronized (bVar) {
                if (!bVar.f9206b) {
                    application.registerActivityLifecycleCallbacks(bVar);
                    bVar.f9206b = true;
                }
            }
        }
        OTrackContext.createIfNeed(this.f7757a, context, oTrackConfig);
        OTrackContext.setCatPassed(z10);
        if (oTrackConfig != null) {
            a.f15o = oTrackConfig.getEnv() == 1;
        }
        onError(context, this.f7757a);
    }

    public boolean onCommonBatch(Context context, String str, String str2, String str3, List<Map<String, String>> list, int i9) throws DataOverSizeException {
        CommonBatchBean commonBatchBean = new CommonBatchBean(context);
        commonBatchBean.setAppId(str);
        commonBatchBean.setLogTag(str2);
        commonBatchBean.setEventID(str3);
        commonBatchBean.setLogMap(list);
        return onCommon(commonBatchBean, i9);
    }

    public boolean onCommon(Context context, String str, String str2, Map<String, String> map, int i9) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setLogTag(str);
        commonBean.setEventID(str2);
        commonBean.setLogMap(map);
        return onCommon(commonBean, i9);
    }

    @Deprecated
    public void onEventEnd(Context context, String str) {
        try {
            a.o("OplusTrack", "onEventEnd eventID:" + str);
            if (b(str, "")) {
                f.a(new ab.c(this, context, str, 2));
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    @Deprecated
    public void onEventStart(Context context, String str) {
        try {
            a.o("OplusTrack", "onEventStart eventID:" + str);
            if (b(str, "")) {
                f.a(new ab.c(this, context, str, 1));
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public void onKVEventEnd(Context context, String str) {
        try {
            a.o("OplusTrack", "onKVEventEnd eventID:" + str);
            if (b(str, "")) {
                f.a(new ab.c(this, context, str, 0));
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public void onKVEventStart(Context context, String str, Map<String, String> map) {
        try {
            a.o("OplusTrack", "onKVEventStart eventID:" + str);
            if (b(str, "")) {
                f.a(new aa.b((Object) this, context, str, (Object) map, 1));
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public void onSettingKeyUpdate(Context context, SettingKeyDataBean settingKeyDataBean) {
        try {
            a.o("OplusTrack", "onSettingKeyUpdate logTag:" + settingKeyDataBean.getLogTag() + ", eventID:" + settingKeyDataBean.getEventID() + ", keys:" + settingKeyDataBean.getLogMap());
            if (TextUtils.isEmpty(settingKeyDataBean.getLogTag())) {
                a.r("OplusTrack", "Send data failed! logTag is null.");
            } else {
                f.a(new ab.f(this, 1, context, settingKeyDataBean));
            }
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public void onStaticDataUpdate(Context context, PeriodDataBean periodDataBean) {
        try {
            a.o("OplusTrack", "onStaticDataUpdate logTag:" + periodDataBean.getLogTag() + ", eventID:" + periodDataBean.getEventID());
            f.a(new ab.f(this, 0, context, periodDataBean));
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
        }
    }

    public boolean onCommon(Context context, String str, String str2, Map<String, String> map, int i9, int i10) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setLogTag(str);
        commonBean.setEventID(str2);
        commonBean.setLogMap(map);
        commonBean.setAppId(i9);
        return onCommon(commonBean, i10);
    }

    public boolean onCommon(Context context, String str, String str2, String str3, Map<String, String> map) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setAppId(str);
        commonBean.setLogTag(str2);
        commonBean.setEventID(str3);
        commonBean.setLogMap(map);
        return onCommon(commonBean, 1);
    }

    public boolean onCommon(CommonBean commonBean) {
        return onCommon(commonBean, 1);
    }

    public boolean onCommon(CommonBean commonBean, int i9) {
        long j2;
        StringBuilder sb2 = new StringBuilder();
        String str = this.f7757a;
        sb2.append(str);
        sb2.append("_");
        sb2.append(commonBean.getLogTag());
        sb2.append("_");
        sb2.append(commonBean.getEventID());
        String string = sb2.toString();
        d dVar = f7754f;
        LruCache lruCache = (LruCache) dVar.c;
        Queue linkedList = (Queue) lruCache.get(string);
        if (linkedList == null) {
            linkedList = new LinkedList();
            lruCache.put(string, linkedList);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        linkedList.add(Long.valueOf(jElapsedRealtime));
        Object objPeek = linkedList.peek();
        while (true) {
            Long l4 = (Long) objPeek;
            j2 = dVar.f6815b;
            if (l4 == null || l4.longValue() >= jElapsedRealtime - j2) {
                break;
            }
            linkedList.poll();
            objPeek = linkedList.peek();
        }
        long size = linkedList.size();
        long j3 = dVar.f6814a;
        boolean z10 = size <= j3;
        if (!z10 && size % ((long) 10) == 1) {
            StringBuilder sbK = dc.a.k("Chatty!!! Allow ", j3, "/");
            sbK.append(j2);
            sbK.append("ms, but ");
            sbK.append(string);
            sbK.append(" request ");
            sbK.append(size);
            sbK.append(" in the recent period.");
            a.T("FireWall", sbK.toString());
        }
        if (!z10) {
            androidx.appcompat.widget.a aVar = ib.b.f9920a;
            aVar.getClass();
            f.a(new aa.b((Object) aVar, k.q(commonBean.getContext()), str, (Object) commonBean, 5));
            return false;
        }
        try {
            String str2 = "onCommon logTag is " + commonBean.getLogTag() + ",eventID:" + commonBean.getEventID() + ",flagSendTo:" + i9;
            if (a.f15o) {
                Log.v("OplusTrack-".concat("OplusTrack"), str2);
            }
            a(commonBean, i9);
            if ((i9 & 1) == 1) {
                f.a(new e(this, commonBean, 0));
            }
            if ((i9 & 2) != 2) {
                return true;
            }
            f.a(new e(this, commonBean, 1));
            return true;
        } catch (Exception e3) {
            a.r("OplusTrack", e3.toString());
            return false;
        }
    }
}
