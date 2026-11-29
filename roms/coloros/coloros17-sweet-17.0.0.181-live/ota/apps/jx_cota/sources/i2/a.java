package i2;

import android.util.Base64;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a implements j2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6352c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f6353e;

    public a(String str, long j, long j3, byte[] bArr, byte[] bArr2) {
        this.f6350a = str;
        this.f6351b = j;
        this.f6352c = j3;
        this.d = bArr;
        this.f6353e = bArr2;
    }

    @Override // j2.a
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tmpPublicKey", this.f6350a);
        jSONObject.put("version", this.f6351b);
        jSONObject.put("certVersion", this.f6352c);
        byte[] bArr = this.d;
        if (bArr != null) {
            jSONObject.put("salt", Base64.encodeToString(bArr, 2));
        }
        byte[] bArr2 = this.f6353e;
        if (bArr2 != null) {
            jSONObject.put("info", Base64.encodeToString(bArr2, 2));
        }
        return jSONObject;
    }
}
