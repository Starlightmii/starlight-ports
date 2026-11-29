package com.oplus.drs.statistics.agent;

import a.a;
import a8.e;
import android.content.Context;
import android.text.TextUtils;
import com.oplus.drs.statistics.data.AppLogBean;
import com.oplus.drs.statistics.data.DynamicEventBean;
import com.oplus.drs.statistics.data.StaticEventBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import j8.c;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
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
        } catch (Exception e3) {
            a.r("OnEventAgent", e3.toString());
        }
    }

    public static void b(Context context, String str, String str2, JSONObject jSONObject) {
        SimplerRouter.getInstance().addTrackEvent(context, str, new AppLogBean(context, str2, jSONObject.toString()));
    }

    public static JSONObject getDynamicEventObject(int i9, String str, Map<String, String> map, Map<String, String> map2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("statID", i9);
            jSONObject.put("clientTime", str);
            if (map != null && map.size() != 0) {
                try {
                    for (String str2 : map.keySet()) {
                        jSONObject.put(str2, map.get(str2));
                    }
                } catch (Exception e3) {
                    a.r("OnEventAgent", e3.toString());
                }
            }
            a(jSONObject, map2);
        } catch (Exception e10) {
            a.r("OnEventAgent", e10.toString());
        }
        return jSONObject;
    }

    public static JSONObject getEventObject(String str, String str2, int i9, String str3, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("eventID", str);
            jSONObject.put("eventCount", i9);
            jSONObject.put("eventTime", str3);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("eventTag", str2);
            }
            if (j2 != 0) {
                jSONObject.put("duration", j2);
            }
        } catch (Exception e3) {
            a.r("OnEventAgent", e3.toString());
        }
        return jSONObject;
    }

    public static JSONObject getKVEventObject(String str, Map<String, String> map, String str2, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("eventID", str);
            jSONObject.put("eventTime", str2);
            if (j2 > 0) {
                jSONObject.put("duration", j2);
            }
            if (map != null && map.size() > 0) {
                for (String str3 : map.keySet()) {
                    jSONObject.put(str3, map.get(str3));
                }
            }
        } catch (Exception e3) {
            a.r("OnEventAgent", e3.toString());
        }
        return jSONObject;
    }

    public static JSONObject getStaticLogObject(int i9, String str, String str2, String str3, String str4, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("statID", i9);
            jSONObject.put("clientTime", str);
            jSONObject.put("setID", str2);
            jSONObject.put("setValue", str3);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("remark", str4);
            }
            a(jSONObject, map);
        } catch (Exception e3) {
            a.r("OnEventAgent", e3.toString());
        }
        return jSONObject;
    }

    public static void onDynamicEvent(Context context, String str, int i9, int i10, Map<String, String> map, Map<String, String> map2) {
        recordDynamicEvent(context, str, i9, i10, e.A(), map, map2);
    }

    public static void onEvent(Context context, String str, String str2, String str3, int i9, long j2) {
        recordEvent(context, str, str2, str3, i9, e.A(), j2);
    }

    public static void onEventEnd(Context context, String str, String str2, String str3) {
        recordEventEnd(context, str, str2, str3, System.currentTimeMillis());
    }

    public static void onEventStart(Context context, String str, String str2, String str3) {
        hb.a.a(str, str2, str3, System.currentTimeMillis());
    }

    public static void onKVEvent(Context context, String str, String str2, Map<String, String> map, long j2) {
        recordKVEvent(context, str, str2, map, e.A(), j2);
    }

    public static void onKVEventEnd(Context context, String str, String str2, String str3) {
        recordKVEventEnd(context, str, str2, str3, System.currentTimeMillis());
    }

    public static void onKVEventStart(Context context, String str, String str2, Map<String, String> map, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        hb.a.b(str, str2, getKVEventObject(str2, map, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(jCurrentTimeMillis)), jCurrentTimeMillis).toString(), str3);
    }

    public static void onStaticEvent(Context context, String str, int i9, int i10, String str2, String str3, String str4, Map<String, String> map) {
        recordStaticLog(context, str, i9, i10, e.A(), str2, str3, str4, map);
    }

    public static void recordDynamicEvent(Context context, String str, int i9, int i10, String str2, Map<String, String> map, Map<String, String> map2) {
        SimplerRouter.getInstance().addTrackEvent(context, str, new DynamicEventBean(context, i9, getDynamicEventObject(i10, str2, map, map2).toString()));
    }

    public static void recordEvent(Context context, String str, String str2, String str3, int i9, String str4, long j2) {
        b(context, str, "event", getEventObject(str2, str3, i9, str4, j2));
    }

    public static void recordEventEnd(Context context, String str, String str2, String str3, long j2) {
        try {
            c cVar = hb.a.f9617a;
            long j3 = hb.a.f9617a.j("event.start" + str2 + "_" + str3 + "_" + str, 0L);
            String str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j3));
            long j4 = j2 - j3;
            if (j4 <= 604800000 && j4 >= 0) {
                b(context, str, "event", getEventObject(str2, str3, 1, str4, j4));
                hb.a.a(str, str2, str3, 0L);
                return;
            }
            hb.a.a(str, str2, str3, 0L);
        } catch (Exception e3) {
            a.r("OnEventAgent", e3.toString());
        }
    }

    public static void recordKVEvent(Context context, String str, String str2, Map<String, String> map, String str3, long j2) {
        b(context, str, "ekv", getKVEventObject(str2, map, str3, j2));
    }

    public static void recordKVEventEnd(Context context, String str, String str2, String str3, long j2) {
        try {
            c cVar = hb.a.f9617a;
            String strK = hb.a.f9617a.k("kv.start" + str2 + "_" + str3 + "_" + str, "");
            if (TextUtils.isEmpty(strK)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strK);
            long j3 = j2 - jSONObject.getLong("duration");
            if (j3 <= 604800000 && j3 >= 0) {
                jSONObject.put("duration", j3);
                b(context, str, "ekv", jSONObject);
                hb.a.b(str, str2, "", str3);
                return;
            }
            hb.a.b(str, str2, "", str3);
        } catch (Exception e3) {
            a.r("OnEventAgent", e3.toString());
        }
    }

    public static void recordStaticLog(Context context, String str, int i9, int i10, String str2, String str3, String str4, String str5, Map<String, String> map) {
        SimplerRouter.getInstance().addTrackEvent(context, str, new StaticEventBean(context, i9, getStaticLogObject(i10, str2, str3, str4, str5, map).toString()));
    }
}
