package com.heytap.mspsdk.exception;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public class MspSdkException extends RuntimeException {
    private int code;

    public MspSdkException(int i9, String str) {
        super(str);
        this.code = i9;
    }

    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb2 = new StringBuilder("MspSdkException{code=");
        sb2.append(this.code);
        sb2.append(",message=");
        return e.o(sb2, super.toString(), '}');
    }

    public MspSdkException(String str, Throwable th, int i9) {
        super(str, th);
        this.code = i9;
    }
}
