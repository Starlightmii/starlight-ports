package com.heytap.nearx.tangramconfig.net;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0010\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014BK\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\u0010\bJ\u0019\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/heytap/nearx/tangramconfig/net/IRequest;", "", "url", "", "header", "", "params", "configs", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getConfigs", "()Ljava/util/Map;", "getHeader", "getParams", "getUrl", "()Ljava/lang/String;", Constants.MessagerConstants.CONFIG_KEY, "T", "key", "(Ljava/lang/String;)Ljava/lang/Object;", "Builder", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IRequest {
    public static final String CONNECT_TIME_OUT = "OKHTTP_CONNECT_TIME_OUT";
    public static final String READ_TIME_OUT = "OKHTTP_READ_TIME_OUT";
    public static final String WRITE_TIME_OUT = "OKHTTP_WRITE_TIME_OUT";
    private final Map<String, Object> configs;
    private final Map<String, String> header;
    private final Map<String, String> params;
    private final String url;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0011J$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/heytap/nearx/tangramconfig/net/IRequest$Builder;", "", "()V", "configs", "", "", "header", "getHeader", "()Ljava/util/Map;", "params", "url", "addConfig", "key", "value", "addHeader", "addParams", "build", "Lcom/heytap/nearx/tangramconfig/net/IRequest;", "setTimeOut", "connectTime", "", "readTimeout", "writeTimeOut", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private String url;
        private final Map<String, String> header = new ConcurrentHashMap();
        private final Map<String, String> params = new ConcurrentHashMap();
        private final Map<String, Object> configs = new ConcurrentHashMap();

        public static /* synthetic */ Builder setTimeOut$default(Builder builder, int i9, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i9 = 0;
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = 0;
            }
            return builder.setTimeOut(i9, i10, i11);
        }

        public final Builder addConfig(String key, String value) {
            j.g(key, "key");
            j.g(value, "value");
            this.configs.put(key, value);
            return this;
        }

        public final Builder addHeader(String key, String value) {
            j.g(key, "key");
            j.g(value, "value");
            this.header.put(key, value);
            return this;
        }

        public final Builder addParams(String key, String value) {
            j.g(key, "key");
            j.g(value, "value");
            this.params.put(key, value);
            return this;
        }

        public final IRequest build() {
            String str = this.url;
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("make sure you have correct url ..., current is null");
            }
            String str2 = this.url;
            if (str2 == null) {
                str2 = "";
            }
            return new IRequest(str2, this.header, this.params, this.configs, null);
        }

        public final Map<String, String> getHeader() {
            return this.header;
        }

        public final Builder setTimeOut(int connectTime, int readTimeout, int writeTimeOut) {
            if (connectTime > 0) {
                this.configs.put(IRequest.CONNECT_TIME_OUT, Integer.valueOf(connectTime));
            }
            if (readTimeout > 0) {
                this.configs.put(IRequest.READ_TIME_OUT, Integer.valueOf(readTimeout));
            }
            if (writeTimeOut > 0) {
                this.configs.put(IRequest.WRITE_TIME_OUT, Integer.valueOf(writeTimeOut));
            }
            return this;
        }

        public final Builder url(String url) {
            j.g(url, "url");
            this.url = url;
            return this;
        }
    }

    public /* synthetic */ IRequest(String str, Map map, Map map2, Map map3, f fVar) {
        this(str, map, map2, map3);
    }

    public final <T> T config(String key) {
        j.g(key, "key");
        Map<String, Object> map = this.configs;
        if (map != null) {
            return (T) map.get(key);
        }
        return null;
    }

    public final Map<String, Object> getConfigs() {
        return this.configs;
    }

    public final Map<String, String> getHeader() {
        return this.header;
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public final String getUrl() {
        return this.url;
    }

    private IRequest(String str, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3) {
        this.url = str;
        this.header = map;
        this.params = map2;
        this.configs = map3;
    }
}
