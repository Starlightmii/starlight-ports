package com.oplus.drs.core.provider;

import android.content.ContentValues;
import android.text.TextUtils;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;
import t9.b;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public final class DcsCompatEventConverter {
    public static final int DATA_TYPE_COMMON_MIX_LIST = 2000;
    public static final String EVT_APP_ID = "appId";
    public static final String EVT_EVENT_ID = "eventId";
    public static final String EVT_EVENT_TIME_MS = "eventTimeMs";
    public static final String EVT_LOG_MAP = "logMap";
    public static final String EVT_LOG_TAG = "logTag";
    public static final String EXTRA_FROM_FRAMEWORK = "from_framework_provider";
    public static final String KEY_APP_NAME = "appName";
    public static final String KEY_APP_PACKAGE = "appPackage";
    public static final String KEY_APP_VERSION = "appVersion";
    public static final String KEY_DATA_LIST = "dataList";
    public static final String KEY_DATA_TYPE = "dataType";
    private static final String TAG = "DcsCompatEventConverter";

    private DcsCompatEventConverter() {
    }

    public static List<OTrackEvent> convert(ContentValues contentValues, String str) {
        OTrackEvent oTrackEventConvertOne;
        ArrayList arrayList = new ArrayList();
        if (contentValues == null) {
            d.k(TAG, "convert: null ContentValues");
            return arrayList;
        }
        Integer asInteger = contentValues.getAsInteger(KEY_DATA_TYPE);
        if (asInteger == null || asInteger.intValue() != 2000) {
            d.k(TAG, "convert: unsupported dataType=" + asInteger + ", only COMMON_MIX_LIST(2000) is supported");
            return arrayList;
        }
        String asString = contentValues.getAsString(KEY_DATA_LIST);
        if (TextUtils.isEmpty(asString)) {
            d.k(TAG, "convert: empty dataList");
            return arrayList;
        }
        if (TextUtils.isEmpty(str)) {
            str = "android";
        }
        String strOptStringFromValues = optStringFromValues(contentValues, "appPackage");
        String strOptStringFromValues2 = optStringFromValues(contentValues, KEY_APP_VERSION);
        try {
            JSONArray jSONArray = new JSONArray(asString);
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                if (jSONObjectOptJSONObject != null && (oTrackEventConvertOne = convertOne(jSONObjectOptJSONObject, str, strOptStringFromValues, strOptStringFromValues2)) != null) {
                    arrayList.add(oTrackEventConvertOne);
                }
            }
        } catch (Throwable th) {
            d.i(TAG, "convert: parse dataList failed: " + th.getMessage());
        }
        d.j(TAG, "convert: parsed " + arrayList.size() + " events from caller=" + str);
        return arrayList;
    }

    private static OTrackEvent convertOne(JSONObject jSONObject, String str, String str2, String str3) {
        Object objOpt = jSONObject.opt("appId");
        if (objOpt == null) {
            return null;
        }
        String strValueOf = String.valueOf(objOpt);
        if (!TextUtils.isEmpty(strValueOf) && !"0".equals(strValueOf)) {
            String strOptString = jSONObject.optString(EVT_LOG_TAG, "");
            String strOptString2 = jSONObject.optString(EVT_EVENT_ID, "");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                long jOptLong = jSONObject.optLong(EVT_EVENT_TIME_MS, System.currentTimeMillis());
                b bVar = new b(strOptString, strOptString2, parseLogMap(jSONObject.optString(EVT_LOG_MAP, "")), strValueOf, TrackType.DCS, 0);
                bVar.f13159g = jOptLong;
                bVar.f13173u = UUID.randomUUID().toString();
                bVar.f13164l = DcsCompatKeyHolder.APP_KEY;
                bVar.f13165m = DcsCompatKeyHolder.APP_SECRET;
                bVar.f13168p = str;
                if (!TextUtils.isEmpty(str3)) {
                    bVar.f13169q = str3;
                }
                bVar.f13163k.put(EXTRA_FROM_FRAMEWORK, "1");
                if (!TextUtils.isEmpty(str2)) {
                    bVar.f13163k.put("framework_app_package", str2);
                }
                return bVar.a();
            }
            d.k(TAG, "convertOne: skip event with empty group/id, appId=".concat(strValueOf));
        }
        return null;
    }

    private static String optStringFromValues(ContentValues contentValues, String str) {
        Object obj = contentValues.get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private static Map<String, Object> parseLogMap(String str) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.opt(next));
            }
        } catch (Throwable th) {
            d.k(TAG, "parseLogMap failed, fallback to raw payload: " + th.getMessage());
            map.put("raw_log_map", str);
        }
        return map;
    }
}
