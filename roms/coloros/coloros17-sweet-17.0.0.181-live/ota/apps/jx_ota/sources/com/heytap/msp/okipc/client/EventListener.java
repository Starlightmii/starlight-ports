package com.heytap.msp.okipc.client;

import com.heytap.msp.okipc.IPCRawCall;
import com.heytap.msp.okipc.IPCRawRealCall;

/* JADX INFO: loaded from: classes.dex */
public abstract class EventListener {
    public static final EventListener NONE = new EventListener() { // from class: com.heytap.msp.okipc.client.EventListener.1
    };

    public interface Factory {
        EventListener create(IPCRawCall iPCRawCall);
    }

    public void callEnd(IPCRawCall iPCRawCall) {
    }

    public void callFailed(IPCRawCall iPCRawCall, Throwable th) {
    }

    public void callStart(IPCRawCall iPCRawCall) {
    }

    public void connectEnd(IPCRawCall iPCRawCall) {
    }

    public void connectFailed(IPCRawCall iPCRawCall, Throwable th) {
    }

    public void connectStart(IPCRawCall iPCRawCall) {
    }

    public void connectionAcquired(IPCRawCall iPCRawCall) {
    }

    public void disconnect(IPCRawRealCall iPCRawRealCall) {
    }

    public void requestEnd(IPCRawCall iPCRawCall) {
    }

    public void requestFailed(IPCRawCall iPCRawCall, Throwable th) {
    }

    public void requestStart(IPCRawCall iPCRawCall) {
    }
}
