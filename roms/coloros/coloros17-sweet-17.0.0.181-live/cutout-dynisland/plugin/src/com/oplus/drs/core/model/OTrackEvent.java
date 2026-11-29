package com.oplus.drs.core.model;

import android.text.TextUtils;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0292jh;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OTrackEvent {
    public static final int LOCAL_TIME = 2;
    public static final int NTP_TIME = 1;
    public String app_id;
    public String app_key;
    public String app_secret;
    public String app_uuid;
    public String channel;
    public String client_id;
    public int client_type;
    public String custom_client_id;
    public JSONObject custom_header;
    public String duid;
    public String event_access;
    public final String event_group;
    public final String event_id;
    public final Map<String, Object> event_info;
    public long event_time;
    public int event_time_type;
    private final Map<String, Object> extra_data;
    public String feedback_region;
    public String ouid;
    public String pkgName;
    public int pkgVersionCode;
    public String pkgVersionName;
    public String region;
    public final int sdk_version;
    public final String sequence_id;
    public final String session_id;
    public final TrackType source_sdk;
    public String user_id;
    public String user_token;
    public String uuid;

    public /* synthetic */ OTrackEvent(C0292jh c0292jh, int i) {
        this(c0292jh);
    }

    public static OTrackEvent fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = 0;
            C0292jh c0292jh = new C0292jh(jSONObject.optString("event_group", ""), jSONObject.optString("event_id", ""), parseEventInfo(jSONObject), jSONObject.optString("app_id", ""), TrackType.valueOf(jSONObject.optString("source_sdk", "UNIFIED")), jSONObject.optInt("sdk_version", 0));
            c0292jh.g = jSONObject.optLong("event_time", System.currentTimeMillis());
            c0292jh.h = jSONObject.optInt("event_time_type", 2);
            c0292jh.i = jSONObject.optString("session_id", "");
            c0292jh.j = jSONObject.optString("sequence_id", "");
            c0292jh.k = new HashMap(AbstractC0594uc.s(jSONObject.optJSONObject("extra_data")));
            c0292jh.l = jSONObject.optString("app_key", null);
            c0292jh.m = jSONObject.optString("app_secret", null);
            c0292jh.n = jSONObject.optJSONObject("custom_header");
            c0292jh.o = jSONObject.optString("channel", null);
            c0292jh.p = jSONObject.optString("pkg_name", null);
            c0292jh.q = jSONObject.optString("pkg_version_name", null);
            c0292jh.r = jSONObject.optInt("pkg_version_code", 0);
            c0292jh.s = jSONObject.optString("duid", null);
            c0292jh.t = jSONObject.optString("ouid", null);
            c0292jh.v = jSONObject.optString("client_id", null);
            c0292jh.w = jSONObject.optInt("client_type", 0);
            c0292jh.x = jSONObject.optString("app_uuid", null);
            c0292jh.y = jSONObject.optString("event_access", null);
            c0292jh.z = jSONObject.optString("user_id", null);
            c0292jh.A = jSONObject.optString("custom_client_id", null);
            c0292jh.B = jSONObject.optString("region", null);
            c0292jh.C = jSONObject.optString("feedback_region", null);
            String strOptString = jSONObject.optString("uuid", null);
            if (strOptString != null && !strOptString.isEmpty()) {
                c0292jh.u = strOptString;
            }
            return new OTrackEvent(c0292jh, i);
        } catch (Exception unused) {
            return null;
        }
    }

    public static List<OTrackEvent> fromJsonArray(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                OTrackEvent oTrackEventFromJson = fromJson(jSONArray.getJSONObject(i).toString());
                if (oTrackEventFromJson != null) {
                    arrayList.add(oTrackEventFromJson);
                }
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    public static OTrackEvent fromTrackBeanJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("$event_group", "");
            String strOptString2 = jSONObject.optString("$event_id", "");
            String strOptString3 = jSONObject.optString("$event_info", "{}");
            long jOptLong = jSONObject.optLong("$event_time", System.currentTimeMillis());
            int iOptInt = jSONObject.optInt("$event_time_type", 2);
            String strOptString4 = jSONObject.optString("$session_id", "");
            String strOptString5 = jSONObject.optString("$sequence_id", "");
            C0292jh c0292jh = new C0292jh(strOptString, strOptString2, AbstractC0594uc.s(new JSONObject(strOptString3)), "", TrackType.OBUS, 0);
            c0292jh.g = jOptLong;
            c0292jh.h = iOptInt;
            c0292jh.i = strOptString4;
            c0292jh.j = strOptString5;
            return new OTrackEvent(c0292jh, 0);
        } catch (Exception unused) {
            return null;
        }
    }

    private static Map<String, Object> parseEventInfo(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_info");
        if (jSONObjectOptJSONObject != null) {
            return AbstractC0594uc.s(jSONObjectOptJSONObject);
        }
        String strOptString = jSONObject.optString("event_info", "");
        if (!strOptString.isEmpty()) {
            try {
                return AbstractC0594uc.s(new JSONObject(strOptString));
            } catch (JSONException unused) {
            }
        }
        return new HashMap();
    }

    public int calculateSize() {
        return toJson().getBytes().length;
    }

    public String getAppId() {
        return this.app_id;
    }

    public String getAppKey() {
        return this.app_key;
    }

    public String getEventGroup() {
        return this.event_group;
    }

    public String getEventId() {
        return this.event_id;
    }

    public Map<String, Object> getEventInfo() {
        return this.event_info;
    }

    public String getEventInfoAsString() {
        return AbstractC0594uc.u(this.event_info).toString();
    }

    public long getEventTime() {
        return this.event_time;
    }

    public int getEventTimeType() {
        return this.event_time_type;
    }

    public Map<String, Object> getExtraData() {
        return this.extra_data;
    }

    public int getSdkVersion() {
        return this.sdk_version;
    }

    public String getSequenceId() {
        return this.sequence_id;
    }

    public String getSessionId() {
        return this.session_id;
    }

    public TrackType getSourceSDK() {
        return this.source_sdk;
    }

    public String toJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_group", this.event_group);
            jSONObject.put("event_id", this.event_id);
            jSONObject.put("event_info", AbstractC0594uc.u(this.event_info));
            jSONObject.put("app_id", this.app_id);
            jSONObject.put("event_time", this.event_time);
            jSONObject.put("event_time_type", this.event_time_type);
            jSONObject.put("session_id", this.session_id);
            jSONObject.put("sequence_id", this.sequence_id);
            jSONObject.put("source_sdk", this.source_sdk.name());
            jSONObject.put("sdk_version", this.sdk_version);
            jSONObject.put("extra_data", AbstractC0594uc.u(this.extra_data));
            String str = this.app_key;
            if (str != null) {
                jSONObject.put("app_key", str);
            }
            String str2 = this.app_secret;
            if (str2 != null) {
                jSONObject.put("app_secret", str2);
            }
            JSONObject jSONObject2 = this.custom_header;
            if (jSONObject2 != null) {
                jSONObject.put("custom_header", jSONObject2);
            }
            String str3 = this.channel;
            if (str3 != null) {
                jSONObject.put("channel", str3);
            }
            String str4 = this.pkgName;
            if (str4 != null) {
                jSONObject.put("pkg_name", str4);
            }
            String str5 = this.pkgVersionName;
            if (str5 != null) {
                jSONObject.put("pkg_version_name", str5);
            }
            int i = this.pkgVersionCode;
            if (i != 0) {
                jSONObject.put("pkg_version_code", i);
            }
            String str6 = this.uuid;
            if (str6 != null) {
                jSONObject.put("uuid", str6);
            }
            String str7 = this.duid;
            if (str7 != null) {
                jSONObject.put("duid", str7);
            }
            String str8 = this.ouid;
            if (str8 != null) {
                jSONObject.put("ouid", str8);
            }
            String str9 = this.client_id;
            if (str9 != null) {
                jSONObject.put("client_id", str9);
            }
            int i2 = this.client_type;
            if (i2 != 0) {
                jSONObject.put("client_type", i2);
            }
            String str10 = this.app_uuid;
            if (str10 != null) {
                jSONObject.put("app_uuid", str10);
            }
            String str11 = this.event_access;
            if (str11 != null) {
                jSONObject.put("event_access", str11);
            }
            String str12 = this.user_id;
            if (str12 != null) {
                jSONObject.put("user_id", str12);
            }
            String str13 = this.custom_client_id;
            if (str13 != null) {
                jSONObject.put("custom_client_id", str13);
            }
            String str14 = this.region;
            if (str14 != null) {
                jSONObject.put("region", str14);
            }
            String str15 = this.feedback_region;
            if (str15 != null) {
                jSONObject.put("feedback_region", str15);
            }
            String str16 = this.user_token;
            if (str16 != null) {
                jSONObject.put("user_token", str16);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{}";
        }
    }

    public String toSimpleString() {
        return "OTrackEvent{appId=" + this.app_id + ", eventGroup='" + this.event_group + "', eventId='" + this.event_id + "', callinPkg='" + this.pkgName + "', eventTime=" + this.event_time + ", timeType=" + this.event_time_type + ", tackInfoId=" + this.uuid + ", sequence_id=" + this.sequence_id + ", session_id=" + this.session_id + '}';
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OTrackEvent{event_group='");
        sb.append(this.event_group);
        sb.append("', event_id='");
        sb.append(this.event_id);
        sb.append("', app_id='");
        sb.append(this.app_id);
        sb.append("', event_time=");
        sb.append(this.event_time);
        sb.append(", event_time_type=");
        sb.append(this.event_time_type);
        sb.append(", session_id='");
        sb.append(this.session_id);
        sb.append("', sequence_id='");
        sb.append(this.sequence_id);
        sb.append("', source_sdk=");
        sb.append(this.source_sdk);
        sb.append(", sdk_version=");
        sb.append(this.sdk_version);
        sb.append(", event_info_size=");
        Map<String, Object> map = this.event_info;
        boolean z = false;
        sb.append(map != null ? map.size() : 0);
        sb.append(", extra_data_size=");
        Map<String, Object> map2 = this.extra_data;
        sb.append(map2 != null ? map2.size() : 0);
        if (this.pkgName != null) {
            sb.append(", pkgName='");
            sb.append(this.pkgName);
            sb.append('\'');
        }
        if (this.channel != null) {
            sb.append(", channel='");
            sb.append(this.channel);
            sb.append('\'');
        }
        if (this.app_key != null) {
            sb.append(", app_key='");
            sb.append(this.app_key);
            sb.append('\'');
        }
        if (this.duid != null) {
            sb.append(", duidValid=");
            String str = this.duid;
            sb.append((str == null || str.isEmpty() || str.length() < 10 || "0000".equals(str)) ? false : true);
        }
        if (this.ouid != null) {
            sb.append(", ouidValid=");
            String str2 = this.ouid;
            if (str2 != null && !str2.isEmpty() && str2.length() >= 10 && !"0000".equals(str2)) {
                z = true;
            }
            sb.append(z);
        }
        if (this.uuid != null) {
            sb.append(", uuid='");
            sb.append(this.uuid);
            sb.append('\'');
        }
        sb.append('}');
        return sb.toString();
    }

    public String toTrackBeanJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("$event_group", this.event_group);
            jSONObject.put("$event_id", this.event_id);
            jSONObject.put("$event_time", this.event_time);
            jSONObject.put("$event_time_type", this.event_time_type);
            jSONObject.put("$session_id", this.session_id);
            jSONObject.put("$sequence_id", this.sequence_id);
            jSONObject.put("$event_info", getEventInfoAsString());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{}";
        }
    }

    public boolean validate() {
        return (getEventGroup() == null || getEventGroup().isEmpty() || getEventId() == null || getEventId().isEmpty() || TextUtils.isEmpty(getAppId()) || getEventTime() <= 0 || getSequenceId() == null || getSequenceId().isEmpty()) ? false : true;
    }

    private OTrackEvent(C0292jh c0292jh) {
        this.event_group = c0292jh.a;
        this.event_id = c0292jh.b;
        this.event_info = c0292jh.c;
        this.app_id = c0292jh.d;
        this.event_time = c0292jh.g;
        this.event_time_type = c0292jh.h;
        this.session_id = c0292jh.i;
        this.sequence_id = c0292jh.j;
        this.source_sdk = c0292jh.e;
        this.sdk_version = c0292jh.f;
        this.extra_data = c0292jh.k;
        this.app_key = c0292jh.l;
        this.app_secret = c0292jh.m;
        this.custom_header = c0292jh.n;
        this.channel = c0292jh.o;
        this.pkgName = c0292jh.p;
        this.pkgVersionName = c0292jh.q;
        this.pkgVersionCode = c0292jh.r;
        this.duid = c0292jh.s;
        this.ouid = c0292jh.t;
        this.uuid = c0292jh.u;
        this.client_id = c0292jh.v;
        this.client_type = c0292jh.w;
        this.app_uuid = c0292jh.x;
        this.event_access = c0292jh.y;
        this.user_id = c0292jh.z;
        this.custom_client_id = c0292jh.A;
        this.region = c0292jh.B;
        this.feedback_region = c0292jh.C;
        this.user_token = c0292jh.D;
    }
}
