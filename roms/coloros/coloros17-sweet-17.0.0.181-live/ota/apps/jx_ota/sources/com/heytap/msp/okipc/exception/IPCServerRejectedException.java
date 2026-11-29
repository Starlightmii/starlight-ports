package com.heytap.msp.okipc.exception;

import com.heytap.mcssdk.mode.Message;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class IPCServerRejectedException extends IPCServerException {
    private String message;

    public IPCServerRejectedException() {
        this("IPC dispatch blocked, please retry later");
    }

    @Override // com.heytap.msp.okipc.exception.IPCServerException
    public IPCServerExceptionType getExceptionType() {
        return IPCServerExceptionType.REJECTED;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // com.heytap.msp.okipc.exception.IPCServerException
    public void readFrom(JSONObject jSONObject) {
        this.message = jSONObject.optString(Message.MESSAGE, "IPC dispatch blocked, please retry later");
    }

    @Override // com.heytap.msp.okipc.exception.IPCServerException
    public void writeTo(JSONObject jSONObject) {
        try {
            jSONObject.put(Message.MESSAGE, this.message);
        } catch (Exception unused) {
        }
    }

    public IPCServerRejectedException(String str) {
        this.message = str;
    }
}
