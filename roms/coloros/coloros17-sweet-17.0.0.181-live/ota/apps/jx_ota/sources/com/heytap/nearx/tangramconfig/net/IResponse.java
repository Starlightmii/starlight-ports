package com.heytap.nearx.tangramconfig.net;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.nearx.tangramconfig.BuildConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u0000 (2\u00020\u0001:\u0001(Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012\u0012\b\u0002\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\b\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u001e\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010'R\u001e\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010'R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$¨\u0006)"}, d2 = {"Lcom/heytap/nearx/tangramconfig/net/IResponse;", "", "", CommandMessage.CODE, "", Message.MESSAGE, "", "header", "Lkotlin/Function0;", "", "bodyFunction", "", "contentLengthFunction", "configs", "<init>", "(ILjava/lang/String;Ljava/util/Map;Lsf/a;Lsf/a;Ljava/util/Map;)V", "T", "key", Constants.MessagerConstants.CONFIG_KEY, "(Ljava/lang/String;)Ljava/lang/Object;", "", "isSuccess", "()Z", "isException", com.heytap.msp.okipc.Constants.BODY, "()[B", "contentLength", "()Ljava/lang/Long;", "I", "getCode", "()I", "setCode", "(I)V", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "Ljava/util/Map;", "getHeader", "()Ljava/util/Map;", "Lsf/a;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IResponse {
    public static final int RESPONSE_CODE_BIND = 904;
    public static final int RESPONSE_CODE_CONNECT = 901;
    public static final int RESPONSE_CODE_HTTP_RETRY = 930;
    public static final int RESPONSE_CODE_IO = 990;
    public static final int RESPONSE_CODE_MALFORMED_URL = 910;
    public static final int RESPONSE_CODE_NO_ROUTE_TO_HOST = 903;
    public static final int RESPONSE_CODE_PORT_UNREACHABLE = 906;
    public static final int RESPONSE_CODE_PROTOCOL = 911;
    public static final int RESPONSE_CODE_SOCKET = 931;
    public static final int RESPONSE_CODE_SOCKET_TIMEOUT = 902;
    public static final int RESPONSE_CODE_SSL = 924;
    public static final int RESPONSE_CODE_SSL_HAND_SHAKE = 920;
    public static final int RESPONSE_CODE_SSL_KEY = 921;
    public static final int RESPONSE_CODE_SSL_PEER_UNVERIFIED = 923;
    public static final int RESPONSE_CODE_SSL_PROTOCOL = 922;
    public static final int RESPONSE_CODE_UNKNOWN = 999;
    public static final int RESPONSE_CODE_UNKNOWN_HOST = 900;
    public static final int RESPONSE_CODE_UNKNOWN_SERVICE = 905;
    public static final int RESPONSE_CODE_URI_SYNTAX = 912;
    private final a bodyFunction;
    private int code;
    private final Map<String, Object> configs;
    private final a contentLengthFunction;
    private final Map<String, String> header;
    private final String message;

    public IResponse(int i9, String message, Map<String, String> header, a aVar, a aVar2, Map<String, Object> configs) {
        j.g(message, "message");
        j.g(header, "header");
        j.g(configs, "configs");
        this.code = i9;
        this.message = message;
        this.header = header;
        this.bodyFunction = aVar;
        this.contentLengthFunction = aVar2;
        this.configs = configs;
    }

    public final byte[] body() {
        a aVar = this.bodyFunction;
        if (aVar != null) {
            return (byte[]) aVar.mo43invoke();
        }
        return null;
    }

    public final <T> T config(String key) {
        j.g(key, "key");
        return (T) this.configs.get(key);
    }

    public final Long contentLength() {
        a aVar = this.contentLengthFunction;
        if (aVar != null) {
            return (Long) aVar.mo43invoke();
        }
        return null;
    }

    public final int getCode() {
        return this.code;
    }

    public final Map<String, String> getHeader() {
        return this.header;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean isException() {
        int i9 = this.code;
        if (i9 != 930 && i9 != 931 && i9 != 990 && i9 != 999) {
            switch (i9) {
                case RESPONSE_CODE_UNKNOWN_HOST /* 900 */:
                case RESPONSE_CODE_CONNECT /* 901 */:
                case RESPONSE_CODE_SOCKET_TIMEOUT /* 902 */:
                case RESPONSE_CODE_NO_ROUTE_TO_HOST /* 903 */:
                case RESPONSE_CODE_BIND /* 904 */:
                case RESPONSE_CODE_UNKNOWN_SERVICE /* 905 */:
                case RESPONSE_CODE_PORT_UNREACHABLE /* 906 */:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public final boolean isSuccess() {
        return this.code == 200;
    }

    public final void setCode(int i9) {
        this.code = i9;
    }

    public /* synthetic */ IResponse(int i9, String str, Map map, a aVar, a aVar2, Map map2, int i10, f fVar) {
        this(i9, str, (i10 & 4) != 0 ? new ConcurrentHashMap() : map, (i10 & 8) != 0 ? null : aVar, (i10 & 16) != 0 ? null : aVar2, (i10 & 32) != 0 ? new ConcurrentHashMap() : map2);
    }
}
