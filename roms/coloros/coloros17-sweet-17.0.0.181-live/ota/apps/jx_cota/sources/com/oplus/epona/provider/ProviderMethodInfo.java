package com.oplus.epona.provider;

/* JADX INFO: loaded from: classes.dex */
public class ProviderMethodInfo {
    private String mMethodName;
    private String[] mMethodParams;

    public ProviderMethodInfo(String str, String[] strArr) {
        this.mMethodName = str;
        this.mMethodParams = strArr;
    }

    public String getMethodName() {
        return this.mMethodName;
    }

    public String[] getMethodParams() {
        return this.mMethodParams;
    }
}
