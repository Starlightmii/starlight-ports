package com.platform.usercenter.basic.core.mvvm.protocol;

import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.AppExecutors;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.Objects;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.tools.word.WordManager;
import u3.h;
import ye.b;
import ye.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseProtocolTokenHandleBound<ResultType, RequestType> implements ProtocolCommand<ResultType> {
    private g0 resultSource;
    private final k0 result = new k0();
    private final AppExecutors appExecutors = AppExecutors.getInstance();

    private void fetchData() {
        this.result.setValue(Resource.start(null));
        g0 g0Var = this.resultSource;
        if (g0Var != null) {
            this.result.c(g0Var);
        }
        g0 g0VarLoadFromDb = loadFromDb();
        this.result.b(g0VarLoadFromDb, new c(this, g0VarLoadFromDb, 0));
    }

    private void fetchFromNetwork(g0 g0Var) {
        getSecondaryToken().observeForever(new c(this, g0Var, 1));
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
            this.result.b(g0Var, new b(this, 2));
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
        this.result.b(g0VarLoadFromDb, new b(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$5(CoreResponse coreResponse) {
        saveCallResult(processResponse(coreResponse));
        this.appExecutors.mainThread().execute(new h(this, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$6(CoreResponse coreResponse, Object obj) {
        if (coreResponse.getError() != null) {
            setValue(Resource.error(coreResponse.getError().code, coreResponse.getError().message, null));
            return;
        }
        setValue(Resource.error(coreResponse.getCode(), WordManager.getInstance().getString(BaseApp.mContext, coreResponse.getCode(), coreResponse.getMessage()), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$7(g0 g0Var, g0 g0Var2, CoreResponse coreResponse) {
        this.result.c(g0Var);
        this.result.c(g0Var2);
        if (coreResponse.getData() != null) {
            this.appExecutors.diskIO().execute(new p000if.c(14, this, coreResponse));
            return;
        }
        onFetchFailed();
        this.resultSource = g0Var2;
        this.result.b(g0Var2, new com.platform.usercenter.basic.core.mvvm.c(4, this, coreResponse));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchFromNetwork$8(g0 g0Var, String str) {
        g0 g0VarCreateCall = createCall(str);
        this.result.b(g0Var, new b(this, 0));
        this.result.b(g0VarCreateCall, new com.platform.usercenter.basic.core.mvvm.b(this, g0VarCreateCall, g0Var, 1));
    }

    private void setValue(Resource<ResultType> resource) {
        if (Objects.equals(this.result.getValue(), resource)) {
            return;
        }
        this.result.setValue(resource);
    }

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public g0 asLiveData() {
        return this.result;
    }

    public abstract g0 createCall(String str);

    public abstract g0 getSecondaryToken();

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public void handle() {
        fetchData();
    }

    public abstract g0 loadFromDb();

    public void onFetchFailed() {
    }

    public RequestType processResponse(CoreResponse<RequestType> coreResponse) {
        return coreResponse.getData();
    }

    public abstract void saveCallResult(RequestType requesttype);

    public abstract boolean shouldFetch(ResultType resulttype);
}
