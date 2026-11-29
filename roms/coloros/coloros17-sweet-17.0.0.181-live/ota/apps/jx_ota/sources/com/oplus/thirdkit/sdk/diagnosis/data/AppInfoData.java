package com.oplus.thirdkit.sdk.diagnosis.data;

import com.oplus.drs.core.provider.DcsCompatEventConverter;
import java.io.Serializable;
import o7.b;

/* JADX INFO: loaded from: classes2.dex */
public class AppInfoData implements Serializable {
    private static final long serialVersionUID = -5054646318770746982L;

    @b(DcsCompatEventConverter.KEY_APP_NAME)
    private String mAppName;

    @b("pkg")
    private String mPkg;

    @b("uid")
    private int mUid;

    public AppInfoData(String str, int i9, String str2) {
        this.mPkg = str;
        this.mUid = i9;
        this.mAppName = str2;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public String getPkg() {
        return this.mPkg;
    }

    public int getUid() {
        return this.mUid;
    }

    public void setAppName(String str) {
        this.mAppName = str;
    }

    public void setPkg(String str) {
        this.mPkg = str;
    }

    public void setUid(int i9) {
        this.mUid = i9;
    }
}
