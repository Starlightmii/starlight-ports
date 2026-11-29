package com.heytap.usercenter.accountsdk.http;

import com.platform.usercenter.basic.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface UCRequestCallBack<T> {
    void onReqFinish(T t4);

    Object onReqLoading(byte[] bArr);

    void onReqStart();
}
