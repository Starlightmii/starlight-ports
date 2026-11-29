package com.allawn.cryptography.noiseprotocol.entity;

import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.noiseprotocol.CipherState;
import com.allawn.cryptography.util.Base64Utils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NoiseSceneData extends SceneData {
    private static final String RECEIVE_KEY = "recvKey";
    private static final String SEND_KEY = "sendKey";
    private CipherStatePair cipherStatePair;

    public NoiseSceneData(NegotiationAlgorithmEnum negotiationAlgorithmEnum) {
        super(negotiationAlgorithmEnum);
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public JSONObject backup() throws JSONException {
        JSONObject jSONObjectBackup = super.backup();
        CipherStatePair cipherStatePair = this.cipherStatePair;
        if (cipherStatePair != null) {
            byte[] key = cipherStatePair.getSender().getKey();
            byte[] key2 = this.cipherStatePair.getReceiver().getKey();
            if (key != null) {
                jSONObjectBackup.put(SEND_KEY, Base64Utils.encodeToString(key));
            }
            if (key2 != null) {
                jSONObjectBackup.put(RECEIVE_KEY, Base64Utils.encodeToString(key2));
            }
        }
        return jSONObjectBackup;
    }

    public CipherStatePair getCipherStatePair() {
        return this.cipherStatePair;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public int getKeyLength() {
        CipherStatePair cipherStatePair = this.cipherStatePair;
        if (cipherStatePair == null || cipherStatePair.getSender() == null) {
            return 0;
        }
        return this.cipherStatePair.getSender().getKeyLength();
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean isRelatedCertificate() {
        NegotiationAlgorithmEnum negotiationAlgorithmEnum = this.mNegotiationAlgorithm;
        return negotiationAlgorithmEnum == NegotiationAlgorithmEnum.NOISE_NK || negotiationAlgorithmEnum == NegotiationAlgorithmEnum.NOISE_KK || negotiationAlgorithmEnum == NegotiationAlgorithmEnum.NOISE_IK;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean isRelatedDevice() {
        return true;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean isRelatedPublicKey() {
        return this.mNegotiationAlgorithm == NegotiationAlgorithmEnum.NOISE_KK;
    }

    @Override // com.allawn.cryptography.entity.SceneData
    public boolean restore(JSONObject jSONObject) {
        super.restore(jSONObject);
        NoiseCipherEnum noiseCipherEnum = NoiseCipherEnum.AESGCM;
        NonceModeEnum nonceModeEnum = NonceModeEnum.RANDOM_IV;
        CipherState cipherState = new CipherState(noiseCipherEnum, nonceModeEnum);
        CipherState cipherState2 = new CipherState(noiseCipherEnum, nonceModeEnum);
        String strOptString = jSONObject.optString(SEND_KEY);
        String strOptString2 = jSONObject.optString(RECEIVE_KEY);
        if (strOptString.isEmpty() || strOptString2.isEmpty()) {
            return false;
        }
        cipherState.initializeKey(Base64Utils.decodeFromString(strOptString));
        cipherState2.initializeKey(Base64Utils.decodeFromString(strOptString2));
        this.cipherStatePair = new CipherStatePair(cipherState, cipherState2);
        return true;
    }

    public void setCipherStatePair(CipherStatePair cipherStatePair) {
        this.cipherStatePair = cipherStatePair;
    }
}
