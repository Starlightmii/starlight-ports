package com.heytap.msp.okipc;

import android.os.Bundle;
import androidx.view.e;
import com.heytap.msp.okipc.exception.IPCBuiltInExceptionFactory;
import com.heytap.msp.okipc.exception.IPCException;
import com.heytap.msp.okipc.exception.IPCServerException;
import com.heytap.msp.okipc.exception.IPCServerExecuteException;
import com.heytap.msp.okipc.exception.IPCUnknownException;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class IPCRawResponse {
    public final byte[] body;
    public final Headers headers;
    public int statusCode;

    public IPCRawResponse(byte[] bArr, Headers headers, int i9) {
        this.body = bArr == null ? new byte[0] : bArr;
        this.headers = headers == null ? new Headers() : headers;
        this.statusCode = i9;
    }

    public static IPCRawResponse clientFetchServer(Bundle bundle) {
        Headers headers;
        int i9;
        byte[] byteArray = new byte[0];
        if (bundle != null) {
            byteArray = bundle.getByteArray(Constants.KIT_RES_BODY);
            headers = new Headers(bundle.getBundle(Constants.KIT_HEADERS));
            i9 = bundle.getInt(Constants.STATUS_CODE);
        } else {
            headers = null;
            i9 = Constants.STATUS_EMPTY_RESPONSE;
        }
        return new IPCRawResponse(byteArray, headers, i9);
    }

    public static IPCRawResponse executeErr(Throwable th) {
        return serverError(new IPCServerExecuteException("", th));
    }

    public static IPCRawResponse of(Headers headers, byte[] bArr) {
        return new IPCRawResponse(bArr, headers, 200);
    }

    public static IPCException parseServerError(int i9, String str) {
        try {
            return IPCBuiltInExceptionFactory.getInstance().readFromServer(i9, str);
        } catch (Exception unused) {
            return new IPCUnknownException("code:" + i9 + ", msg:" + str);
        }
    }

    public static IPCRawResponse serverError(IPCServerException iPCServerException) {
        try {
            JSONObject jSONObject = new JSONObject();
            iPCServerException.writeTo(jSONObject);
            return new IPCRawResponse(jSONObject.toString().getBytes(StandardCharsets.UTF_8), new Headers(), iPCServerException.getExceptionType().getStatusCode());
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public int code() {
        return this.statusCode;
    }

    public Exception error(byte[] bArr) {
        if (bArr == null) {
            bArr = this.body;
        }
        String str = new String(bArr, StandardCharsets.UTF_8);
        IPCException serverError = parseServerError(this.statusCode, str);
        return serverError != null ? serverError : new IPCUnknownException(str);
    }

    public boolean isSuccess() {
        return this.statusCode == 200;
    }

    public Bundle serverToClient() {
        Bundle bundle = new Bundle();
        bundle.putInt(Constants.MSP_PROTOCOL_VERSION, 1);
        bundle.putInt(Constants.MSP_TRANSACTION_TYPE, 0);
        bundle.putByteArray(Constants.KIT_RES_BODY, this.body);
        Headers headers = this.headers;
        if (headers != null) {
            bundle.putBundle(Constants.KIT_HEADERS, headers.asBundle());
        }
        bundle.putInt(Constants.STATUS_CODE, this.statusCode);
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IPCRawResponse(statusCode=");
        sb2.append(this.statusCode);
        sb2.append(", headers=");
        sb2.append(this.headers);
        sb2.append(", body=");
        return e.p(sb2, new String(this.body), ")");
    }

    public IPCRawResponse(byte[] bArr, Headers headers) {
        this(bArr, headers, 200);
    }

    public Exception error() {
        return error(null);
    }

    public IPCRawResponse(byte[] bArr) {
        this(bArr, null, 200);
    }
}
