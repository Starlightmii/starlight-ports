package com.heytap.msp.okipc.client;

/* JADX INFO: loaded from: classes.dex */
public interface Callback<T> {
    void onFailure(ICall<T> iCall, Throwable th);

    void onResponse(ICall<T> iCall, Response<T> response);
}
