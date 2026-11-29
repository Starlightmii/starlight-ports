package com.allawn.cryptography.keymanager.entity;

/* JADX INFO: loaded from: classes.dex */
public class KeyRegisterResponse {
    private String mAccessId;
    private boolean isSuccess = false;
    private boolean isNoNeedReset = false;
    private boolean isSignWithTrustRoot = false;
    private long mExpireTime = -1;
    private Exception mException = null;
    private int mExceptionCode = -1;

    public String getAccessId() {
        return this.mAccessId;
    }

    public Exception getException() {
        return this.mException;
    }

    public int getExceptionCode() {
        return this.mExceptionCode;
    }

    public long getExpireTime() {
        return this.mExpireTime;
    }

    public boolean isNoNeedReset() {
        return this.isNoNeedReset;
    }

    public boolean isSignWithTrustRoot() {
        return this.isSignWithTrustRoot;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public void setAccessId(String str) {
        this.mAccessId = str;
    }

    public void setException(Exception exc) {
        this.mException = exc;
    }

    public void setExceptionCode(int i9) {
        this.mExceptionCode = i9;
    }

    public void setExpireTime(long j2) {
        this.mExpireTime = j2;
    }

    public void setNoNeedReset(boolean z10) {
        this.isNoNeedReset = z10;
    }

    public void setSignWithTrustRoot(boolean z10) {
        this.isSignWithTrustRoot = z10;
    }

    public void setSuccess(boolean z10) {
        this.isSuccess = z10;
    }
}
