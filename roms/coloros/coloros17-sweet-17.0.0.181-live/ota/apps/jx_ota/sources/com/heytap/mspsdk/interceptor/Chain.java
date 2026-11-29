package com.heytap.mspsdk.interceptor;

/* JADX INFO: loaded from: classes.dex */
public interface Chain<REQUEST, RESPONSE> {
    RESPONSE proceed(REQUEST request);

    REQUEST request();
}
