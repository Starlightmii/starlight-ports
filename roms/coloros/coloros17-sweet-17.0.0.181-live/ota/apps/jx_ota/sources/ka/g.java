package ka;

import com.heytap.backup.sdk.host.listener.ProgressHelper;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10770b;
    public long c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10777k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10778l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10779m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f10780n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f10781o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f10782p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f10783q;

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("attempt_no", this.f10769a);
            jSONObject.put("trigger", this.f10770b);
            jSONObject.put("timestamp", this.c);
            jSONObject.put("network_available", this.d);
            String str = this.f10771e;
            if (str == null) {
                str = "UNKNOWN";
            }
            jSONObject.put("network_type", str);
            jSONObject.put("suspended_no_network", this.f10772f);
            jSONObject.put("resumed_by_network_change", this.f10773g);
            String str2 = this.f10774h;
            if (str2 != null) {
                jSONObject.put("gate_result", str2);
            }
            jSONObject.put("response_code", this.f10775i);
            jSONObject.put("http_status", this.f10776j);
            jSONObject.put("business_response", this.f10777k);
            jSONObject.put("config_parsed", this.f10778l);
            int i9 = this.f10779m;
            if (i9 >= 0) {
                jSONObject.put("rules_count", i9);
            }
            String str3 = this.f10780n;
            if (str3 != null) {
                jSONObject.put(ProgressHelper.ERROR_TYPE, str3);
            }
            String strSubstring = this.f10781o;
            if (strSubstring != null) {
                if (strSubstring.length() > 200) {
                    strSubstring = strSubstring.substring(0, 200);
                }
                jSONObject.put("error_msg", strSubstring);
            }
            String str4 = this.f10783q;
            if (str4 != null) {
                jSONObject.put("exception_class", str4);
            }
            jSONObject.put("duration_ms", this.f10782p);
        } catch (Exception e3) {
            v8.d.d(5, "ConfigFetchTracker", "AttemptInfo.toJson error", e3);
        }
        return jSONObject;
    }
}
