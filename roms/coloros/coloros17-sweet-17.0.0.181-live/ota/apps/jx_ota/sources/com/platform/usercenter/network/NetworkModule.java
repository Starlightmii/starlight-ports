package com.platform.usercenter.network;

import bh.a;
import com.google.gson.b;
import com.google.gson.c;
import com.heytap.okhttp.extension.HeyConfig;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.calladapter.LiveDataCallAdapterFactory;
import com.platform.usercenter.network.header.IBizHeaderManager;
import com.platform.usercenter.network.header.UCDefaultBizHeader;
import com.platform.usercenter.network.interceptor.HeaderInterceptor;
import com.platform.usercenter.network.interceptor.SecurityRequestInterceptor;
import com.platform.usercenter.network.provider.INetConfigProvider;
import com.platform.usercenter.tools.datastructure.Lists;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.q;
import okhttp3.r;
import okhttp3.z;
import retrofit2.m0;
import retrofit2.n0;

/* JADX INFO: loaded from: classes2.dex */
public final class NetworkModule {
    private static final int CONNECT_TIME = 5;
    private static final int READ_TIME = 30;
    private static final int WRITE_TIME = 30;
    r eventListener;
    q eventListenerFactory;
    private final String mBaseUrl;
    private final IBizHeaderManager mBizHeaderManager;
    private final HeyConfig.Builder mConfig;
    private final WeakReference<INetConfigProvider> mConfigProvider = Builder.configProvider;
    private final List<InterceptorInsertHelper> mInsertHelpers;
    private AtomicInteger mInteger;
    private final LinkedList<z> mInterceptorList;
    private final boolean mIsDebug;
    private OkHttpClient mOkHttpClient;
    private n0 mRetrofit;

    public static final class Builder {
        public static WeakReference<INetConfigProvider> configProvider;
        AtomicInteger atomicInteger;
        final String baseUrl;
        IBizHeaderManager bizHeaderManager;
        r eventListener;
        q eventListenerFactory;
        HeyConfig.Builder heyConfig;
        boolean isDebug;
        final LinkedList<z> interceptorList = new LinkedList<>();
        final List<InterceptorInsertHelper> insertHelpers = new ArrayList();

        public Builder(String str) {
            this.baseUrl = str;
        }

        private void countFirstInterceptors(int i9) {
            this.atomicInteger.addAndGet(i9);
        }

        public Builder addInterceptorInsertHelper(InterceptorInsertHelper interceptorInsertHelper) {
            this.insertHelpers.add(interceptorInsertHelper);
            return this;
        }

        public NetworkModule build() {
            return new NetworkModule(this);
        }

        public Builder eventListener(r rVar) {
            this.eventListener = rVar;
            return this;
        }

        public Builder eventListenerFactory(q qVar) {
            this.eventListenerFactory = qVar;
            return this;
        }

        public Builder setBizHeaderManager(IBizHeaderManager iBizHeaderManager) {
            if (iBizHeaderManager == null) {
                return this;
            }
            this.bizHeaderManager = iBizHeaderManager;
            return this;
        }

        public Builder setFirstInterceptorList(List<z> list) {
            if (Lists.isNullOrEmpty(list)) {
                return this;
            }
            int size = list.size();
            for (int i9 = size - 1; i9 >= 0; i9--) {
                if (list.get(i9) == null) {
                    size--;
                } else {
                    this.interceptorList.addFirst(list.get(i9));
                }
            }
            if (this.atomicInteger == null) {
                this.atomicInteger = new AtomicInteger(0);
            }
            countFirstInterceptors(size);
            return this;
        }

        public Builder setFirstInterceptors(z... zVarArr) {
            setFirstInterceptorList(Arrays.asList(zVarArr));
            return this;
        }

        public Builder setHttpDnsConfig(HeyConfig.Builder builder) {
            this.heyConfig = builder;
            return this;
        }

        public Builder setInterceptorByIndex(int i9, z zVar) {
            if (Lists.isNullOrEmpty(this.interceptorList)) {
                return this;
            }
            this.interceptorList.add(i9, zVar);
            return this;
        }

