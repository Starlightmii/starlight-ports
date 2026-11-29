package com.platform.usercenter.sdk.verifysystembasic.data;

import androidx.annotation.Keep;
import androidx.view.e;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcVerifyResultData {
    private String businessId;
    private int code;
    private String msg;
    private String requestCode;
    private String ticket;

    public AcVerifyResultData() {
    }

    public String getBusinessId() {
        return this.businessId;
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getRequestCode() {
        return this.requestCode;
    }

    public String getTicket() {
        return this.ticket;
    }

    public void setBusinessId(String str) {
        this.businessId = str;
    }

    public void setCode(int i9) {
        this.code = i9;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setRequestCode(String str) {
        this.requestCode = str;
    }

    public void setTicket(String str) {
        this.ticket = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AcVerifyResultData{code=");
        sb2.append(this.code);
        sb2.append(", msg='");
        sb2.append(this.msg);
        sb2.append("', ticket='");
        sb2.append(this.ticket);
        sb2.append("', businessId='");
        sb2.append(this.businessId);
        sb2.append("', requestCode='");
        return e.p(sb2, this.requestCode, "'}");
    }

    public AcVerifyResultData(int i9, String str, String str2, String str3, String str4) {
        this.code = i9;
        this.msg = str;
        this.ticket = str2;
        this.businessId = str3;
        this.requestCode = str4;
    }
}
