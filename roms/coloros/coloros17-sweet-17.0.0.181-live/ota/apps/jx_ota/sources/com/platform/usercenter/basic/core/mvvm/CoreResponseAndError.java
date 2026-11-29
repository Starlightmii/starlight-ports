package com.platform.usercenter.basic.core.mvvm;

import com.heytap.mcssdk.mode.Message;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.network.trace.ITraceController;
import com.platform.usercenter.network.trace.LogScope;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CoreResponseAndError<Result, ErrorData> implements ITraceController {
    public int code;
    public Result data;
    public ErrorResp<ErrorData> error;
    private ErrorData errorData;

    @o7.b(alternate = {"msg"}, value = Message.MESSAGE)
    public String message;
    public boolean success;

    @Keep
    public static class ErrorResp<ErrorData> {
        public int code;
        public ErrorData errorData;

        @o7.b(alternate = {"msg"}, value = Message.MESSAGE)
        public String message;
    }

    private CoreResponseAndError(int i9, String str, ErrorData errordata) {
        this.code = i9;
        this.message = str;
        this.errorData = errordata;
    }

    public static <Result, ErrorData> CoreResponseAndError<Result, ErrorData> error(int i9, String str, ErrorData errordata) {
        return new CoreResponseAndError<>(i9, str, errordata);
    }

    public int getCode() {
        return this.code;
    }

    public Result getData() {
        return this.data;
    }

    public ErrorResp<ErrorData> getError() {
        return this.error;
    }

    public ErrorData getErrorData() {
        return this.errorData;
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

    public void setData(Result result) {
        this.data = result;
    }

    public void setError(ErrorResp<ErrorData> errorResp) {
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
}
