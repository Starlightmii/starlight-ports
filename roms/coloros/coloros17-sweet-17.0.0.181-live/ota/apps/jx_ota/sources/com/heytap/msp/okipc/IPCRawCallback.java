package com.heytap.msp.okipc;

/* JADX INFO: loaded from: classes.dex */
public interface IPCRawCallback {
    void onFailure(IPCRawCall iPCRawCall, Throwable th);

    void onResponse(IPCRawCall iPCRawCall, IPCRawResponse iPCRawResponse);
}
