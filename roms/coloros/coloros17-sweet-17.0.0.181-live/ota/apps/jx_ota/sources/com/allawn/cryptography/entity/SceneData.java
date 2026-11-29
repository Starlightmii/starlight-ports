package com.allawn.cryptography.entity;

import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.LogUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class SceneData {
    private static final String SCENE = "scene";
    private static final String TAG = "SceneData";
    private static final String VERSION = "version";
    private EncryptAlgorithmEnum mEncryptAlgorithm;
    private long mExpireTime;
    private long mExpiredTime;
    protected final NegotiationAlgorithmEnum mNegotiationAlgorithm;
    private String mScene;
    private long mVersion;

    public SceneData(NegotiationAlgorithmEnum negotiationAlgorithmEnum) {
        this.mNegotiationAlgorithm = negotiationAlgorithmEnum;
    }

    public JSONObject backup() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(SCENE, this.mScene);
        jSONObject.put("version", this.mVersion);
        return jSONObject;
    }

    public EncryptAlgorithmEnum getEncryptAlgorithm() {
        return this.mEncryptAlgorithm;
    }

    public long getExpireTime() {
        return this.mExpireTime;
    }

    public long getExpiredTime() {
        return this.mExpiredTime;
    }

    public abstract int getKeyLength();

    public NegotiationAlgorithmEnum getNegotiationAlgorithm() {
        return this.mNegotiationAlgorithm;
    }

    public String getScene() {
        return this.mScene;
    }

    public long getVersion() {
        return this.mVersion;
    }

    public boolean isExpired() {
        return DateUtil.now() > this.mExpiredTime;
    }

    public abstract boolean isRelatedCertificate();

    public abstract boolean isRelatedDevice();

    public abstract boolean isRelatedPublicKey();

    public boolean restore(JSONObject jSONObject) {
        try {
            this.mScene = jSONObject.getString(SCENE);
            this.mVersion = jSONObject.getLong("version");
            return true;
        } catch (JSONException e3) {
            LogUtil.e(TAG, "restore error. " + e3);
            return false;
        }
    }

    public void setEncryptAlgorithm(EncryptAlgorithmEnum encryptAlgorithmEnum) {
        this.mEncryptAlgorithm = encryptAlgorithmEnum;
    }

    public void setExpireTime(long j2) {
        this.mExpireTime = j2;
    }

    public void setExpiredTime(long j2) {
        this.mExpiredTime = j2;
    }

    public void setScene(String str) {
        this.mScene = str;
    }

    public void setVersion(long j2) {
        this.mVersion = j2;
    }
}
