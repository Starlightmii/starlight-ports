package com.platform.usercenter.account.ams.bean;

import androidx.annotation.Keep;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcOauthApiResponse<T> {
    private int code;
    private T data;
    private String msg;

    public AcOauthApiResponse(int i9, String str, T t4) {
        this.code = i9;
        this.msg = str;
        this.data = t4;
    }

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean isSuccess() {
        return this.code == ResponseEnum.SUCCESS.getCode();
    }

    public String toString() {
        return "{code=" + this.code + ", msg='" + this.msg + "', data=" + this.data + '}';
    }
}
