package com.platform.usercenter.basic.core.mvvm.protocol;

import androidx.emoji2.text.k;
import androidx.lifecycle.f;
import androidx.lifecycle.g0;
import androidx.lifecycle.l0;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.AppExecutors;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.Objects;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.tools.word.WordManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseProtocolNoTokenHandleParse<ResultType, ParseResultType> implements ProtocolCommand<ResultType> {
    private l0 result = new l0();
    private final AppExecutors appExecutors = AppExecutors.getInstance();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$handle$0(Object obj, Object obj2) {
        if (obj != 0) {
            saveCallResult(obj);
        }
        postValue(Resource.success(obj2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handle$1(CoreResponse coreResponse) {
        if (!coreResponse.isSuccess()) {
            if (coreResponse.getError() != null) {
                setValue(Resource.error(coreResponse.getError().code, coreResponse.getError().message, coreResponse.getData()));
                return;
            } else {
                int code = coreResponse.getCode();
                setValue(Resource.error(code, WordManager.getInstance().getString(BaseApp.mContext, code, coreResponse.getMessage()), coreResponse.getData()));
                return;
            }
        }
        ResultType resulttypeProcessResponse = processResponse(parseResponse(coreResponse));
        ParseResultType coreResponse2 = parseCoreResponse(resulttypeProcessResponse);
        if (!shouldSaveResult() || resulttypeProcessResponse == null) {
            setValue(Resource.success(resulttypeProcessResponse));
        } else {
            this.appExecutors.diskIO().execute(new k(this, 20, coreResponse2, resulttypeProcessResponse));
        }
    }

    private void postValue(Resource<ResultType> resource) {
        if (Objects.equals(this.result.getValue(), resource)) {
            return;
        }
        this.result.postValue(resource);
    }

    private ResultType processResponse(CoreResponse<ResultType> coreResponse) {
        return coreResponse.getData();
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

    public abstract g0 createCall();

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public void handle() {
        setValue(Resource.loading(null));
        createCall().observeForever(new f(this, 7));
    }

    public abstract ParseResultType parseCoreResponse(ResultType resulttype);

    public CoreResponse<ResultType> parseResponse(CoreResponse<ResultType> coreResponse) {
        return coreResponse;
    }

    public void saveCallResult(ParseResultType parseresulttype) {
    }

    public boolean shouldSaveResult() {
        return false;
    }
}
