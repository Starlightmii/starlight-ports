package com.google.common.cache;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class CacheBuilder$OneWeigher implements v0 {
    public static final CacheBuilder$OneWeigher INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CacheBuilder$OneWeigher[] f6040a;

    static {
        CacheBuilder$OneWeigher cacheBuilder$OneWeigher = new CacheBuilder$OneWeigher("INSTANCE", 0);
        INSTANCE = cacheBuilder$OneWeigher;
        f6040a = new CacheBuilder$OneWeigher[]{cacheBuilder$OneWeigher};
    }

    public static CacheBuilder$OneWeigher valueOf(String str) {
        return (CacheBuilder$OneWeigher) Enum.valueOf(CacheBuilder$OneWeigher.class, str);
    }

    public static CacheBuilder$OneWeigher[] values() {
        return (CacheBuilder$OneWeigher[]) f6040a.clone();
    }

    @Override // com.google.common.cache.v0
    public int weigh(Object obj, Object obj2) {
        return 1;
    }
}
