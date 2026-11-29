package com.heytap.msp.ipc.common.exception;

import com.heytap.mspsdk.exception.MspSdkException;

/* JADX INFO: loaded from: classes.dex */
public class IPCBridgeException extends MspSdkException {
    public IPCBridgeException(String str, int i9) {
        super(i9, str);
    }

    public IPCBridgeException(String str, Throwable th, int i9) {
        super(str, th, i9);
    }

    public IPCBridgeException(Throwable th, int i9) {
        super(th.getMessage(), th, i9);
    }
}
