package com.platform.usercenter.account.ams.apis.beans;

import androidx.annotation.Keep;
import com.heytap.msp.okipc.Constants;
import o7.b;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class IdTokenPayload {
    public String brand;
    public String country;
    public String idc;

    @b(Constants.ID)
    public String ssoid;

    public IdTokenPayload(String str, String str2, String str3, String str4) {
        this.ssoid = str;
        this.brand = str2;
        this.country = str3;
        this.idc = str4;
    }
}
