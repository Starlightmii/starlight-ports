package com.platform.usercenter.basic.core.mvvm;

import androidx.lifecycle.f;
import androidx.lifecycle.g0;
import androidx.lifecycle.l0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseApiResponseAndErrorData<ResultType, ErrorData> {
    private l0 resultSource = new l0();

    public BaseApiResponseAndErrorData() {
        createCall().observeForever(new f(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ApiResponse apiResponse) {
        CoreResponse<ResultType> coreResponse = parseCoreResponse((CoreResponseAndError) apiResponse.getBody());
        if (coreResponse != null) {
            setValue(coreResponse);
        } else {
            setValue(CoreResponse.error(apiResponse.getCode(), apiResponse.getErrorMessage()));
        }
    }

    private void setValue(CoreResponse<ResultType> coreResponse) {
        if (Objects.equals(this.resultSource.getValue(), coreResponse)) {
            return;
        }
        this.resultSource.setValue(coreResponse);
    }

    public g0 asLiveData() {
        return this.resultSource;
    }

    public abstract g0 createCall();

    public abstract CoreResponse<ResultType> parseCoreResponse(CoreResponseAndError<ResultType, ErrorData> coreResponseAndError);
}
