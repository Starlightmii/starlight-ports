package org.apache.commons.compress.compressors.zstandard;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class ZstdUtils$CachedAvailability {
    public static final ZstdUtils$CachedAvailability CACHED_AVAILABLE;
    public static final ZstdUtils$CachedAvailability CACHED_UNAVAILABLE;
    public static final ZstdUtils$CachedAvailability DONT_CACHE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ZstdUtils$CachedAvailability[] f12318a;

    static {
        ZstdUtils$CachedAvailability zstdUtils$CachedAvailability = new ZstdUtils$CachedAvailability("DONT_CACHE", 0);
        DONT_CACHE = zstdUtils$CachedAvailability;
        ZstdUtils$CachedAvailability zstdUtils$CachedAvailability2 = new ZstdUtils$CachedAvailability("CACHED_AVAILABLE", 1);
        CACHED_AVAILABLE = zstdUtils$CachedAvailability2;
        ZstdUtils$CachedAvailability zstdUtils$CachedAvailability3 = new ZstdUtils$CachedAvailability("CACHED_UNAVAILABLE", 2);
        CACHED_UNAVAILABLE = zstdUtils$CachedAvailability3;
        f12318a = new ZstdUtils$CachedAvailability[]{zstdUtils$CachedAvailability, zstdUtils$CachedAvailability2, zstdUtils$CachedAvailability3};
    }

    public static ZstdUtils$CachedAvailability valueOf(String str) {
        return (ZstdUtils$CachedAvailability) Enum.valueOf(ZstdUtils$CachedAvailability.class, str);
    }

    public static ZstdUtils$CachedAvailability[] values() {
        return (ZstdUtils$CachedAvailability[]) f12318a.clone();
    }
}
