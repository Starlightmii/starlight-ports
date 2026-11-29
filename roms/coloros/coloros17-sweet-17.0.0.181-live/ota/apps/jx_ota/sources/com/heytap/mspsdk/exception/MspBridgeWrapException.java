package com.heytap.mspsdk.exception;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public class MspBridgeWrapException extends MspSdkException {
    public MspBridgeWrapException(String str, Throwable th, int i9) {
        super(e.D("bridge: ", str), th, i9);
    }
}
