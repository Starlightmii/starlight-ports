package com.heytap.msp.okipc;

/* JADX INFO: loaded from: classes.dex */
public interface IPCRawCall {

    public interface Factory<T extends IPCRawCall> {
        T newCall(IPCRawRequest iPCRawRequest);
    }

    IPCRawRequest request();

    IPCRawResponse response();
}
