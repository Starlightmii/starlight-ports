package com.heytap.msp.okipc.server;

import com.heytap.msp.okipc.IPCRawResponse;

/* JADX INFO: loaded from: classes.dex */
public abstract class ServerEventListener {
    public static final ServerEventListener NONE = new ServerEventListener() { // from class: com.heytap.msp.okipc.server.ServerEventListener.1
    };

    public void onCallExecuteEnd(IPCServerCall iPCServerCall) {
    }

    public void onCallExecuteStart(IPCServerCall iPCServerCall) {
    }

    public void onCallFailed(IPCServerCall iPCServerCall, Throwable th) {
    }

    public void onCallParsed(IPCServerCall iPCServerCall) {
    }

    public void onCallReceived(int i9) {
    }

    public void onCallRespond(IPCServerCall iPCServerCall, IPCRawResponse iPCRawResponse) {
    }

    public void onProviderQuery() {
    }

    public void onRouteDispatch(IPCServerCall iPCServerCall, String str) {
    }

    public void onServerStarted() {
    }

    public void onServerStarting() {
    }

    public void onServiceBind() {
    }

    public void onServiceCreate() {
    }

    public void onServiceDestroy() {
    }

    public void onServiceStart() {
    }

    public void onServiceUnbind() {
    }
}
