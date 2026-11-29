package com.platform.usercenter.common.net.newnet.data;

import androidx.annotation.Keep;
import com.accountservice.g;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcIdSdkBizInfo {
    private String appVersion;
    private String bizAppId;
    private String bizAppKey;
    private String packageName;

    public AcIdSdkBizInfo() {
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getBizAppId() {
        return this.bizAppId;
    }

    public String getBizAppKey() {
        return this.bizAppKey;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String toString() {
        StringBuilder sbA = g.a("AcIdSdkBizInfo{packageName='");
        sbA.append(this.packageName);
        sbA.append('\'');
        sbA.append(", appVersion='");
        sbA.append(this.appVersion);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }

    public AcIdSdkBizInfo(String str, String str2, String str3, String str4) {
        this.packageName = str;
        this.appVersion = str2;
        this.bizAppId = str3;
        this.bizAppKey = str4;
    }
}
