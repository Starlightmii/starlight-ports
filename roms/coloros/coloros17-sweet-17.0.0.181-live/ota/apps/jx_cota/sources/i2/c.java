package i2;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c implements j2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6359c;

    public c(String str, long j, long j3) {
        this.f6357a = str;
        this.f6358b = j;
        this.f6359c = j3;
    }

    @Override // j2.a
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protectedKey", this.f6357a);
        jSONObject.put("version", this.f6358b);
        jSONObject.put("certVersion", this.f6359c);
        return jSONObject;
    }
}
