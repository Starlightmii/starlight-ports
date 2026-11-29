package com.heytap.mspsdk.interceptor;

import com.heytap.mspsdk.log.MspLog;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StandardListChain<REQUEST, RESPONSE> implements Chain<REQUEST, RESPONSE> {
    int currentIndex;
    List<Interceptor<REQUEST, RESPONSE>> interceptors;
    private final REQUEST originRequest;

    public StandardListChain(List<Interceptor<REQUEST, RESPONSE>> list, int i9, REQUEST request) {
        this.interceptors = list;
        this.currentIndex = i9;
        this.originRequest = request;
    }

    @Override // com.heytap.mspsdk.interceptor.Chain
    public RESPONSE proceed(REQUEST request) {
        int i9 = this.currentIndex;
        if (i9 < 0 || i9 >= this.interceptors.size()) {
            throw new IndexOutOfBoundsException("interceptors out bounds");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Interceptor<REQUEST, RESPONSE> interceptor = this.interceptors.get(this.currentIndex);
        RESPONSE responseIntercept = interceptor.intercept(new StandardListChain(this.interceptors, this.currentIndex + 1, request));
        MspLog.iIgnore("StandardListChain", interceptor.getClass().getSimpleName() + ", " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        return responseIntercept;
    }

    @Override // com.heytap.mspsdk.interceptor.Chain
    public REQUEST request() {
        return this.originRequest;
    }
}
