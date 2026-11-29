package o2;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b implements j2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7532a;

    public b(long j) {
        this.f7532a = j;
    }

    @Override // j2.a
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", this.f7532a);
        return jSONObject;
    }
}
