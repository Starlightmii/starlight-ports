package com.heytap.msp.okipc.client;

import com.heytap.msp.okipc.IPCRawRequest;

/* JADX INFO: loaded from: classes.dex */
public interface ICall<T> {
    void enqueue(Callback<T> callback);

    Response<T> execute() throws Exception;

    IPCRawRequest request();
}
