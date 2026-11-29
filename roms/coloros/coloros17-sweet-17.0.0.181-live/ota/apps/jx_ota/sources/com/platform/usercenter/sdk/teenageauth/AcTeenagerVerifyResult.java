package com.platform.usercenter.sdk.teenageauth;

import androidx.annotation.Keep;
import androidx.view.e;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcTeenagerVerifyResult {
    private String ticket;

    public AcTeenagerVerifyResult() {
    }

    public String getTicket() {
        return this.ticket;
    }

    public void setTicket(String str) {
        this.ticket = str;
    }

    public String toString() {
        return e.p(new StringBuilder("AcVerifyResultData{ticket='"), this.ticket, "'}");
    }

    public AcTeenagerVerifyResult(String str) {
        this.ticket = str;
    }
}
