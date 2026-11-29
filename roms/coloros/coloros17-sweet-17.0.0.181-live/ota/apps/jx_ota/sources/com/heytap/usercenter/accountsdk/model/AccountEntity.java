package com.heytap.usercenter.accountsdk.model;

import androidx.view.e;
import com.platform.usercenter.basic.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AccountEntity {
    public String accountName;
    public String authToken;
    public String avatar;
    public String deviceId;
    public String ssoid;

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AccountEntity{accountName='");
        sb2.append(this.accountName);
        sb2.append("', authToken='");
        sb2.append(this.authToken);
        sb2.append("', ssoid='");
        sb2.append(this.ssoid);
        sb2.append("', deviceId='");
        sb2.append(this.deviceId);
        sb2.append("', avatar='");
        return e.p(sb2, this.avatar, "'}");
    }
}
