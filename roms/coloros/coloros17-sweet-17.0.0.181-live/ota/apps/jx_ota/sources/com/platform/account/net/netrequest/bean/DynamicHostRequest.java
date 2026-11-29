package com.platform.account.net.netrequest.bean;

import androidx.annotation.Keep;
import qe.a;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class DynamicHostRequest extends a {
    public DynamicHostRequest() {
        super.sign(this);
    }

    public String toString() {
        return "DynamicHostRequest{bizk='" + getBizk() + "', timestamp=" + getTimestamp() + ", sign='" + getSign() + "'}";
    }
}
