package com.heytap.mspsdk.proxy;

import com.heytap.mspsdk.interceptor.Chain;
import com.heytap.mspsdk.interceptor.Interceptor;

/* JADX INFO: loaded from: classes.dex */
public class RelativeConnectInterceptor implements Interceptor<InvokeRequest, Object> {
    @Override // com.heytap.mspsdk.interceptor.Interceptor
    public Object intercept(Chain<InvokeRequest, Object> chain) {
        return chain.proceed(chain.request());
    }
}
