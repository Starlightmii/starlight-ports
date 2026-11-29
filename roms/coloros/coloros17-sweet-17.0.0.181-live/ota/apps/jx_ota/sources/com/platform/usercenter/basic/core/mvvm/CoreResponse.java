package com.platform.usercenter.basic.core.mvvm;

import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.network.trace.ITraceController;
import com.platform.usercenter.network.trace.LogScope;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CoreResponse<T> implements ITraceController {

    @o7.b(alternate = {"result"}, value = CommandMessage.CODE)
    public int code;
    public T data;
    public ErrorResp error;

    @o7.b(alternate = {"msg", "resultMsg", "errMsg"}, value = Message.MESSAGE)
    public String message;
    public boolean success;

    @Keep
    public static class ErrorResp {
        public int code;

        @o7.b(alternate = {"msg"}, value = Message.MESSAGE)
        public String message;
    }

    private CoreResponse(int i9, String str, T t4) {
        this.code = i9;
        this.message = str;
        this.data = t4;
    }

    public static <T> CoreResponse<T> error(int i9, String str) {
        return new CoreResponse<>(i9, str, null);
    }

    public static <T> CoreResponse<T> success(T t4) {
        return new CoreResponse<>(t4);
    }

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public ErrorResp getError() {
        return this.error;
    }

    public String getMessage() {
        return this.message;
    }

    public boolean isSuccess() {
        return this.success;
    }

    @Override // com.platform.usercenter.network.trace.ITraceController
    public LogScope logControl() {
        return this.success ? LogScope.LOG_CLEARTEXT_PART : LogScope.LOG_ALL;
    }

    public void setCode(int i9) {
        this.code = i9;
    }

    public void setData(T t4) {
        this.data = t4;
    }

    public void setError(ErrorResp errorResp) {
        this.error = errorResp;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setSuccess(boolean z10) {
        this.success = z10;
    }

    @Override // com.platform.usercenter.network.trace.ITraceController
    public boolean traceControl(Map<String, String> map) {
        return !this.success;
    }

    public static <T> CoreResponse<T> error(int i9, String str, T t4) {
        return new CoreResponse<>(i9, str, t4);
    }

    private CoreResponse(T t4) {
        this.data = t4;
    }
}