        public Builder setInterceptorList(List<z> list) {
            if (Lists.isNullOrEmpty(list)) {
                return this;
            }
            this.interceptorList.addAll(list);
            return this;
        }

        public Builder setInterceptors(z... zVarArr) {
            setInterceptorList(Arrays.asList(zVarArr));
            return this;
        }

        public Builder setIsDebug(boolean z10) {
            this.isDebug = z10;
            return this;
        }

        public Builder setLastInterceptorList(List<z> list) {
            if (Lists.isNullOrEmpty(list)) {
                return this;
            }
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (list.get(i9) != null) {
                    this.interceptorList.addLast(list.get(i9));
                }
            }
            return this;
        }

        public Builder setLastInterceptors(z... zVarArr) {
            setLastInterceptorList(Arrays.asList(zVarArr));
            return this;
        }

        public Builder setNetConfig(INetConfigProvider iNetConfigProvider) {
            configProvider = new WeakReference<>(iNetConfigProvider);
            return this;
        }
    }

    public interface InterceptorInsertHelper {
        default List<z> insertBeforeEncrypt() {
            return new ArrayList();
        }

        default List<z> insertFirst() {
            return new ArrayList();
        }

        default List<z> insertLast() {
            return new ArrayList();
        }
    }

    public NetworkModule(Builder builder) {
        this.mIsDebug = builder.isDebug;
        this.mBaseUrl = builder.baseUrl;
        this.mInterceptorList = builder.interceptorList;
        this.mConfig = builder.heyConfig;
        this.mBizHeaderManager = builder.bizHeaderManager;
        this.mInteger = builder.atomicInteger;
        this.eventListener = builder.eventListener;
        this.eventListenerFactory = builder.eventListenerFactory;
        this.mInsertHelpers = builder.insertHelpers;
    }

    private void callInsertFirst() {
        Iterator<InterceptorInsertHelper> it = this.mInsertHelpers.iterator();
        while (it.hasNext()) {
            List<z> listInsertFirst = it.next().insertFirst();
            this.mInterceptorList.addAll(this.mInteger.getAndAdd(listInsertFirst.size()), listInsertFirst);
        }
    }

    private void callInsertLast() {
        Iterator<InterceptorInsertHelper> it = this.mInsertHelpers.iterator();
        while (it.hasNext()) {
            List<z> listInsertLast = it.next().insertLast();
            this.mInterceptorList.addAll(this.mInteger.getAndAdd(listInsertLast.size()), listInsertLast);
        }
    }

    private void callInsertMiddle() {
        Iterator<InterceptorInsertHelper> it = this.mInsertHelpers.iterator();
        while (it.hasNext()) {
            List<z> listInsertBeforeEncrypt = it.next().insertBeforeEncrypt();
            this.mInterceptorList.addAll(this.mInteger.getAndAdd(listInsertBeforeEncrypt.size()), listInsertBeforeEncrypt);
        }
    }

    private void collectInterceptors(OkHttpClient.Builder builder) {
        if (Lists.isNullOrEmpty(this.mInterceptorList)) {
            return;
        }
        Iterator<z> it = this.mInterceptorList.iterator();
        while (it.hasNext()) {
            builder.addInterceptor(it.next());
        }
    }

    private HeaderInterceptor getHeaderInterceptor() {
        IBizHeaderManager uCDefaultBizHeader = this.mBizHeaderManager;
        if (uCDefaultBizHeader == null) {
            uCDefaultBizHeader = new UCDefaultBizHeader();
        }
        return new HeaderInterceptor(BaseApp.mContext, uCDefaultBizHeader);
    }

    private b provideGson() {
        return new c().a();
    }

    private m0 provideNormalRetrofitBuilder(b bVar) {
        m0 m0Var = new m0();
        WeakReference<INetConfigProvider> weakReference = this.mConfigProvider;
        if (weakReference != null && weakReference.get() != null) {
            INetConfigProvider iNetConfigProvider = this.mConfigProvider.get();
            if (iNetConfigProvider.getConvertFactory() != null) {
                m0Var.a(iNetConfigProvider.getConvertFactory());
            }
        }
        if (bVar == null) {
            throw new NullPointerException("gson == null");
        }
        m0Var.a(new a(bVar));
        LiveDataCallAdapterFactory liveDataCallAdapterFactoryCreate = LiveDataCallAdapterFactory.create();
        ArrayList arrayList = m0Var.f12884e;
        Objects.requireNonNull(liveDataCallAdapterFactoryCreate, "factory == null");
        arrayList.add(liveDataCallAdapterFactoryCreate);
        m0Var.b(this.mBaseUrl);
        return m0Var;
    }

    private z provideSecurityRequestInterceptor() {
        return new SecurityRequestInterceptor(this.mBizHeaderManager);
    }

    private void setDefaultInterceptors() {
        if (this.mInteger == null) {
            this.mInteger = new AtomicInteger(0);
        }
        callInsertFirst();
        this.mInterceptorList.add(this.mInteger.getAndIncrement(), getHeaderInterceptor());
        callInsertMiddle();
        this.mInterceptorList.add(this.mInteger.getAndIncrement(), provideSecurityRequestInterceptor());
        callInsertLast();
    }

    private void setEventListener(OkHttpClient.Builder builder) {
        r rVar = this.eventListener;
        if (rVar != null) {
            builder.eventListener(rVar);
        }
        q qVar = this.eventListenerFactory;
        if (qVar != null) {
            builder.eventListenerFactory(qVar);
        }
    }

    private void setOkHttpClientConfig(OkHttpClient.Builder builder) {
        WeakReference<INetConfigProvider> weakReference = this.mConfigProvider;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        INetConfigProvider iNetConfigProvider = this.mConfigProvider.get();
        HeyConfig.Builder builder2 = this.mConfig;
        if (builder2 != null) {
            builder.config(builder2.build(BaseApp.mContext));
        }
        if (!this.mIsDebug || iNetConfigProvider.isEncryption()) {
            return;
        }
        SSLSocketFactory sSLSocketFactory = iNetConfigProvider.getSSLSocketFactory();
        X509TrustManager trustManager = iNetConfigProvider.getTrustManager();
        HostnameVerifier hostnameVerifier = iNetConfigProvider.getHostnameVerifier();
        if (sSLSocketFactory == null || trustManager == null || hostnameVerifier == null) {
            return;
        }
        builder.sslSocketFactory(sSLSocketFactory, trustManager);
        builder.hostnameVerifier(hostnameVerifier).sslSocketFactory(sSLSocketFactory, trustManager);
    }

    public OkHttpClient provideNormalOkHttpClient() {
        if (this.mOkHttpClient == null) {
            OkHttpClient.Builder builderProvidesOkHttpBuilder = providesOkHttpBuilder();
            setOkHttpClientConfig(builderProvidesOkHttpBuilder);
            setDefaultInterceptors();
            collectInterceptors(builderProvidesOkHttpBuilder);
            setEventListener(builderProvidesOkHttpBuilder);
            this.mOkHttpClient = builderProvidesOkHttpBuilder.build();
        }
        return this.mOkHttpClient;
    }

    public n0 provideNormalRetrofit() {
        if (this.mRetrofit == null) {
            m0 m0VarProvideNormalRetrofitBuilder = provideNormalRetrofitBuilder(provideGson());
            OkHttpClient okHttpClientProvideNormalOkHttpClient = provideNormalOkHttpClient();
            m0VarProvideNormalRetrofitBuilder.getClass();
            Objects.requireNonNull(okHttpClientProvideNormalOkHttpClient, "client == null");
            m0VarProvideNormalRetrofitBuilder.f12883b = okHttpClientProvideNormalOkHttpClient;
            this.mRetrofit = m0VarProvideNormalRetrofitBuilder.c();
        }
        return this.mRetrofit;
    }

    public OkHttpClient.Builder providesOkHttpBuilder() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(5L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit);
        return builder;
    }
}
