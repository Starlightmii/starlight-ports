package t9;

import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13153b;
    public String c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13154e;

    public a(String str, String str2, String str3, long j2, String str4) {
        this.f13152a = str;
        this.f13153b = str2;
        this.c = str3;
        this.d = j2;
        this.f13154e = str4;
    }

    public static a a(String str) {
        if (str.isEmpty()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            a aVar = new a();
            aVar.f13152a = jSONObject.optString(ClientDataEntity.COL_APP_ID, "");
            aVar.f13153b = jSONObject.optString("event_group", "");
            aVar.c = jSONObject.optString("event_id", "");
            aVar.d = jSONObject.optLong(ClientDataEntity.COL_EVENT_TIME, 0L);
            aVar.f13154e = jSONObject.optString("reason", "");
            return aVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final String b() {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.f13152a;
            if (str == null) {
                str = "";
            }
            jSONObject.put(ClientDataEntity.COL_APP_ID, str);
            String str2 = this.f13153b;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("event_group", str2);
            String str3 = this.c;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("event_id", str3);
            jSONObject.put(ClientDataEntity.COL_EVENT_TIME, this.d);
            String str4 = this.f13154e;
            jSONObject.put("reason", str4 != null ? str4 : "");
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{}";
        }
    }
}
