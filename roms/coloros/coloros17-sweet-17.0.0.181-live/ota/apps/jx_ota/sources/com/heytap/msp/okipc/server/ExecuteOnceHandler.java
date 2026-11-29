package com.heytap.msp.okipc.server;

import com.heytap.msp.okipc.IPCRawResponse;

/* JADX INFO: loaded from: classes.dex */
public interface ExecuteOnceHandler extends Handler {
    IPCRawResponse handle(IPCServerCall iPCServerCall) throws Exception;
}
