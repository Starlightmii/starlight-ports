package org.apache.commons.compress.compressors.xz;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class XZUtils$CachedAvailability {
    public static final XZUtils$CachedAvailability CACHED_AVAILABLE;
    public static final XZUtils$CachedAvailability CACHED_UNAVAILABLE;
    public static final XZUtils$CachedAvailability DONT_CACHE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ XZUtils$CachedAvailability[] f12317a;

    static {
        XZUtils$CachedAvailability xZUtils$CachedAvailability = new XZUtils$CachedAvailability("DONT_CACHE", 0);
        DONT_CACHE = xZUtils$CachedAvailability;
        XZUtils$CachedAvailability xZUtils$CachedAvailability2 = new XZUtils$CachedAvailability("CACHED_AVAILABLE", 1);
        CACHED_AVAILABLE = xZUtils$CachedAvailability2;
        XZUtils$CachedAvailability xZUtils$CachedAvailability3 = new XZUtils$CachedAvailability("CACHED_UNAVAILABLE", 2);
        CACHED_UNAVAILABLE = xZUtils$CachedAvailability3;
        f12317a = new XZUtils$CachedAvailability[]{xZUtils$CachedAvailability, xZUtils$CachedAvailability2, xZUtils$CachedAvailability3};
    }

    public static XZUtils$CachedAvailability valueOf(String str) {
        return (XZUtils$CachedAvailability) Enum.valueOf(XZUtils$CachedAvailability.class, str);
    }

    public static XZUtils$CachedAvailability[] values() {
        return (XZUtils$CachedAvailability[]) f12317a.clone();
    }
}
