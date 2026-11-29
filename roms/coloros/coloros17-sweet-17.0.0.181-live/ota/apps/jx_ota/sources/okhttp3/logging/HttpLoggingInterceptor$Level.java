package okhttp3.logging;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"okhttp3/logging/HttpLoggingInterceptor$Level", "", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "NONE", "BASIC", "HEADERS", "BODY", "okhttp-logging-interceptor"}, k = 1, mv = {1, 4, 0})
public final class HttpLoggingInterceptor$Level {
    public static final HttpLoggingInterceptor$Level BASIC;
    public static final HttpLoggingInterceptor$Level BODY;
    public static final HttpLoggingInterceptor$Level HEADERS;
    public static final HttpLoggingInterceptor$Level NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ HttpLoggingInterceptor$Level[] f12231a;

    static {
        HttpLoggingInterceptor$Level httpLoggingInterceptor$Level = new HttpLoggingInterceptor$Level("NONE", 0);
        NONE = httpLoggingInterceptor$Level;
        HttpLoggingInterceptor$Level httpLoggingInterceptor$Level2 = new HttpLoggingInterceptor$Level("BASIC", 1);
        BASIC = httpLoggingInterceptor$Level2;
        HttpLoggingInterceptor$Level httpLoggingInterceptor$Level3 = new HttpLoggingInterceptor$Level("HEADERS", 2);
        HEADERS = httpLoggingInterceptor$Level3;
        HttpLoggingInterceptor$Level httpLoggingInterceptor$Level4 = new HttpLoggingInterceptor$Level("BODY", 3);
        BODY = httpLoggingInterceptor$Level4;
        f12231a = new HttpLoggingInterceptor$Level[]{httpLoggingInterceptor$Level, httpLoggingInterceptor$Level2, httpLoggingInterceptor$Level3, httpLoggingInterceptor$Level4};
    }

    public static HttpLoggingInterceptor$Level valueOf(String str) {
        return (HttpLoggingInterceptor$Level) Enum.valueOf(HttpLoggingInterceptor$Level.class, str);
    }

    public static HttpLoggingInterceptor$Level[] values() {
        return (HttpLoggingInterceptor$Level[]) f12231a.clone();
    }
}
