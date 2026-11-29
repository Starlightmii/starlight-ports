package f7;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5708c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5713i;

    public c(int i7, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f5706a = 4096;
        this.f5711g = System.currentTimeMillis();
        this.f5706a = i7;
        this.f5707b = str;
        this.d = str2;
        this.f5709e = str3;
        this.f5708c = str4;
        this.f5710f = str5;
        this.f5712h = str6;
        this.f5713i = str7;
    }

    public final String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("messageType", Integer.valueOf(this.f5706a));
            jSONObject.putOpt("eventID", this.f5708c);
            jSONObject.putOpt(com.heytap.mcssdk.constant.b.f5036e, this.f5707b);
            jSONObject.putOpt("eventTime", Long.valueOf(this.f5711g));
            if (!TextUtils.isEmpty(this.d)) {
                jSONObject.putOpt(com.heytap.mcssdk.constant.b.f5039h, this.d);
            }
            if (!TextUtils.isEmpty(this.f5709e)) {
                jSONObject.putOpt(com.heytap.mcssdk.constant.b.d, this.f5709e);
            }
            if (!TextUtils.isEmpty(this.f5710f)) {
                jSONObject.putOpt("property", this.f5710f);
            }
            if (!TextUtils.isEmpty(this.f5712h)) {
                jSONObject.putOpt(com.heytap.mcssdk.constant.b.f5042l, this.f5712h);
            }
            if (!TextUtils.isEmpty(this.f5713i)) {
                jSONObject.putOpt(com.heytap.mcssdk.constant.b.f5043m, this.f5713i);
            }
        } catch (Exception e10) {
            com.heytap.mcssdk.utils.d.e(e10.getLocalizedMessage());
        }
        return jSONObject.toString();
    }

    public c(String str, String str2) {
        this(str, str2, "");
    }

    public c(String str, String str2, String str3) {
        this(4096, str, null, null, str2, str3, "", "");
    }
}
