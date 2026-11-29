package com.oplus.drs.core.model;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.view.e;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import hg.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t9.b;

/* JADX INFO: loaded from: classes.dex */
@Keep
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

    public /* synthetic */ OTrackEvent(b bVar, int i9) {
        this(bVar);
    }

    public static OTrackEvent fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            b bVar = new b(jSONObject.optString("event_group", ""), jSONObject.optString("event_id", ""), parseEventInfo(jSONObject), jSONObject.optString(ClientDataEntity.COL_APP_ID, ""), TrackType.valueOf(jSONObject.optString("source_sdk", "UNIFIED")), jSONObject.optInt("sdk_version", 0));
            bVar.f13159g = jSONObject.optLong(ClientDataEntity.COL_EVENT_TIME, System.currentTimeMillis());
            bVar.f13160h = jSONObject.optInt("event_time_type", 2);
            bVar.f13161i = jSONObject.optString("session_id", "");
            bVar.f13162j = jSONObject.optString("sequence_id", "");
            bVar.f13163k = new HashMap(k.B(jSONObject.optJSONObject("extra_data")));
            bVar.f13164l = jSONObject.optString("app_key", null);
            bVar.f13165m = jSONObject.optString("app_secret", null);
            bVar.f13166n = jSONObject.optJSONObject("custom_header");
            bVar.f13167o = jSONObject.optString("channel", null);
            bVar.f13168p = jSONObject.optString("pkg_name", null);
            bVar.f13169q = jSONObject.optString("pkg_version_name", null);
            bVar.f13170r = jSONObject.optInt("pkg_version_code", 0);
            bVar.f13171s = jSONObject.optString("duid", null);
            bVar.f13172t = jSONObject.optString(Fields.OUID_FIELD, null);
            bVar.f13174v = jSONObject.optString("client_id", null);
            bVar.f13175w = jSONObject.optInt("client_type", 0);
            bVar.x = jSONObject.optString("app_uuid", null);
            bVar.f13176y = jSONObject.optString("event_access", null);
            bVar.f13177z = jSONObject.optString("user_id", null);
            bVar.A = jSONObject.optString("custom_client_id", null);
            bVar.B = jSONObject.optString("region", null);
            bVar.C = jSONObject.optString("feedback_region", null);
            String strOptString = jSONObject.optString("uuid", null);
            if (strOptString != null && !strOptString.isEmpty()) {
                bVar.f13173u = strOptString;
            }
            return bVar.a();
        } catch (Exception unused) {
            return null;
        }
    }

    public static List<OTrackEvent> fromJsonArray(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                OTrackEvent oTrackEventFromJson = fromJson(jSONArray.getJSONObject(i9).toString());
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
            b bVar = new b(strOptString, strOptString2, k.B(new JSONObject(strOptString3)), "", TrackType.OBUS, 0);
            bVar.f13159g = jOptLong;
            bVar.f13160h = iOptInt;
            bVar.f13161i = strOptString4;
            bVar.f13162j = strOptString5;
            return bVar.a();
        } catch (Exception unused) {
            return null;
        }
    }

    private static Map<String, Object> parseEventInfo(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_info");
        if (jSONObjectOptJSONObject != null) {
            return k.B(jSONObjectOptJSONObject);
        }
        String strOptString = jSONObject.optString("event_info", "");
        if (!strOptString.isEmpty()) {
            try {
                return k.B(new JSONObject(strOptString));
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
        return k.E(this.event_info).toString();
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
            jSONObject.put("event_info", k.E(this.event_info));
            jSONObject.put(ClientDataEntity.COL_APP_ID, this.app_id);
            jSONObject.put(ClientDataEntity.COL_EVENT_TIME, this.event_time);
            jSONObject.put("event_time_type", this.event_time_type);
            jSONObject.put("session_id", this.session_id);
            jSONObject.put("sequence_id", this.sequence_id);
            jSONObject.put("source_sdk", this.source_sdk.name());
            jSONObject.put("sdk_version", this.sdk_version);
            jSONObject.put("extra_data", k.E(this.extra_data));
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
            int i9 = this.pkgVersionCode;
            if (i9 != 0) {
                jSONObject.put("pkg_version_code", i9);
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
                jSONObject.put(Fields.OUID_FIELD, str8);
            }
            String str9 = this.client_id;
            if (str9 != null) {
                jSONObject.put("client_id", str9);
            }
            int i10 = this.client_type;
            if (i10 != 0) {
                jSONObject.put("client_type", i10);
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
        StringBuilder sb2 = new StringBuilder("OTrackEvent{appId=");
        sb2.append(this.app_id);
        sb2.append(", eventGroup='");
        sb2.append(this.event_group);
        sb2.append("', eventId='");
        sb2.append(this.event_id);
        sb2.append("', callinPkg='");
        sb2.append(this.pkgName);
        sb2.append("', eventTime=");
        sb2.append(this.event_time);
        sb2.append(", timeType=");
        sb2.append(this.event_time_type);
        sb2.append(", tackInfoId=");
        sb2.append(this.uuid);
        sb2.append(", sequence_id=");
        sb2.append(this.sequence_id);
        sb2.append(", session_id=");
        return e.o(sb2, this.session_id, '}');
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OTrackEvent{event_group='");
        sb2.append(this.event_group);
        sb2.append("', event_id='");
        sb2.append(this.event_id);
        sb2.append("', app_id='");
        sb2.append(this.app_id);
        sb2.append("', event_time=");
        sb2.append(this.event_time);
        sb2.append(", event_time_type=");
        sb2.append(this.event_time_type);
        sb2.append(", session_id='");
        sb2.append(this.session_id);
        sb2.append("', sequence_id='");
        sb2.append(this.sequence_id);
        sb2.append("', source_sdk=");
        sb2.append(this.source_sdk);
        sb2.append(", sdk_version=");
        sb2.append(this.sdk_version);
        sb2.append(", event_info_size=");
        Map<String, Object> map = this.event_info;
        boolean z10 = false;
        sb2.append(map != null ? map.size() : 0);
        sb2.append(", extra_data_size=");
        Map<String, Object> map2 = this.extra_data;
        sb2.append(map2 != null ? map2.size() : 0);
        if (this.pkgName != null) {
            sb2.append(", pkgName='");
            sb2.append(this.pkgName);
            sb2.append('\'');
        }
        if (this.channel != null) {
            sb2.append(", channel='");
            sb2.append(this.channel);
            sb2.append('\'');
        }
        if (this.app_key != null) {
            sb2.append(", app_key='");
            sb2.append(this.app_key);
            sb2.append('\'');
        }
        if (this.duid != null) {
            sb2.append(", duidValid=");
            String str = this.duid;
            sb2.append((str == null || str.isEmpty() || str.length() < 10 || "0000".equals(str)) ? false : true);
        }
        if (this.ouid != null) {
            sb2.append(", ouidValid=");
            String str2 = this.ouid;
            if (str2 != null && !str2.isEmpty() && str2.length() >= 10 && !"0000".equals(str2)) {
                z10 = true;
            }
            sb2.append(z10);
        }
        if (this.uuid != null) {
            sb2.append(", uuid='");
            sb2.append(this.uuid);
            sb2.append('\'');
        }
        sb2.append('}');
        return sb2.toString();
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

    private OTrackEvent(b bVar) {
        this.event_group = bVar.f13155a;
        this.event_id = bVar.f13156b;
        this.event_info = bVar.c;
        this.app_id = bVar.d;
        this.event_time = bVar.f13159g;
        this.event_time_type = bVar.f13160h;
        this.session_id = bVar.f13161i;
        this.sequence_id = bVar.f13162j;
        this.source_sdk = bVar.f13157e;
        this.sdk_version = bVar.f13158f;
        this.extra_data = bVar.f13163k;
        this.app_key = bVar.f13164l;
        this.app_secret = bVar.f13165m;
        this.custom_header = bVar.f13166n;
        this.channel = bVar.f13167o;
        this.pkgName = bVar.f13168p;
        this.pkgVersionName = bVar.f13169q;
        this.pkgVersionCode = bVar.f13170r;
        this.duid = bVar.f13171s;
        this.ouid = bVar.f13172t;
        this.uuid = bVar.f13173u;
        this.client_id = bVar.f13174v;
        this.client_type = bVar.f13175w;
        this.app_uuid = bVar.x;
        this.event_access = bVar.f13176y;
        this.user_id = bVar.f13177z;
        this.custom_client_id = bVar.A;
        this.region = bVar.B;
        this.feedback_region = bVar.C;
        this.user_token = bVar.D;
    }
}
