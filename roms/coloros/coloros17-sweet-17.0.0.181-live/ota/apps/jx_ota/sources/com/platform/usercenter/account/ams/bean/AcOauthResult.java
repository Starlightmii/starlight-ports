package com.platform.usercenter.account.ams.bean;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcOauthResult {
    private String authCode;

    public AcOauthResult(String str) {
        this.authCode = str;
    }

    public String getAuthCode() {
        return this.authCode;
    }

    public String toString() {
        return super.toString();
    }
}
