package org.apache.commons.compress.compressors.lzma;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class LZMAUtils$CachedAvailability {
    public static final LZMAUtils$CachedAvailability CACHED_AVAILABLE;
    public static final LZMAUtils$CachedAvailability CACHED_UNAVAILABLE;
    public static final LZMAUtils$CachedAvailability DONT_CACHE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ LZMAUtils$CachedAvailability[] f12313a;

    static {
        LZMAUtils$CachedAvailability lZMAUtils$CachedAvailability = new LZMAUtils$CachedAvailability("DONT_CACHE", 0);
        DONT_CACHE = lZMAUtils$CachedAvailability;
        LZMAUtils$CachedAvailability lZMAUtils$CachedAvailability2 = new LZMAUtils$CachedAvailability("CACHED_AVAILABLE", 1);
        CACHED_AVAILABLE = lZMAUtils$CachedAvailability2;
        LZMAUtils$CachedAvailability lZMAUtils$CachedAvailability3 = new LZMAUtils$CachedAvailability("CACHED_UNAVAILABLE", 2);
        CACHED_UNAVAILABLE = lZMAUtils$CachedAvailability3;
        f12313a = new LZMAUtils$CachedAvailability[]{lZMAUtils$CachedAvailability, lZMAUtils$CachedAvailability2, lZMAUtils$CachedAvailability3};
    }

    public static LZMAUtils$CachedAvailability valueOf(String str) {
        return (LZMAUtils$CachedAvailability) Enum.valueOf(LZMAUtils$CachedAvailability.class, str);
    }

    public static LZMAUtils$CachedAvailability[] values() {
        return (LZMAUtils$CachedAvailability[]) f12313a.clone();
    }
}
