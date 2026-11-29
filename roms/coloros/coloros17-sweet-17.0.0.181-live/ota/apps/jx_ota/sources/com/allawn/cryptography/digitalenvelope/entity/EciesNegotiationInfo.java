package com.allawn.cryptography.digitalenvelope.entity;

import com.allawn.cryptography.util.Base64Utils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class EciesNegotiationInfo {
    private static final String INFO = "info";
    private static final String SALT = "salt";
    private static final String TMP_PUBLIC_KEY = "tPub";
    private byte[] info;
    private byte[] salt;
    private byte[] tmpPublicKey;

    public JSONObject backup() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        byte[] bArr = this.tmpPublicKey;
        if (bArr != null) {
            jSONObject.put(TMP_PUBLIC_KEY, Base64Utils.encodeToString(bArr));
        }
        byte[] bArr2 = this.salt;
        if (bArr2 != null) {
            jSONObject.put("salt", Base64Utils.encodeToString(bArr2));
        }
        byte[] bArr3 = this.info;
        if (bArr3 != null) {
            jSONObject.put("info", Base64Utils.encodeToString(bArr3));
        }
        return jSONObject;
    }

    public byte[] getInfo() {
        return this.info;
    }

    public byte[] getSalt() {
        return this.salt;
    }

    public byte[] getTmpPublicKey() {
        return this.tmpPublicKey;
    }

    public boolean restore(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(TMP_PUBLIC_KEY);
        if (strOptString.isEmpty()) {
            return false;
        }
        this.tmpPublicKey = Base64Utils.decodeFromString(strOptString);
        String strOptString2 = jSONObject.optString("salt");
        if (!strOptString2.isEmpty()) {
            this.salt = Base64Utils.decodeFromString(strOptString2);
        }
        String strOptString3 = jSONObject.optString("info");
        if (strOptString3.isEmpty()) {
            return true;
        }
        this.info = Base64Utils.decodeFromString(strOptString3);
        return true;
    }

    public void setInfo(byte[] bArr) {
        this.info = bArr;
    }

    public void setSalt(byte[] bArr) {
        this.salt = bArr;
    }

    public void setTmpPublicKey(byte[] bArr) {
        this.tmpPublicKey = bArr;
    }
}
