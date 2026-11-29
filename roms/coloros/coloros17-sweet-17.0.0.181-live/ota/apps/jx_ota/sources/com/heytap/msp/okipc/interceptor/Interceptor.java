package com.heytap.msp.okipc.interceptor;

/* JADX INFO: loaded from: classes.dex */
public interface Interceptor<REQUEST, RESPONSE, CALL> {
    RESPONSE intercept(Chain<REQUEST, RESPONSE, CALL> chain);
}
