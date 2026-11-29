package com.heytap.msp.okipc.interceptor;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StandardListChain<REQUEST, RESPONSE, CALL> implements Chain<REQUEST, RESPONSE, CALL> {
    private final CALL call;
    int currentIndex;
    List<Interceptor<REQUEST, RESPONSE, CALL>> interceptors;
    private final REQUEST originRequest;

    public StandardListChain(List<Interceptor<REQUEST, RESPONSE, CALL>> list, int i9, REQUEST request, CALL call) {
        this.interceptors = list;
        this.currentIndex = i9;
        this.originRequest = request;
        this.call = call;
    }

    @Override // com.heytap.msp.okipc.interceptor.Chain
    public CALL call() {
        return this.call;
    }

    @Override // com.heytap.msp.okipc.interceptor.Chain
    public RESPONSE proceed(REQUEST request) {
        int i9 = this.currentIndex;
        if (i9 < 0 || i9 >= this.interceptors.size()) {
            throw new IndexOutOfBoundsException("interceptors out bounds");
        }
        return this.interceptors.get(this.currentIndex).intercept(new StandardListChain(this.interceptors, this.currentIndex + 1, request, this.call));
    }

    @Override // com.heytap.msp.okipc.interceptor.Chain
    public REQUEST request() {
        return this.originRequest;
    }
}
