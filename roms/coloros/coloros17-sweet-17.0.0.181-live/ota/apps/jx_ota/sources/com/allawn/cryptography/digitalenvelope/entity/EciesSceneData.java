package com.allawn.cryptography.digitalenvelope.entity;

import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.KeyUtil;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class EciesSceneData extends SceneData {
    private static final String CERT_VERSION = "certVersion";
    private static final String ENCRYPT_KEY = "encKey";
    private static final String NEGOTIATION_INFO = "ecInfo";
    private long mCertVersion;
    private SecretKey mEncryptKey;
    private EciesNegotiationInfo mNegotiationInfo;
    private String mSignKeyAccessId;
    private byte[] mSignature;

    public EciesSceneData(NegotiationAlgorithmEnum negotiationAlgorithmEnum) {
        super(negotiationAlgorithmEnum);
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public JSONObject backup() throws JSONException {
        JSONObject jSONObjectBackup = super.backup();
        SecretKey secretKey = this.mEncryptKey;
        if (secretKey != null) {
            jSONObjectBackup.put(ENCRYPT_KEY, Base64Utils.encodeToString(secretKey.getEncoded()));
        }
        EciesNegotiationInfo eciesNegotiationInfo = this.mNegotiationInfo;
        if (eciesNegotiationInfo != null) {
            jSONObjectBackup.put(NEGOTIATION_INFO, eciesNegotiationInfo.backup());
        }
        jSONObjectBackup.put(CERT_VERSION, this.mCertVersion);
        return jSONObjectBackup;
    }

    public void clearSignatureInfo() {
        this.mSignature = null;
        this.mSignKeyAccessId = null;
    }

    public long getCertVersion() {
        return this.mCertVersion;
    }

    public SecretKey getEncryptKey() {
        return this.mEncryptKey;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public int getKeyLength() {
        SecretKey secretKey = this.mEncryptKey;
        if (secretKey != null) {
            return secretKey.getEncoded().length;
        }
        return 0;
    }

    public EciesNegotiationInfo getNegotiationInfo() {
        return this.mNegotiationInfo;
    }

    public String getSignKeyAccessId() {
        return this.mSignKeyAccessId;
    }

    public byte[] getSignature() {
        return this.mSignature;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean isRelatedCertificate() {
        return true;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean isRelatedDevice() {
        return false;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean isRelatedPublicKey() {
        return (this.mSignature == null && this.mSignKeyAccessId == null) ? false : true;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean restore(JSONObject jSONObject) {
        super.restore(jSONObject);
        String strOptString = jSONObject.optString(ENCRYPT_KEY);
        if (strOptString.isEmpty()) {
            return false;
        }
        this.mEncryptKey = new SecretKeySpec(Base64Utils.decodeFromString(strOptString), KeyUtil.AES);
        long jOptLong = jSONObject.optLong(CERT_VERSION, 0L);
        if (jOptLong == 0) {
            return false;
        }
        this.mCertVersion = jOptLong;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(NEGOTIATION_INFO);
        if (jSONObjectOptJSONObject == null) {
            return false;
        }
        EciesNegotiationInfo eciesNegotiationInfo = new EciesNegotiationInfo();
        this.mNegotiationInfo = eciesNegotiationInfo;
        return eciesNegotiationInfo.restore(jSONObjectOptJSONObject);
    }

    public void setCertVersion(long j2) {
        this.mCertVersion = j2;
    }

    public void setEncryptKey(SecretKey secretKey) {
        this.mEncryptKey = secretKey;
    }

    public void setNegotiationInfo(EciesNegotiationInfo eciesNegotiationInfo) {
        this.mNegotiationInfo = eciesNegotiationInfo;
    }

    public void setSignatureInfo(byte[] bArr, String str) {
        if (bArr == null || str == null) {
            return;
        }
        this.mSignature = bArr;
        this.mSignKeyAccessId = str;
    }
}
