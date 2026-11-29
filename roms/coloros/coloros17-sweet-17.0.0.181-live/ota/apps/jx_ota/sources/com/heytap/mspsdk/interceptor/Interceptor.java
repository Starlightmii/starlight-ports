package com.heytap.mspsdk.interceptor;

/* JADX INFO: loaded from: classes.dex */
public interface Interceptor<REQUEST, RESPONSE> {
    RESPONSE intercept(Chain<REQUEST, RESPONSE> chain);
}
