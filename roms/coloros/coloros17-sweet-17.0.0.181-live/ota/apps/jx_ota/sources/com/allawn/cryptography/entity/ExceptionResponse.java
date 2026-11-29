package com.allawn.cryptography.entity;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionResponse {
    private Exception mException = null;
    private int mExceptionCode = -1;
    private int mSecondaryExceptionCode = -1;

    public void clear() {
        this.mException = null;
        this.mExceptionCode = -1;
        this.mSecondaryExceptionCode = -1;
    }

    public Exception getException() {
        return this.mException;
    }

    public int getExceptionCode() {
        return this.mExceptionCode;
    }

    public int getSecondaryExceptionCode() {
        return this.mSecondaryExceptionCode;
    }

    public void setException(Exception exc) {
        this.mException = exc;
    }

    public void setExceptionCode(int i9) {
        this.mExceptionCode = i9;
    }

    public void setSecondaryExceptionCode(int i9) {
        this.mSecondaryExceptionCode = i9;
    }
}
