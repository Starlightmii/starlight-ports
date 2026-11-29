package com.platform.usercenter.basic.core.mvvm.protocol;

import androidx.emoji2.text.k;
import androidx.lifecycle.g0;
import androidx.lifecycle.l0;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.AppExecutors;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.Objects;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.tools.word.WordManager;
import ye.d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseProtocolTokenHandleParse<ResultType, ParseResultType> implements ProtocolCommand<ParseResultType> {
    private l0 result = new l0();
    private final AppExecutors appExecutors = AppExecutors.getInstance();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$handle$0(Object obj, Object obj2) {
        saveCallResult(obj);
        postValue(Resource.success(obj2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handle$1(CoreResponse coreResponse) {
        if (coreResponse.isSuccess()) {
            ResultType resulttypeProcessResponse = processResponse(parseResponse(coreResponse));
            ParseResultType coreResponse2 = parseCoreResponse(resulttypeProcessResponse);
            if (!shouldSaveResult() || resulttypeProcessResponse == null) {
                setValue(Resource.success(coreResponse2));
                return;
            } else {
                this.appExecutors.diskIO().execute(new k(this, 21, resulttypeProcessResponse, coreResponse2));
                return;
            }
        }
        ParseResultType coreResponse3 = parseCoreResponse(processResponse(coreResponse));
        if (coreResponse.getError() != null) {
            setValue(Resource.error(coreResponse.getError().code, coreResponse.getError().message, coreResponse3));
            return;
        }
        setValue(Resource.error(coreResponse.getCode(), WordManager.getInstance().getString(BaseApp.mContext, coreResponse.getCode(), coreResponse.getMessage()), coreResponse3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handle$2(String str) {
        createCall(str).observeForever(new d(this, 1));
    }

    private void postValue(Resource<ParseResultType> resource) {
        if (Objects.equals(this.result.getValue(), resource)) {
            return;
        }
        this.result.postValue(resource);
    }

    private ResultType processResponse(CoreResponse<ResultType> coreResponse) {
        return coreResponse.getData();
    }

    private void setValue(Resource<ParseResultType> resource) {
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
        setValue(Resource.loading(null));
        getSecondaryToken().observeForever(new d(this, 0));
    }

    public abstract ParseResultType parseCoreResponse(ResultType resulttype);

    public CoreResponse<ResultType> parseResponse(CoreResponse<ResultType> coreResponse) {
        return coreResponse;
    }

    public void saveCallResult(ResultType resulttype) {
    }

    public boolean shouldSaveResult() {
        return false;
    }
}
