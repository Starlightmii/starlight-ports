package com.platform.usercenter.basic.core.mvvm;

import androidx.lifecycle.f;
import androidx.lifecycle.g0;
import androidx.lifecycle.l0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseApiResponse<ResultType> {
    private l0 resultSource = new l0();

    public BaseApiResponse() {
        createCall().observeForever(new f(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ApiResponse apiResponse) {
        String errorMessage;
        int i9;
        CoreResponse<ResultType> coreResponse = (CoreResponse) apiResponse.getBody();
        boolean z10 = false;
        if (coreResponse == null) {
            int code = apiResponse.getCode();
            errorMessage = apiResponse.getErrorMessage();
            i9 = code;
        } else if (coreResponse.isSuccess()) {
            setValue(coreResponse);
            i9 = -1000;
            errorMessage = "";
            z10 = true;
        } else if (coreResponse.getError() != null) {
            i9 = coreResponse.getError().code;
            errorMessage = coreResponse.getError().message;
        } else {
            i9 = coreResponse.code;
            errorMessage = coreResponse.message;
        }
        if (z10) {
            return;
        }
        setValue(CoreResponse.error(i9, errorMessage));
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
}
