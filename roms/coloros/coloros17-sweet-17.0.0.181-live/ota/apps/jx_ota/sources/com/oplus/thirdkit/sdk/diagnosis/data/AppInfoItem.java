package com.oplus.thirdkit.sdk.diagnosis.data;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public class AppInfoItem {
    private Drawable mAppIcon;
    private String mAppName;
    private Boolean mIsEnabled;
    private String mPkg;
    private int mUid;

    public AppInfoItem(String str, int i9, String str2, Drawable drawable, Boolean bool) {
        this.mPkg = str;
        this.mUid = i9;
        this.mAppName = str2;
        this.mAppIcon = drawable;
        this.mIsEnabled = bool;
    }

    public Drawable getAppIcon() {
        return this.mAppIcon;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public Boolean getEnabled() {
        return this.mIsEnabled;
    }

    public String getPkg() {
        return this.mPkg;
    }

    public int getUid() {
        return this.mUid;
    }

    public void setAppIcon(Drawable drawable) {
        this.mAppIcon = drawable;
    }

    public void setAppName(String str) {
        this.mAppName = str;
    }

    public void setEnabled(Boolean bool) {
        this.mIsEnabled = bool;
    }

    public void setPkg(String str) {
        this.mPkg = str;
    }

    public void setUid(int i9) {
        this.mUid = i9;
    }
}
