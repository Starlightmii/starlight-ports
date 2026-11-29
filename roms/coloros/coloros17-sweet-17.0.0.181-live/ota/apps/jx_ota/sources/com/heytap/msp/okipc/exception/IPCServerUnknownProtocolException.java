package com.heytap.msp.okipc.exception;

import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class IPCServerUnknownProtocolException extends IPCServerException {
    private int version;

    public IPCServerUnknownProtocolException() {
        this(0);
    }

    @Override // com.heytap.msp.okipc.exception.IPCServerException
    public IPCServerExceptionType getExceptionType() {
        return IPCServerExceptionType.UNKNOWN_PROTOCOL;
    }

    public int getVersion() {
        return this.version;
    }

    @Override // com.heytap.msp.okipc.exception.IPCServerException
    public void readFrom(JSONObject jSONObject) {
        this.version = jSONObject.optInt(BRPluginConfig.VERSION, 0);
    }

    public void setVersion(int i9) {
        this.version = i9;
    }

    @Override // com.heytap.msp.okipc.exception.IPCServerException
    public void writeTo(JSONObject jSONObject) {
        try {
            jSONObject.put(BRPluginConfig.VERSION, this.version);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public IPCServerUnknownProtocolException(int i9) {
        this.version = i9;
    }
}
