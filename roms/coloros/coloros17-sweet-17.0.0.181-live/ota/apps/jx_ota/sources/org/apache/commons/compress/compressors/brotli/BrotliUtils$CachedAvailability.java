package org.apache.commons.compress.compressors.brotli;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class BrotliUtils$CachedAvailability {
    public static final BrotliUtils$CachedAvailability CACHED_AVAILABLE;
    public static final BrotliUtils$CachedAvailability CACHED_UNAVAILABLE;
    public static final BrotliUtils$CachedAvailability DONT_CACHE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ BrotliUtils$CachedAvailability[] f12307a;

    static {
        BrotliUtils$CachedAvailability brotliUtils$CachedAvailability = new BrotliUtils$CachedAvailability("DONT_CACHE", 0);
        DONT_CACHE = brotliUtils$CachedAvailability;
        BrotliUtils$CachedAvailability brotliUtils$CachedAvailability2 = new BrotliUtils$CachedAvailability("CACHED_AVAILABLE", 1);
        CACHED_AVAILABLE = brotliUtils$CachedAvailability2;
        BrotliUtils$CachedAvailability brotliUtils$CachedAvailability3 = new BrotliUtils$CachedAvailability("CACHED_UNAVAILABLE", 2);
        CACHED_UNAVAILABLE = brotliUtils$CachedAvailability3;
        f12307a = new BrotliUtils$CachedAvailability[]{brotliUtils$CachedAvailability, brotliUtils$CachedAvailability2, brotliUtils$CachedAvailability3};
    }

    public static BrotliUtils$CachedAvailability valueOf(String str) {
        return (BrotliUtils$CachedAvailability) Enum.valueOf(BrotliUtils$CachedAvailability.class, str);
    }

    public static BrotliUtils$CachedAvailability[] values() {
        return (BrotliUtils$CachedAvailability[]) f12307a.clone();
    }
}
