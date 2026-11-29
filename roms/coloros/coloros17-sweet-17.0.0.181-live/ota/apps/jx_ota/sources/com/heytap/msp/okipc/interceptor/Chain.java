package com.heytap.msp.okipc.interceptor;

/* JADX INFO: loaded from: classes.dex */
public interface Chain<REQUEST, RESPONSE, CALL> {
    CALL call();

    RESPONSE proceed(REQUEST request);

    REQUEST request();
}
