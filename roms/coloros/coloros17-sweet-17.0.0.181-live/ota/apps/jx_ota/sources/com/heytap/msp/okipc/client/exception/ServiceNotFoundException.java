package com.heytap.msp.okipc.client.exception;

import com.heytap.msp.okipc.exception.IPCClientException;

/* JADX INFO: loaded from: classes.dex */
public class ServiceNotFoundException extends IPCClientException {
    public ServiceNotFoundException(String str) {
        super(str, null);
    }

    public ServiceNotFoundException(String str, Throwable th) {
        super(str, th);
    }
}
