package com.platform.usercenter.basic.core.mvvm;

import androidx.lifecycle.f;
import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NetworkResource<ResultType> {
    private final k0 result = new k0();
    private l0 resultSource = new l0();
    private final AppExecutors appExecutors = AppExecutors.getInstance();

    public NetworkResource() {
        fetchData();
    }

    private void fetchFromNetwork() {
        g0 g0VarCreateCall = createCall();
        this.result.b(g0VarCreateCall, new c(2, this, g0VarCreateCall));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$0(Object obj) {
        setValue(Resource.success(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$1(ApiResponse apiResponse, Object obj) {
        setValue(Resource.error(apiResponse.getCode(), apiResponse.getErrorMessage(), obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$2(ApiResponse apiResponse) {
        if (!apiResponse.isSuccessful()) {
            this.result.b(this.resultSource, new c(3, this, apiResponse));
        } else {
            this.resultSource.setValue(processResponse(apiResponse));
            this.result.b(this.resultSource, new f(this, 4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$3(g0 g0Var, ApiResponse apiResponse) {
        this.result.c(g0Var);
        this.appExecutors.mainThread().execute(new androidx.appcompat.app.l0(25, this, apiResponse));
    }

    private ResultType processResponse(ApiResponse<ResultType> apiResponse) {
        return apiResponse.getBody();
    }

    private void setValue(Resource<ResultType> resource) {
        if (Objects.equals(this.result.getValue(), resource)) {
            return;
        }
        this.result.setValue(resource);
    }

    public g0 asLiveData() {
        return this.result;
    }

    public abstract g0 createCall();

    public void fetchData() {
        this.result.setValue(Resource.loading(null));
        this.result.c(this.resultSource);
        fetchFromNetwork();
    }
}
