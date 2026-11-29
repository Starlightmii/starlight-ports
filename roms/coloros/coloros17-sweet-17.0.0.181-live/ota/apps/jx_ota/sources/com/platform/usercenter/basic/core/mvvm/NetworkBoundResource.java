package com.platform.usercenter.basic.core.mvvm;

import androidx.appcompat.app.l0;
import androidx.lifecycle.g0;
import androidx.lifecycle.k0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NetworkBoundResource<ResultType, RequestType> {
    private g0 resultSource;
    private final k0 result = new k0();
    private final AppExecutors appExecutors = AppExecutors.getInstance();

    public NetworkBoundResource() {
        fetchData();
    }

    private void fetchFromNetwork(g0 g0Var) {
        g0 g0VarCreateCall = createCall();
        this.result.b(g0Var, new a(this, 1));
        this.result.b(g0VarCreateCall, new b(this, g0VarCreateCall, g0Var, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchData$0(Object obj) {
        setValue(Resource.success(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$fetchData$1(g0 g0Var, Object obj) {
        this.result.c(g0Var);
        if (shouldFetch(obj)) {
            fetchFromNetwork(g0Var);
        } else {
            this.resultSource = g0Var;
            this.result.b(g0Var, new a(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$2(Object obj) {
        setValue(Resource.loading(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$3(Object obj) {
        setValue(Resource.success(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$4() {
        g0 g0VarLoadFromDb = loadFromDb();
        this.resultSource = g0VarLoadFromDb;
        this.result.b(g0VarLoadFromDb, new a(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$5(ApiResponse apiResponse) {
        saveCallResult(processResponse(apiResponse));
        this.appExecutors.mainThread().execute(new androidx.view.b(this, 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$6(ApiResponse apiResponse, Object obj) {
        setValue(Resource.error(apiResponse.getCode(), apiResponse.getErrorMessage(), obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$7(g0 g0Var, g0 g0Var2, ApiResponse apiResponse) {
        this.result.c(g0Var);
        this.result.c(g0Var2);
        if (apiResponse.isSuccessful()) {
            this.appExecutors.diskIO().execute(new l0(24, this, apiResponse));
            return;
        }
        onFetchFailed();
        this.resultSource = g0Var2;
        this.result.b(g0Var2, new c(0, this, apiResponse));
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
        this.result.setValue(Resource.start(null));
        g0 g0Var = this.resultSource;
        if (g0Var != null) {
            this.result.c(g0Var);
        }
        g0 g0VarLoadFromDb = loadFromDb();
        this.result.b(g0VarLoadFromDb, new c(1, this, g0VarLoadFromDb));
    }

    public abstract g0 loadFromDb();

    public void onFetchFailed() {
    }

    public RequestType processResponse(ApiResponse<RequestType> apiResponse) {
        return apiResponse.getBody();
    }

    public abstract void saveCallResult(RequestType requesttype);

    public abstract boolean shouldFetch(ResultType resulttype);
}
