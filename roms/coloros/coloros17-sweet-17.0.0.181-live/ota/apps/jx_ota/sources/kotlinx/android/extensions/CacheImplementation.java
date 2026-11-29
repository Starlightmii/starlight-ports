package kotlinx.android.extensions;

import kotlin.Metadata;
import kotlin.enums.b;
import wf.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/android/extensions/CacheImplementation;", "", "Companion", "wf/a", "SPARSE_ARRAY", "HASH_MAP", "NO_CACHE", "kotlin-android-extensions-runtime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CacheImplementation {
    public static final a Companion;
    public static final CacheImplementation HASH_MAP;
    public static final CacheImplementation NO_CACHE;
    public static final CacheImplementation SPARSE_ARRAY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CacheImplementation f10982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ CacheImplementation[] f10983b;
    public static final /* synthetic */ kotlin.enums.a c;

    static {
        CacheImplementation cacheImplementation = new CacheImplementation("SPARSE_ARRAY", 0);
        SPARSE_ARRAY = cacheImplementation;
        CacheImplementation cacheImplementation2 = new CacheImplementation("HASH_MAP", 1);
        HASH_MAP = cacheImplementation2;
        CacheImplementation cacheImplementation3 = new CacheImplementation("NO_CACHE", 2);
        NO_CACHE = cacheImplementation3;
        CacheImplementation[] cacheImplementationArr = {cacheImplementation, cacheImplementation2, cacheImplementation3};
        f10983b = cacheImplementationArr;
        c = b.a(cacheImplementationArr);
        Companion = new a();
        f10982a = cacheImplementation2;
    }

    public static kotlin.enums.a getEntries() {
        return c;
    }

    public static CacheImplementation valueOf(String str) {
        return (CacheImplementation) Enum.valueOf(CacheImplementation.class, str);
    }

    public static CacheImplementation[] values() {
        return (CacheImplementation[]) f10983b.clone();
    }
}
