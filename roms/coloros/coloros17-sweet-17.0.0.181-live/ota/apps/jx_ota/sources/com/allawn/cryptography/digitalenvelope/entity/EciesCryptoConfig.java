package com.allawn.cryptography.digitalenvelope.entity;

import com.allawn.cryptography.entity.CryptoConfig;
import com.allawn.cryptography.util.Base64Utils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class EciesCryptoConfig implements CryptoConfig {
    private static final String INFO = "info";
    private static final String NEGOTIATION_VERSION = "certVersion";
    private static final String SALT = "salt";
    private static final String SIGN = "sign";
    private static final String TMP_PUBLIC_KEY = "tmpPublicKey";
    private static final String VERSION = "version";
    private byte[] mInfo;
    private final long mNegotiationVersion;
    private byte[] mSalt;
    private byte[] mSign;
    private final String mTmpPublicKey;
    private final long mVersion;

    public EciesCryptoConfig(String str, long j2, long j3) {
        this.mTmpPublicKey = str;
        this.mVersion = j2;
        this.mNegotiationVersion = j3;
    }

    public void setInfo(byte[] bArr) {
        this.mInfo = bArr;
    }

    public void setSalt(byte[] bArr) {
        this.mSalt = bArr;
    }

    public void setSign(byte[] bArr) {
        this.mSign = bArr;
    }

    @Override // com.allawn.cryptography.entity.CryptoConfig
    public JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tmpPublicKey", this.mTmpPublicKey);
        jSONObject.put("version", this.mVersion);
        jSONObject.put(NEGOTIATION_VERSION, this.mNegotiationVersion);
        byte[] bArr = this.mSalt;
        if (bArr != null) {
            jSONObject.put("salt", Base64Utils.encodeToString(bArr));
        }
        byte[] bArr2 = this.mInfo;
        if (bArr2 != null) {
            jSONObject.put("info", Base64Utils.encodeToString(bArr2));
        }
        byte[] bArr3 = this.mSign;
        if (bArr3 != null) {
            jSONObject.put(SIGN, Base64Utils.encodeToString(bArr3));
        }
        return jSONObject;
    }
}
