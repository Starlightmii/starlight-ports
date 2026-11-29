package com.heytap.msp.okipc.client;

import com.heytap.msp.okipc.IErrorHandler;
import com.heytap.msp.okipc.IPCIntermediate;
import com.heytap.msp.okipc.IPCRawCall;
import com.heytap.msp.okipc.IPCRawCallback;
import com.heytap.msp.okipc.IPCRawRealCall;
import com.heytap.msp.okipc.IPCRawRequest;
import com.heytap.msp.okipc.IPCRawResponse;
import com.heytap.msp.okipc.aidl.IChannelCallback;
import com.heytap.msp.okipc.wild.IClientCallback;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class IPCClientCall extends IPCRawRealCall implements IPCRawCall {
    IPCClient client;
    private final AtomicBoolean responded = new AtomicBoolean(false);
    private EventListener eventListener = EventListener.NONE;

    public static class CallbackWrapper extends IChannelCallbackWrapper implements IClientCallback {
        IPCClientCall call;
        IPCRawCallback callback;

        public CallbackWrapper(IPCClientCall iPCClientCall, IPCRawCallback iPCRawCallback, Executor executor) {
            super(executor);
            this.callback = iPCRawCallback;
            this.call = iPCClientCall;
        }

        @Override // com.heytap.msp.okipc.wild.IClientCallback
        public void onClientError(Throwable th) {
            try {
                this.callback.onFailure(this.call, th);
            } catch (Throwable th2) {
                IErrorHandler errorHandler = IPCClient.getErrorHandler();
                if (errorHandler != null) {
                    errorHandler.handleError(th2);
                }
            }
        }

        @Override // com.heytap.msp.okipc.client.IChannelCallbackWrapper
        public void onIntermediate(IPCIntermediate iPCIntermediate) {
            super.onIntermediate(iPCIntermediate);
        }

        @Override // com.heytap.msp.okipc.client.IChannelCallbackWrapper
        public void onResponse(IPCRawResponse iPCRawResponse) {
            super.onResponse(iPCRawResponse);
            IPCClientCall iPCClientCall = this.call;
            iPCClientCall.response = iPCRawResponse;
            iPCClientCall.getEventListener().callEnd(this.call);
            try {
                if (iPCRawResponse.isSuccess()) {
                    this.callback.onResponse(this.call, iPCRawResponse);
                } else {
                    this.callback.onFailure(this.call, iPCRawResponse.error());
                }
            } catch (Throwable th) {
                IErrorHandler errorHandler = IPCClient.getErrorHandler();
                if (errorHandler != null) {
                    errorHandler.handleError(th);
                }
            }
        }
    }

    public IPCClientCall(IPCClient iPCClient, IPCRawRequest iPCRawRequest) {
        this.client = iPCClient;
        this.request = iPCRawRequest;
    }

    public void enqueue(IPCRawCallback iPCRawCallback) {
        this.callback = new CallbackWrapper(this, iPCRawCallback, this.client.getReceiveExecutor());
        this.client.enqueue(this);
    }

    public EventListener getEventListener() {
        return this.eventListener;
    }

    @Override // com.heytap.msp.okipc.IPCRawRealCall
    public void respond(IPCRawResponse iPCRawResponse) {
        this.response = iPCRawResponse;
    }

    @Override // com.heytap.msp.okipc.IPCRawCall
    public IPCRawResponse response() {
        return this.response;
    }

    public void setEventListener(EventListener eventListener) {
        this.eventListener = eventListener;
    }

    @Override // com.heytap.msp.okipc.IPCRawRealCall
    public void respond(Throwable th) {
        if (!this.responded.compareAndSet(false, true)) {
            IErrorHandler errorHandler = IPCClient.getErrorHandler();
            if (errorHandler != null) {
                errorHandler.handleError(th);
                return;
            }
            return;
        }
        this.eventListener.callFailed(this, th);
        try {
            IChannelCallback iChannelCallback = this.callback;
            if (iChannelCallback instanceof IClientCallback) {
                ((IClientCallback) iChannelCallback).onClientError(th);
            }
        } catch (Throwable th2) {
            IErrorHandler errorHandler2 = IPCClient.getErrorHandler();
            if (errorHandler2 != null) {
                errorHandler2.handleError(th2);
            }
        }
    }
}
