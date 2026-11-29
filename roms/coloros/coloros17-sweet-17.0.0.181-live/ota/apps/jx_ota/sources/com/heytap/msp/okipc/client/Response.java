package com.heytap.msp.okipc.client;

import com.heytap.msp.okipc.IPCRawResponse;

/* JADX INFO: loaded from: classes.dex */
public class Response<T> {
    public final T body;
    public final byte[] errorBody;
    public final IPCRawResponse rawResponse;
    public final boolean successful;

    public Response(IPCRawResponse iPCRawResponse, T t4, byte[] bArr) {
        this.rawResponse = iPCRawResponse;
        this.body = t4;
        this.errorBody = bArr;
        this.successful = iPCRawResponse != null && iPCRawResponse.isSuccess();
    }

    public static <T> Response<T> success(T t4, IPCRawResponse iPCRawResponse) {
        return new Response<>(iPCRawResponse, t4);
    }

    public int code() {
        return this.rawResponse.code();
    }

    public Exception error() {
        return this.rawResponse.error(this.errorBody);
    }

    public static <T> Response<T> error(byte[] bArr, IPCRawResponse iPCRawResponse) {
        return new Response<>(iPCRawResponse, null, bArr);
    }

    public Response(IPCRawResponse iPCRawResponse, T t4) {
        this(iPCRawResponse, t4, null);
    }
}
