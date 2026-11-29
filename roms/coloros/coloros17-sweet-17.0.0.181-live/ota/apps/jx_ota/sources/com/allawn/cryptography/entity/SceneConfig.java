package com.allawn.cryptography.entity;

/* JADX INFO: loaded from: classes.dex */
public class SceneConfig {
    private String scene = null;
    private EncryptAlgorithmEnum encryptAlgorithm = null;
    private MACAlgorithmEnum macAlgorithm = null;
    private NegotiationAlgorithmEnum negotiationAlgorithm = null;
    private String serverPublicKey = null;
    private long negotiationVersion = 0;
    private int expireTime = 60;
    private boolean needReuse = false;
    private boolean needLongTermReuse = false;
    private boolean needSignNegotiationInfo = true;

    public EncryptAlgorithmEnum getEncryptAlgorithm() {
        return this.encryptAlgorithm;
    }

    public int getExpireTime() {
        return this.expireTime;
    }

    public MACAlgorithmEnum getMacAlgorithm() {
        return this.macAlgorithm;
    }

    public NegotiationAlgorithmEnum getNegotiationAlgorithm() {
        return this.negotiationAlgorithm;
    }

    @Deprecated
    public long getNegotiationVersion() {
        return this.negotiationVersion;
    }

    @Deprecated
    public String getPublicKey() {
        return this.serverPublicKey;
    }

    public String getScene() {
        return this.scene;
    }

    public boolean isNeedLongTermReuse() {
        return this.needLongTermReuse;
    }

    public boolean isNeedReuse() {
        return this.needReuse;
    }

    public boolean isNeedSignNegotiationInfo() {
        return this.needSignNegotiationInfo;
    }

    public void setEncryptAlgorithm(EncryptAlgorithmEnum encryptAlgorithmEnum) {
        this.encryptAlgorithm = encryptAlgorithmEnum;
    }

    public void setExpireTime(int i9) {
        this.expireTime = i9;
    }

    public void setMacAlgorithm(MACAlgorithmEnum mACAlgorithmEnum) {
        this.macAlgorithm = mACAlgorithmEnum;
    }

    public void setNeedLongTermReuse(boolean z10) {
        this.needLongTermReuse = z10;
        if (z10) {
            this.needReuse = true;
        }
    }

    public void setNeedReuse(boolean z10) {
        this.needReuse = z10;
    }

    public void setNeedSignNegotiationInfo(boolean z10) {
        this.needSignNegotiationInfo = z10;
    }

    public void setNegotiationAlgorithm(NegotiationAlgorithmEnum negotiationAlgorithmEnum) {
        this.negotiationAlgorithm = negotiationAlgorithmEnum;
    }

    @Deprecated
    public void setNegotiationVersion(long j2) {
        this.negotiationVersion = j2;
    }

    @Deprecated
    public void setPublicKey(String str) {
        this.serverPublicKey = str;
    }

    public void setScene(String str) {
        this.scene = str;
    }
}
