package com.oplus.drs.core.upload.upload;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class EnvErrorType {
    public static final EnvErrorType CONNECTION;
    public static final EnvErrorType DNS_TRANSIENT;
    public static final EnvErrorType DOMAIN;
    public static final EnvErrorType NETWORK;
    public static final EnvErrorType TIMEOUT;
    public static final EnvErrorType UNKNOWN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnvErrorType[] f7615a;

    static {
        EnvErrorType envErrorType = new EnvErrorType("TIMEOUT", 0);
        TIMEOUT = envErrorType;
        EnvErrorType envErrorType2 = new EnvErrorType("CONNECTION", 1);
        CONNECTION = envErrorType2;
        EnvErrorType envErrorType3 = new EnvErrorType("DNS_TRANSIENT", 2);
        DNS_TRANSIENT = envErrorType3;
        EnvErrorType envErrorType4 = new EnvErrorType("DOMAIN", 3);
        DOMAIN = envErrorType4;
        EnvErrorType envErrorType5 = new EnvErrorType("NETWORK", 4);
        NETWORK = envErrorType5;
        EnvErrorType envErrorType6 = new EnvErrorType("UNKNOWN", 5);
        UNKNOWN = envErrorType6;
        f7615a = new EnvErrorType[]{envErrorType, envErrorType2, envErrorType3, envErrorType4, envErrorType5, envErrorType6};
    }

    public static EnvErrorType fromException(Throwable th) {
        EnvErrorType envErrorTypeFromException;
        if (th == null) {
            return UNKNOWN;
        }
        if (th instanceof SocketTimeoutException) {
            return TIMEOUT;
        }
        if (th instanceof UnknownHostException) {
            return re.c.J(th) ? DNS_TRANSIENT : DOMAIN;
        }
        if (!(th instanceof IOException)) {
            Throwable cause = th.getCause();
            return (cause == null || cause == th) ? UNKNOWN : fromException(cause);
        }
        String message = th.getMessage();
        if (message != null) {
            if (message.contains("Connection reset") || message.contains("ECONNRESET") || message.contains("Broken pipe") || message.contains("EPIPE")) {
                return CONNECTION;
            }
            if (message.contains("Connection refused") || message.contains("ECONNREFUSED")) {
                return CONNECTION;
            }
            if (message.contains("CertPathValidator") || message.contains("certificate") || message.contains("Certificate") || message.contains("trust anchor") || message.contains("verify") || message.contains("expired")) {
                return DOMAIN;
            }
            if (message.contains("Network is unreachable") || message.contains("ENETUNREACH") || message.contains("No route to host")) {
                return NETWORK;
            }
        }
        Throwable cause2 = th.getCause();
        return (cause2 == null || cause2 == th || (envErrorTypeFromException = fromException(cause2)) == UNKNOWN) ? CONNECTION : envErrorTypeFromException;
    }

    public static EnvErrorType fromHttpStatus(int i9) {
        return UNKNOWN;
    }

    public static EnvErrorType fromNetworkProcessCode(int i9) {
        return (i9 == 4 || i9 == 5) ? NETWORK : UNKNOWN;
    }

    public static EnvErrorType fromUploadCode(int i9) {
        if (i9 != 200 && i9 != 536) {
            return (i9 < 100 || i9 >= 600) ? fromNetworkProcessCode(i9) : UNKNOWN;
        }
        return UNKNOWN;
    }

    public static EnvErrorType valueOf(String str) {
        return (EnvErrorType) Enum.valueOf(EnvErrorType.class, str);
    }

    public static EnvErrorType[] values() {
        return (EnvErrorType[]) f7615a.clone();
    }

    public boolean supportsImmediateRetry() {
        return this == TIMEOUT || this == CONNECTION;
    }
}
