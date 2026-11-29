package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes.dex */
public class ApiException extends Exception {

    @Deprecated
    protected final Status mStatus;

    public ApiException(Status status) {
        int i9 = status.f5033a;
        String str = status.f5034b;
        str = str == null ? "" : str;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i9).length() + 2 + String.valueOf(str).length());
        sb2.append(i9);
        sb2.append(": ");
        sb2.append(str);
        super(sb2.toString());
        this.mStatus = status;
    }

    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.f5033a;
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.f5034b;
    }
}
