package com.oplus.drs.statistics;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.oplus.drs.statistics.agent.PageVisitAgent;
import com.oplus.drs.statistics.data.CommonBatchBean;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.drs.statistics.data.PeriodDataBean;
import com.oplus.drs.statistics.data.SettingKeyBean;
import com.oplus.drs.statistics.data.SettingKeyDataBean;
import com.oplus.systemui.plugins.r8.AbstractC0250i2;
import com.oplus.systemui.plugins.r8.AbstractC0421o6;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.AbstractC0656wi;
import com.oplus.systemui.plugins.r8.Ah;
import com.oplus.systemui.plugins.r8.Bh;
import com.oplus.systemui.plugins.r8.C0052b;
import com.oplus.systemui.plugins.r8.C0277j2;
import com.oplus.systemui.plugins.r8.Ch;
import com.oplus.systemui.plugins.r8.Dh;
import com.oplus.systemui.plugins.r8.Eh;
import com.oplus.systemui.plugins.r8.Gp;
import com.oplus.systemui.plugins.r8.Jj;
import com.oplus.systemui.plugins.r8.Kj;
import com.oplus.systemui.plugins.r8.R5;
import com.oplus.systemui.plugins.r8.RunnableC0683xh;
import com.oplus.systemui.plugins.r8.RunnableC0711yh;
import com.oplus.systemui.plugins.r8.RunnableC0739zh;
import com.oplus.systemui.plugins.r8.ar;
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
    public static volatile StatisticsExceptionHandler g;
    public String a;
    public static final Pattern b = Pattern.compile("^[a-zA-Z0-9\\_\\-]{1,64}$");
    public static volatile int c = -1;
    public static final PageVisitAgent e = new PageVisitAgent();
    public static final Kj f = new Kj(new Jj());
    public static final ConcurrentHashMap h = new ConcurrentHashMap();

    public static boolean b(String str, String str2) {
        if (str == null) {
            AbstractC0594uc.h("OplusTrack", "EventID is null!");
            return false;
        }
        if (!b.matcher(str).find()) {
            AbstractC0594uc.h("OplusTrack", "EventID format error!");
            return false;
        }
        if (str2 != null) {
            return true;
        }
        AbstractC0594uc.h("OplusTrack", "EventTag format error!");
        return false;
    }

    public static String c(CommonBean commonBean) {
        try {
            String logMap = commonBean.getLogMap();
            if (logMap != null) {
                return logMap;
            }
            AbstractC0594uc.K("OplusTrack", "read logMap for dump: logMap is null");
            return "null";
        } catch (Exception e2) {
            AbstractC0594uc.K("OplusTrack", "read logMap for dump failed: " + e2);
            return "<dump_err:" + e2.getClass().getSimpleName() + ">";
        }
    }

    public static void d(String str, String str2) {
        if (str == null) {
            AbstractC0594uc.K("OplusTrack", "logDumpInLines skipped: header is null");
            return;
        }
        if (str2 == null) {
            AbstractC0594uc.K("OplusTrack", "logDumpInLines skipped: logMap is null");
            return;
        }
        try {
            String str3 = str + ", logMap=" + str2;
            if (str3.length() <= 3072) {
                Log.i("OplusTrack-OplusTrack", str3);
                return;
            }
            Log.i("OplusTrack-OplusTrack", str + ", logMapLen=" + str2.length());
            int length = (str2.length() + 3007) / 3008;
            int i = 0;
            while (i < length) {
                int i2 = i * 3008;
                int iMin = Math.min(i2 + 3008, str2.length());
                StringBuilder sb = new StringBuilder();
                sb.append("onCommon dump logMap[");
                i++;
                sb.append(i);
                sb.append("/");
                sb.append(length);
                sb.append("]: ");
                sb.append(str2.substring(i2, iMin));
                Log.i("OplusTrack-OplusTrack", sb.toString());
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", "logDumpInLines failed: " + e2);
        }
    }

    public static OplusTrack getInstance(String str) {
        OplusTrack oplusTrack;
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("appCode is empty.");
        }
        ConcurrentHashMap concurrentHashMap = h;
        OplusTrack oplusTrack2 = (OplusTrack) concurrentHashMap.get(str);
        if (oplusTrack2 != null) {
            return oplusTrack2;
        }
        synchronized (OplusTrack.class) {
            try {
                oplusTrack = (OplusTrack) concurrentHashMap.get(str);
                if (oplusTrack == null) {
                    oplusTrack = new OplusTrack();
                    oplusTrack.a = str;
                    concurrentHashMap.put(str, oplusTrack);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oplusTrack;
    }

    public static void onDebug(Context context, String str, boolean z) {
        try {
            AbstractC0594uc.c = z;
            AbstractC0594uc.f("OplusTrack", "packageName:" + context.getPackageName() + ",isDebug:" + z);
            if (AbstractC0594uc.c) {
                ar.a(new Bh(context, str, z));
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public static synchronized void onError(Context context, String str) {
        try {
            AbstractC0594uc.f("OplusTrack", "onError...");
            if (g == null) {
                g = new StatisticsExceptionHandler(context, str);
                g.setStatisticsExceptionHandler();
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public static void removeSsoID(Context context) {
        try {
            AbstractC0594uc.f("OplusTrack", "removeSsoID");
            AbstractC0656wi.a.i("ssoid", "0");
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public static void setDebug(boolean z) {
        try {
            AbstractC0594uc.c = z;
            AbstractC0594uc.f("OplusTrack", "onDebug (no context) sdk and dcs isDebug:" + z);
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public static void setSessionTimeOut(Context context, int i) {
        AbstractC0594uc.f("OplusTrack", "setSession timeout is " + i);
        if (i > 0) {
            try {
                ((HashMap) AbstractC0656wi.a.c).put("session.timeout", String.valueOf(i));
            } catch (Exception e2) {
                AbstractC0594uc.h("OplusTrack", e2.toString());
            }
        }
    }

    public static void setSsoID(Context context, String str) {
        AbstractC0594uc.f("OplusTrack", "setSsoid ssoid is " + str);
        if (TextUtils.isEmpty(str) || str.equals("null")) {
            str = "0";
        }
        try {
            AbstractC0656wi.a.i("ssoid", str);
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public final void a(CommonBean commonBean, int i) {
        Context context = commonBean.getContext();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = c;
        if (i2 == -1 || jCurrentTimeMillis - d >= 60000) {
            if (context != null) {
                try {
                    int i3 = Settings.Global.getInt(context.getContentResolver(), "drs_track_log", 0) == 1 ? 1 : 0;
                    c = i3;
                    d = jCurrentTimeMillis;
                    if (i3 != 1) {
                        return;
                    }
                } catch (Exception e2) {
                    AbstractC0594uc.K("OplusTrack", "read dump switch failed: " + e2);
                    c = 0;
                    d = jCurrentTimeMillis;
                    return;
                }
            } else {
                if (i2 == -1) {
                    AbstractC0594uc.K("OplusTrack", "read dump switch skipped: context is null, no cache");
                    return;
                }
                AbstractC0594uc.K("OplusTrack", "read dump switch skipped: context is null, use stale cache=" + i2);
                if (i2 != 1) {
                    return;
                }
            }
        } else if (i2 != 1) {
            return;
        }
        try {
            d("onCommon dump: appCode=" + this.a + ", logTag=" + commonBean.getLogTag() + ", eventID=" + commonBean.getEventID() + ", flagSendTo=" + i, c(commonBean));
        } catch (Exception e3) {
            AbstractC0594uc.h("OplusTrack", "onCommon dump failed: " + e3);
        }
    }

    public void init(Context context, boolean z) {
        init(context, null, z);
    }

    public boolean isSupportStaticData(Context context) {
        return Gp.a(context);
    }

    public boolean onCommon(Context context, String str, String str2, Map<String, String> map) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setLogTag(str);
        commonBean.setEventID(str2);
        commonBean.setLogMap(map);
        return onCommon(commonBean, 1);
    }

    public boolean onCommonBatch(Context context, String str, String str2, List<Map<String, String>> list, int i) throws DataOverSizeException {
        return onCommonBatch(context, "", str, str2, list, i);
    }

    @Deprecated
    public void onDynamicEvent(Context context, int i, int i2, Map<String, String> map, Map<String, String> map2) {
        try {
            AbstractC0594uc.f("OplusTrack", "onDynamicEvent uploadMode:" + i + ",statId:" + i2);
            ar.a(new Eh(this, context, i, i2, map, map2));
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    @Deprecated
    public void onEventEnd(Context context, String str, String str2) {
        try {
            AbstractC0594uc.f("OplusTrack", "onEventEnd eventID:" + str + ",eventTag:" + str2);
            if (b(str, str2)) {
                ar.a(new RunnableC0739zh(this, context, str, str2, 2));
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    @Deprecated
    public void onEventStart(Context context, String str, String str2) {
        try {
            AbstractC0594uc.f("OplusTrack", "onEventStart eventID:" + str + ",eventTag:" + str2);
            if (b(str, str2)) {
                ar.a(new RunnableC0739zh(this, context, str, str2, 1));
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public void onKVEventEnd(Context context, String str, String str2) {
        try {
            AbstractC0594uc.f("OplusTrack", "onKVEventEnd eventID:" + str + ",eventTag:" + str2);
            if (b(str, str2)) {
                ar.a(new RunnableC0739zh(this, context, str, str2, 0));
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public void onKVEventStart(Context context, String str, Map<String, String> map, String str2) {
        try {
            AbstractC0594uc.f("OplusTrack", "onKVEventStart eventID:" + str + ",eventTag:" + str2 + ",eventMap:" + map);
            if (b(str, str2)) {
                ar.a(new RunnableC0711yh(this, context, str, map, str2));
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public void onPause(Context context) {
        try {
            AbstractC0594uc.f("OplusTrack", "onPause...");
            e.onPause(context, this.a);
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public void onResume(Context context) {
        try {
            AbstractC0594uc.f("OplusTrack", "onResume...");
            e.onResume(context, this.a);
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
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
        AbstractC0594uc.f("OplusTrack", "onSpecialAppStart appCode:" + this.a);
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
    public void onStaticEvent(Context context, int i, int i2, String str, String str2, String str3, Map<String, String> map) {
        try {
            AbstractC0594uc.f("OplusTrack", "onStaticEvent uploadMode:" + i + ",statId:" + i2 + ",setId:" + str + ",setValue:" + str2 + ",remark:" + str3);
            ar.a(new RunnableC0683xh(this, context, i, i2, str, str2, str3, map));
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public void init(Context context, OTrackConfig oTrackConfig, boolean z) {
        Application application;
        if (context instanceof Application) {
            application = (Application) context;
        } else {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = context;
            }
            application = applicationContext instanceof Application ? (Application) applicationContext : null;
        }
        if (application != null) {
            C0277j2 c0277j2 = AbstractC0250i2.a;
            synchronized (c0277j2) {
                if (!c0277j2.c) {
                    application.registerActivityLifecycleCallbacks(c0277j2);
                    c0277j2.c = true;
                }
            }
        }
        OTrackContext.createIfNeed(this.a, context, oTrackConfig);
        OTrackContext.setCatPassed(z);
        if (oTrackConfig != null) {
            AbstractC0594uc.c = oTrackConfig.getEnv() == 1;
        }
        onError(context, this.a);
    }

    public boolean onCommonBatch(Context context, String str, String str2, String str3, List<Map<String, String>> list, int i) throws DataOverSizeException {
        CommonBatchBean commonBatchBean = new CommonBatchBean(context);
        commonBatchBean.setAppId(str);
        commonBatchBean.setLogTag(str2);
        commonBatchBean.setEventID(str3);
        commonBatchBean.setLogMap(list);
        return onCommon(commonBatchBean, i);
    }

    public boolean onCommon(Context context, String str, String str2, Map<String, String> map, int i) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setLogTag(str);
        commonBean.setEventID(str2);
        commonBean.setLogMap(map);
        return onCommon(commonBean, i);
    }

    @Deprecated
    public void onEventEnd(Context context, String str) {
        try {
            AbstractC0594uc.f("OplusTrack", "onEventEnd eventID:" + str);
            if (b(str, "")) {
                ar.a(new Ah(this, context, str, 2));
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    @Deprecated
    public void onEventStart(Context context, String str) {
        try {
            AbstractC0594uc.f("OplusTrack", "onEventStart eventID:" + str);
            if (b(str, "")) {
                ar.a(new Ah(this, context, str, 1));
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public void onKVEventEnd(Context context, String str) {
        try {
            AbstractC0594uc.f("OplusTrack", "onKVEventEnd eventID:" + str);
            if (b(str, "")) {
                ar.a(new Ah(this, context, str, 0));
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public void onKVEventStart(Context context, String str, Map<String, String> map) {
        try {
            AbstractC0594uc.f("OplusTrack", "onKVEventStart eventID:" + str);
            if (b(str, "")) {
                ar.a(new R5(2, this, context, str, map));
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public void onSettingKeyUpdate(Context context, SettingKeyDataBean settingKeyDataBean) {
        try {
            AbstractC0594uc.f("OplusTrack", "onSettingKeyUpdate logTag:" + settingKeyDataBean.getLogTag() + ", eventID:" + settingKeyDataBean.getEventID() + ", keys:" + settingKeyDataBean.getLogMap());
            if (TextUtils.isEmpty(settingKeyDataBean.getLogTag())) {
                AbstractC0594uc.h("OplusTrack", "Send data failed! logTag is null.");
            } else {
                ar.a(new Dh(this, context, settingKeyDataBean, 1));
            }
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public void onStaticDataUpdate(Context context, PeriodDataBean periodDataBean) {
        try {
            AbstractC0594uc.f("OplusTrack", "onStaticDataUpdate logTag:" + periodDataBean.getLogTag() + ", eventID:" + periodDataBean.getEventID());
            ar.a(new Dh(this, context, periodDataBean, 0));
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
        }
    }

    public boolean onCommon(Context context, String str, String str2, Map<String, String> map, int i, int i2) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setLogTag(str);
        commonBean.setEventID(str2);
        commonBean.setLogMap(map);
        commonBean.setAppId(i);
        return onCommon(commonBean, i2);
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

    public boolean onCommon(CommonBean commonBean, int i) {
        long j;
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        sb.append(str);
        sb.append("_");
        sb.append(commonBean.getLogTag());
        sb.append("_");
        sb.append(commonBean.getEventID());
        String string = sb.toString();
        Kj kj = f;
        LruCache lruCache = kj.c;
        Queue linkedList = (Queue) lruCache.get(string);
        if (linkedList == null) {
            linkedList = new LinkedList();
            lruCache.put(string, linkedList);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        linkedList.add(Long.valueOf(jElapsedRealtime));
        Object objPeek = linkedList.peek();
        while (true) {
            Long l = (Long) objPeek;
            j = kj.b;
            if (l == null || l.longValue() >= jElapsedRealtime - j) {
                break;
            }
            linkedList.poll();
            objPeek = linkedList.peek();
        }
        long size = linkedList.size();
        long j2 = kj.a;
        boolean z = size <= j2;
        if (!z && size % ((long) 10) == 1) {
            AbstractC0594uc.K("FireWall", "Chatty!!! Allow " + j2 + "/" + j + "ms, but " + string + " request " + size + " in the recent period.");
        }
        if (!z) {
            C0052b c0052b = AbstractC0421o6.a;
            c0052b.getClass();
            Context context = commonBean.getContext();
            Context applicationContext = context.getApplicationContext();
            ar.a(new R5(1, c0052b, applicationContext != null ? applicationContext : context, str, commonBean));
            return false;
        }
        try {
            String str2 = "onCommon logTag is " + commonBean.getLogTag() + ",eventID:" + commonBean.getEventID() + ",flagSendTo:" + i;
            if (AbstractC0594uc.c) {
                Log.v("OplusTrack-".concat("OplusTrack"), str2);
            }
            a(commonBean, i);
            if ((i & 1) == 1) {
                ar.a(new Ch(this, commonBean, 0));
            }
            if ((i & 2) == 2) {
                ar.a(new Ch(this, commonBean, 1));
            }
            return true;
        } catch (Exception e2) {
            AbstractC0594uc.h("OplusTrack", e2.toString());
            return false;
        }
    }
}
