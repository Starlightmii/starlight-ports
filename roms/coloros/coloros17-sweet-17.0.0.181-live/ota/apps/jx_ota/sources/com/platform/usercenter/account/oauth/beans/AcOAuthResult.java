package com.platform.usercenter.account.oauth.beans;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcOAuthResult {
    private String authCode;

    public AcOAuthResult(String str) {
        this.authCode = str;
    }

    public String getAuthCode() {
        return this.authCode;
    }
}
