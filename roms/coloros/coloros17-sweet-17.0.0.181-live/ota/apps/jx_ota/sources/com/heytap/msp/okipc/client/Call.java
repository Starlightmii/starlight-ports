package com.heytap.msp.okipc.client;

import com.heytap.msp.okipc.IPCRawCall;
import com.heytap.msp.okipc.IPCRawCallback;
import com.heytap.msp.okipc.IPCRawRequest;
import com.heytap.msp.okipc.IPCRawResponse;
import com.heytap.msp.okipc.exception.ClientCallCreateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class Call<T> implements ICall<T> {
    private final IPCClient client;
    private final IPCRawRequest originRequest;
    private IPCClientCall rawCall;
    private final Converter<byte[], T> responseConverter;

    public Call(IPCRawRequest iPCRawRequest, IPCClient iPCClient, Converter<byte[], T> converter) {
        this.originRequest = iPCRawRequest;
        this.client = iPCClient;
        this.responseConverter = converter;
    }

    public IPCClientCall createRawCall() {
        return this.client.newCall(this.originRequest);
    }

    @Override // com.heytap.msp.okipc.client.ICall
    public void enqueue(final Callback<T> callback) {
        IPCClientCall iPCClientCallCreateRawCall;
        synchronized (this) {
            iPCClientCallCreateRawCall = this.rawCall;
            if (iPCClientCallCreateRawCall == null) {
                try {
                    iPCClientCallCreateRawCall = createRawCall();
                    this.rawCall = iPCClientCallCreateRawCall;
                } catch (Exception e3) {
                    callback.onFailure(this, new ClientCallCreateException(e3));
                    return;
                }
            }
        }
        iPCClientCallCreateRawCall.enqueue(new IPCRawCallback() { // from class: com.heytap.msp.okipc.client.Call.1
            private void callFailure(IPCRawCall iPCRawCall, Throwable th) {
                try {
                    callback.onFailure(Call.this, th);
                } catch (Throwable unused) {
                    IPCClient.handleUncaughtError(th);
                }
            }

            @Override // com.heytap.msp.okipc.IPCRawCallback
            public void onFailure(IPCRawCall iPCRawCall, Throwable th) {
                callFailure(iPCRawCall, th);
            }

            @Override // com.heytap.msp.okipc.IPCRawCallback
            public void onResponse(IPCRawCall iPCRawCall, IPCRawResponse iPCRawResponse) {
                Response<T> response;
                try {
                    response = Call.this.parseResponse(iPCRawResponse);
                } catch (Throwable th) {
                    callFailure(iPCRawCall, th);
                    response = null;
                }
                try {
                    callback.onResponse(Call.this, response);
                } catch (Throwable th2) {
                    IPCClient.handleUncaughtError(th2);
                }
            }
        });
    }

    @Override // com.heytap.msp.okipc.client.ICall
    public Response<T> execute() {
        return null;
    }

    public Response<T> parseResponse(IPCRawResponse iPCRawResponse) throws IOException {
        byte[] bArr = iPCRawResponse.body;
        int iCode = iPCRawResponse.code();
        if (iCode < 200 || iCode >= 300) {
            return Response.error(bArr, iPCRawResponse);
        }
        try {
            return Response.success(this.responseConverter.convert(bArr), iPCRawResponse);
        } catch (IOException unused) {
            return Response.error(null, iPCRawResponse);
        }
    }

    @Override // com.heytap.msp.okipc.client.ICall
    public IPCRawRequest request() {
        return this.rawCall.request();
    }
}
