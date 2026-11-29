package o2;

import android.util.Base64;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f7530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7531c;
    public byte[] d;

    public static a a(String str) {
        a aVar = new a();
        aVar.f7529a = -1;
        aVar.f7530b = null;
        aVar.f7531c = -1L;
        aVar.d = null;
        JSONObject jSONObject = new JSONObject(str);
        int iOptInt = jSONObject.optInt("nonce", -1);
        String strOptString = jSONObject.optString("iv");
        long jOptLong = jSONObject.optLong("time", -1L);
        String strOptString2 = jSONObject.optString("cipher");
        if (iOptInt != -1) {
            aVar.f7529a = iOptInt;
        }
        if (!strOptString.isEmpty()) {
            aVar.f7530b = Base64.decode(strOptString, 2);
        }
        if (jOptLong != -1) {
            aVar.f7531c = jOptLong;
        }
        if (!strOptString2.isEmpty()) {
            aVar.d = Base64.decode(strOptString2, 2);
        }
        return aVar;
    }

    public final String b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i7 = this.f7529a;
        if (i7 != -1) {
            jSONObject.put("nonce", i7);
        }
        byte[] bArr = this.f7530b;
        if (bArr != null) {
            jSONObject.put("iv", Base64.encodeToString(bArr, 2));
        }
        long j = this.f7531c;
        if (j != -1) {
            jSONObject.put("time", j);
        }
        byte[] bArr2 = this.d;
        if (bArr2 != null) {
            jSONObject.put("cipher", Base64.encodeToString(bArr2, 2));
        }
        return jSONObject.toString();
    }
}
