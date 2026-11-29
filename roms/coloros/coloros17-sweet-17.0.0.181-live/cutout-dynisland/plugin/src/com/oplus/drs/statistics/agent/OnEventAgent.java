package com.oplus.drs.statistics.agent;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.drs.statistics.data.AppLogBean;
import com.oplus.drs.statistics.data.DynamicEventBean;
import com.oplus.drs.statistics.data.StaticEventBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.AbstractC0656wi;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.utrace.lib.ConstValuesKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class OnEventAgent {
    public static void a(JSONObject jSONObject, Map map) {
        if (map == null || map.size() == 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            for (String str : map.keySet()) {
                jSONObject2.put(str, map.get(str));
            }
            String strReplaceAll = jSONObject2.toString().replaceAll("\"", "");
            jSONObject.put("eventInfo", strReplaceAll.substring(1, strReplaceAll.length() - 1));
        } catch (Exception e) {
            AbstractC0594uc.h("OnEventAgent", e.toString());
        }
    }

    public static void b(Context context, String str, String str2, JSONObject jSONObject) throws Throwable {
        SimplerRouter.getInstance().addTrackEvent(context, str, new AppLogBean(context, str2, jSONObject.toString()));
    }

    public static JSONObject getDynamicEventObject(int i, String str, Map<String, String> map, Map<String, String> map2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("statID", i);
            jSONObject.put("clientTime", str);
            if (map != null && map.size() != 0) {
                try {
                    for (String str2 : map.keySet()) {
                        jSONObject.put(str2, map.get(str2));
                    }
                } catch (Exception e) {
                    AbstractC0594uc.h("OnEventAgent", e.toString());
                }
            }
            a(jSONObject, map2);
        } catch (Exception e2) {
            AbstractC0594uc.h("OnEventAgent", e2.toString());
        }
        return jSONObject;
    }

    public static JSONObject getEventObject(String str, String str2, int i, String str3, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("eventID", str);
            jSONObject.put("eventCount", i);
            jSONObject.put("eventTime", str3);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("eventTag", str2);
            }
            if (j != 0) {
                jSONObject.put(StatisticsTrackUtil.KEY_DURATION, j);
                return jSONObject;
            }
        } catch (Exception e) {
            AbstractC0594uc.h("OnEventAgent", e.toString());
        }
        return jSONObject;
    }

    public static JSONObject getKVEventObject(String str, Map<String, String> map, String str2, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("eventID", str);
            jSONObject.put("eventTime", str2);
            if (j > 0) {
                jSONObject.put(StatisticsTrackUtil.KEY_DURATION, j);
            }
            if (map != null && map.size() > 0) {
                for (String str3 : map.keySet()) {
                    jSONObject.put(str3, map.get(str3));
                }
            }
        } catch (Exception e) {
            AbstractC0594uc.h("OnEventAgent", e.toString());
        }
        return jSONObject;
    }

    public static JSONObject getStaticLogObject(int i, String str, String str2, String str3, String str4, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("statID", i);
            jSONObject.put("clientTime", str);
            jSONObject.put("setID", str2);
            jSONObject.put("setValue", str3);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("remark", str4);
            }
            a(jSONObject, map);
            return jSONObject;
        } catch (Exception e) {
            AbstractC0594uc.h("OnEventAgent", e.toString());
            return jSONObject;
        }
    }

    public static void onDynamicEvent(Context context, String str, int i, int i2, Map<String, String> map, Map<String, String> map2) throws Throwable {
        recordDynamicEvent(context, str, i, i2, AbstractC0594uc.j(), map, map2);
    }

    public static void onEvent(Context context, String str, String str2, String str3, int i, long j) throws Throwable {
        recordEvent(context, str, str2, str3, i, AbstractC0594uc.j(), j);
    }

    public static void onEventEnd(Context context, String str, String str2, String str3) throws Throwable {
        recordEventEnd(context, str, str2, str3, System.currentTimeMillis());
    }

    public static void onEventStart(Context context, String str, String str2, String str3) {
        AbstractC0656wi.a(str, str2, str3, System.currentTimeMillis());
    }

    public static void onKVEvent(Context context, String str, String str2, Map<String, String> map, long j) throws Throwable {
        recordKVEvent(context, str, str2, map, AbstractC0594uc.j(), j);
    }

    public static void onKVEventEnd(Context context, String str, String str2, String str3) throws Throwable {
        recordKVEventEnd(context, str, str2, str3, System.currentTimeMillis());
    }

    public static void onKVEventStart(Context context, String str, String str2, Map<String, String> map, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC0656wi.b(str, str2, getKVEventObject(str2, map, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(jCurrentTimeMillis)), jCurrentTimeMillis).toString(), str3);
    }

    public static void onStaticEvent(Context context, String str, int i, int i2, String str2, String str3, String str4, Map<String, String> map) throws Throwable {
        recordStaticLog(context, str, i, i2, AbstractC0594uc.j(), str2, str3, str4, map);
    }

    public static void recordDynamicEvent(Context context, String str, int i, int i2, String str2, Map<String, String> map, Map<String, String> map2) throws Throwable {
        SimplerRouter.getInstance().addTrackEvent(context, str, new DynamicEventBean(context, i, getDynamicEventObject(i2, str2, map, map2).toString()));
    }

    public static void recordEvent(Context context, String str, String str2, String str3, int i, String str4, long j) throws Throwable {
        b(context, str, StatisticsTrackUtil.KEY_EVENT, getEventObject(str2, str3, i, str4, j));
    }

    public static void recordEventEnd(Context context, String str, String str2, String str3, long j) throws Throwable {
        try {
            C0248i0 c0248i0 = AbstractC0656wi.a;
            long jF = AbstractC0656wi.a.f("event.start" + str2 + "_" + str3 + "_" + str, 0L);
            String str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(jF));
            long j2 = j - jF;
            if (j2 <= ConstValuesKt.WEEK && j2 >= 0) {
                b(context, str, StatisticsTrackUtil.KEY_EVENT, getEventObject(str2, str3, 1, str4, j2));
                AbstractC0656wi.a(str, str2, str3, 0L);
                return;
            }
            AbstractC0656wi.a(str, str2, str3, 0L);
        } catch (Exception e) {
            AbstractC0594uc.h("OnEventAgent", e.toString());
        }
    }

    public static void recordKVEvent(Context context, String str, String str2, Map<String, String> map, String str3, long j) throws Throwable {
        b(context, str, "ekv", getKVEventObject(str2, map, str3, j));
    }

    public static void recordKVEventEnd(Context context, String str, String str2, String str3, long j) throws Throwable {
        try {
            C0248i0 c0248i0 = AbstractC0656wi.a;
            String strG = AbstractC0656wi.a.g("kv.start" + str2 + "_" + str3 + "_" + str, "");
            if (TextUtils.isEmpty(strG)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strG);
            long j2 = j - jSONObject.getLong(StatisticsTrackUtil.KEY_DURATION);
            if (j2 <= ConstValuesKt.WEEK && j2 >= 0) {
                jSONObject.put(StatisticsTrackUtil.KEY_DURATION, j2);
                b(context, str, "ekv", jSONObject);
                AbstractC0656wi.b(str, str2, "", str3);
                return;
            }
            AbstractC0656wi.b(str, str2, "", str3);
        } catch (Exception e) {
            AbstractC0594uc.h("OnEventAgent", e.toString());
        }
    }

    public static void recordStaticLog(Context context, String str, int i, int i2, String str2, String str3, String str4, String str5, Map<String, String> map) throws Throwable {
        SimplerRouter.getInstance().addTrackEvent(context, str, new StaticEventBean(context, i, getStaticLogObject(i2, str2, str3, str4, str5, map).toString()));
    }
}
