package com.heytap.msp.okipc;

import android.os.Bundle;
import android.os.RemoteException;
import com.heytap.msp.okipc.aidl.IChannelCallback;

/* JADX INFO: loaded from: classes.dex */
public abstract class IPCRawRealCall implements IPCRawCall {
    protected IChannelCallback callback;
    protected IPCRawRequest request;
    public IPCRawResponse response;
    public long timestamp;

    public void binderDied() {
        respond(new RemoteException("binderDied"));
    }

    public Bundle bundle() {
        Bundle bundle = new Bundle();
        bundle.putBundle(Constants.KIT_REQUEST, this.request.asBundle());
        bundle.putBinder(Constants.KIT_CALLBACK, this.callback.asBinder());
        return bundle;
    }

    @Override // com.heytap.msp.okipc.IPCRawCall
    public IPCRawRequest request() {
        return this.request;
    }

    public void respond(Throwable th) {
    }

    public void respond(IPCRawResponse iPCRawResponse) {
        try {
            this.callback.callback(iPCRawResponse.serverToClient());
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
