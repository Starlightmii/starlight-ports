package com.heytap.msp.okipc.exception;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class IPCBuiltInExceptionFactory extends IPCExceptionFactory {
    private static final IPCBuiltInExceptionFactory INSTANCE = new IPCBuiltInExceptionFactory();

    public static IPCBuiltInExceptionFactory getInstance() {
        return INSTANCE;
    }

    @Override // com.heytap.msp.okipc.exception.IPCExceptionFactory
    public IPCException readFromServer(int i9, String str) {
        IPCServerException iPCServerRejectedException;
        if (i9 == IPCServerExceptionType.TIMEOUT.getStatusCode()) {
            iPCServerRejectedException = new IPCServerTimeoutException();
        } else if (i9 == IPCServerExceptionType.BUNDLE_ERROR.getStatusCode()) {
            iPCServerRejectedException = new IPCServerBundleException();
        } else if (i9 == IPCServerExceptionType.UNKNOWN_PROTOCOL.getStatusCode()) {
            iPCServerRejectedException = new IPCServerUnknownProtocolException();
        } else if (i9 == IPCServerExceptionType.ROUTE_ERROR.getStatusCode()) {
            iPCServerRejectedException = new IPCServerRouteException();
        } else if (i9 == IPCServerExceptionType.EXECUTE_ERROR.getStatusCode()) {
            iPCServerRejectedException = new IPCServerExecuteException();
        } else {
            if (i9 != IPCServerExceptionType.REJECTED.getStatusCode()) {
                return new IPCUnknownException(str);
            }
            iPCServerRejectedException = new IPCServerRejectedException();
        }
        try {
            iPCServerRejectedException.readFrom(new JSONObject(str));
            return iPCServerRejectedException;
        } catch (Exception unused) {
            return new IPCUnknownException(str);
        }
    }
}
