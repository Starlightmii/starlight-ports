package com.platform.account.net.trace;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class LogScope {
    public static final LogScope LOG_ALL;
    public static final LogScope LOG_CLEARTEXT_PART;
    public static final LogScope NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ LogScope[] f8409a;

    static {
        LogScope logScope = new LogScope("LOG_ALL", 0);
        LOG_ALL = logScope;
        LogScope logScope2 = new LogScope("LOG_CLEARTEXT_PART", 1);
        LOG_CLEARTEXT_PART = logScope2;
        LogScope logScope3 = new LogScope("NONE", 2);
        NONE = logScope3;
        f8409a = new LogScope[]{logScope, logScope2, logScope3};
    }

    public static LogScope valueOf(String str) {
        return (LogScope) Enum.valueOf(LogScope.class, str);
    }

    public static LogScope[] values() {
        return (LogScope[]) f8409a.clone();
    }
}
