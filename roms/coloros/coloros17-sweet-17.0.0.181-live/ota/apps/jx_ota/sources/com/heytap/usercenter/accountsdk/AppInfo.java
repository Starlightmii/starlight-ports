package com.heytap.usercenter.accountsdk;

import com.platform.usercenter.basic.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AppInfo {
    private static final String TAG = "AppInfo";
    public int appVersion;
    public String bizTraceId;
    public String packageName;

    public int getAppVersion() {
        return this.appVersion;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setAppVersion(int i9) {
        this.appVersion = i9;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }
}
