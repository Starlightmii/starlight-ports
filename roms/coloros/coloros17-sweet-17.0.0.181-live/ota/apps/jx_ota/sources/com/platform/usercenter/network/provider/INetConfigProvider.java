package com.platform.usercenter.network.provider;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import retrofit2.i;

/* JADX INFO: loaded from: classes2.dex */
public interface INetConfigProvider {
    i getConvertFactory();

    String getHostByEnvironment();

    HostnameVerifier getHostnameVerifier();

    SSLSocketFactory getSSLSocketFactory();

    X509TrustManager getTrustManager();

    boolean isDebug();

    boolean isEncryption();

    boolean isHttps();
}
