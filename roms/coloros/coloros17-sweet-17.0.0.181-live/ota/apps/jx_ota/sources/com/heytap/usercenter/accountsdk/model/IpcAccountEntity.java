package com.heytap.usercenter.accountsdk.model;

import androidx.view.e;
import com.platform.usercenter.basic.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class IpcAccountEntity {
    public String accountName;
    public String authToken;
    public String avatar;
    public String country;
    public String deviceId;
    public boolean isNameModified;
    public boolean isNeed2Bind;
    public String showUserName;
    public String ssoid;

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IpcAccountEntity{accountName='");
        sb2.append(this.accountName);
        sb2.append("', ssoid='");
        sb2.append(this.ssoid);
        sb2.append("', isNeed2Bind=");
        sb2.append(this.isNeed2Bind);
        sb2.append(", isNameModified=");
        sb2.append(this.isNameModified);
        sb2.append(", avatar='");
        sb2.append(this.avatar);
        sb2.append("', country='");
        sb2.append(this.country);
        sb2.append("', authToken='");
        sb2.append(this.authToken);
        sb2.append("', showUserName='");
        sb2.append(this.showUserName);
        sb2.append("', deviceId='");
        return e.p(sb2, this.deviceId, "'}");
    }
}
