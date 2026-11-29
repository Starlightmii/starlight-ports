package com.heytap.msp.okipc.server;

import com.heytap.msp.okipc.IErrorHandler;
import com.heytap.msp.okipc.IPCRawRealCall;
import com.heytap.msp.okipc.IPCRawRequest;
import com.heytap.msp.okipc.IPCRawResponse;
import com.heytap.msp.okipc.aidl.IChannelCallback;
import com.heytap.msp.okipc.exception.IPCServerException;

/* JADX INFO: loaded from: classes.dex */
public class IPCServerCall extends IPCRawRealCall {
    private ServerEventListener eventListener;

    public IPCServerCall() {
    }

    public static IPCServerCall serverParse(IPCRawRequest iPCRawRequest, IChannelCallback iChannelCallback, ServerEventListener serverEventListener) {
        return new IPCServerCall(iPCRawRequest, iChannelCallback, serverEventListener);
    }

    @Override // com.heytap.msp.okipc.IPCRawRealCall
    public void respond(IPCRawResponse iPCRawResponse) {
        this.eventListener.onCallRespond(this, iPCRawResponse);
        super.respond(iPCRawResponse);
    }

    @Override // com.heytap.msp.okipc.IPCRawCall
    public IPCRawResponse response() {
        return this.response;
    }

    public String toString() {
        return "IPCServerCall{request=" + this.request + ", response=" + this.response + ", callback=" + this.callback + '}';
    }

    private IPCServerCall(IPCRawRequest iPCRawRequest, IChannelCallback iChannelCallback, ServerEventListener serverEventListener) {
        this.request = iPCRawRequest;
        this.callback = iChannelCallback;
        this.eventListener = serverEventListener;
    }

    @Override // com.heytap.msp.okipc.IPCRawRealCall
    public void respond(Throwable th) {
        try {
            if (th instanceof IPCServerException) {
                respond(IPCRawResponse.serverError((IPCServerException) th));
            } else {
                respond(IPCRawResponse.executeErr(th));
            }
        } catch (Exception e3) {
            IErrorHandler errorHandler = IPCServer.getInstance().getErrorHandler();
            if (errorHandler != null) {
                errorHandler.handleError(e3);
            }
        }
    }
}
