package com.heytap.msp.okipc.exception;

import com.heytap.backup.sdk.common.utils.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class IPCServerRouteException extends IPCServerException {
    private String path;

    public IPCServerRouteException() {
        this("");
    }

    @Override // com.heytap.msp.okipc.exception.IPCServerException
    public IPCServerExceptionType getExceptionType() {
        return IPCServerExceptionType.ROUTE_ERROR;
    }

    public String getPath() {
        return this.path;
    }

    @Override // com.heytap.msp.okipc.exception.IPCServerException
    public void readFrom(JSONObject jSONObject) {
        this.path = jSONObject.optString(Constants.MessagerConstants.PATH_KEY);
    }

    public void setPath(String str) {
        this.path = str;
    }

    @Override // com.heytap.msp.okipc.exception.IPCServerException
    public void writeTo(JSONObject jSONObject) {
        try {
            jSONObject.put(Constants.MessagerConstants.PATH_KEY, this.path);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public IPCServerRouteException(String str) {
        this.path = str;
    }
}
