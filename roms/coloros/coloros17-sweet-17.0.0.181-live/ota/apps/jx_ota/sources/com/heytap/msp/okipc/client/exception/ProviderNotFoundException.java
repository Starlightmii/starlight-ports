package com.heytap.msp.okipc.client.exception;

import com.heytap.msp.okipc.exception.IPCClientException;

/* JADX INFO: loaded from: classes.dex */
public class ProviderNotFoundException extends IPCClientException {
    public ProviderNotFoundException(String str, Throwable th) {
        super(str, th);
    }

    public ProviderNotFoundException(String str) {
        this(str, null);
    }
}
