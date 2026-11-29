package com.allawn.cryptography.cpace;

import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.KeyUtil;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CPaceSceneData extends SceneData {
    private static final String ENCRYPT_KEY = "encKey";
    private static final String MAC_KEY = "macKey";
    private SecretKey mEncryptKey;
    private SecretKey mMacKey;

    public CPaceSceneData(NegotiationAlgorithmEnum negotiationAlgorithmEnum) {
        super(negotiationAlgorithmEnum);
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public JSONObject backup() throws JSONException {
        JSONObject jSONObjectBackup = super.backup();
        SecretKey secretKey = this.mEncryptKey;
        if (secretKey != null) {
            jSONObjectBackup.put(ENCRYPT_KEY, Base64Utils.encodeToString(secretKey.getEncoded()));
        }
        SecretKey secretKey2 = this.mMacKey;
        if (secretKey2 != null) {
            jSONObjectBackup.put(MAC_KEY, Base64Utils.encodeToString(secretKey2.getEncoded()));
        }
        return jSONObjectBackup;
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

    public SecretKey getMacKey() {
        return this.mMacKey;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean isRelatedCertificate() {
        return false;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean isRelatedDevice() {
        return true;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean isRelatedPublicKey() {
        return false;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean restore(JSONObject jSONObject) {
        super.restore(jSONObject);
        String strOptString = jSONObject.optString(ENCRYPT_KEY);
        if (strOptString.isEmpty()) {
            return false;
        }
        this.mEncryptKey = new SecretKeySpec(Base64Utils.decodeFromString(strOptString), KeyUtil.AES);
        String strOptString2 = jSONObject.optString(MAC_KEY);
        if (strOptString2.isEmpty()) {
            return false;
        }
        this.mMacKey = new SecretKeySpec(Base64Utils.decodeFromString(strOptString2), KeyUtil.AES);
        return true;
    }

    public void setEncryptKey(SecretKey secretKey) {
        this.mEncryptKey = secretKey;
    }

    public void setMacKey(SecretKey secretKey) {
        this.mMacKey = secretKey;
    }
}
