package com.oplus.systemui.plugins.r8;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0230ha {
    public String a;
    public String b;
    public String c;
    public long d;
    public String e;

    public final String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.a;
            if (str == null) {
                str = "";
            }
            jSONObject.put("app_id", str);
            String str2 = this.b;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("event_group", str2);
            String str3 = this.c;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("event_id", str3);
            jSONObject.put("event_time", this.d);
            String str4 = this.e;
            jSONObject.put("reason", str4 != null ? str4 : "");
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{}";
        }
    }
}
