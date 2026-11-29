package com.heytap.msp.okipc.exception;

import com.heytap.msp.okipc.Constants;

/* JADX INFO: loaded from: classes.dex */
public enum IPCServerExceptionType {
    TIMEOUT(Constants.STATUS_ERROR_TIMEOUT),
    BUNDLE_ERROR(Constants.STATUS_ERROR_BUNDLE),
    UNKNOWN_PROTOCOL(Constants.STATUS_ERROR_PROTOCOL),
    ROUTE_ERROR(Constants.STATUS_ERROR_ROUTE),
    EXECUTE_ERROR(Constants.STATUS_INTER_ERROR),
    UNCAUGHT_ERROR(Constants.STATUS_ERROR_KIT_UNCAUGHT),
    REJECTED(Constants.STATUS_ERROR_REJECTED);

    private final int statusCode;

    IPCServerExceptionType(int i9) {
        this.statusCode = i9;
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
