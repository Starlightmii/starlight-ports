package com.heytap.msp.okipc.client;

import com.heytap.msp.okipc.IPCRawRealCall;
import com.heytap.msp.okipc.IPCRawRequest;
import com.heytap.msp.okipc.interceptor.Chain;
import com.heytap.msp.okipc.interceptor.Interceptor;

/* JADX INFO: loaded from: classes.dex */
public interface IPCClientInterceptor extends Interceptor<IPCRawRequest, Void, IPCRawRealCall> {
    @Override // com.heytap.msp.okipc.interceptor.Interceptor
    Void intercept(Chain<IPCRawRequest, Void, IPCRawRealCall> chain);
}
