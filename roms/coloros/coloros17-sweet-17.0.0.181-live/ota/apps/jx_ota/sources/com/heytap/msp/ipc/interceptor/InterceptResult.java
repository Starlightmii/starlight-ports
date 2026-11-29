package com.heytap.msp.ipc.interceptor;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public class InterceptResult {
    public static final int CODE_OK = 0;
    public static final InterceptResult SUCCESS = new InterceptResult();
    final int code;
    final String message;

    public InterceptResult() {
        this.code = 0;
        this.message = "";
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public boolean isIntercepted() {
        return this.code != 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("InterceptResult{code=");
        sb2.append(this.code);
        sb2.append(", message='");
        return e.p(sb2, this.message, "'}");
    }

    public InterceptResult(int i9, String str) {
        this.code = i9;
        this.message = str;
    }
}
