package com.google.common.cache;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class CacheBuilder$NullListener implements s0 {
    public static final CacheBuilder$NullListener INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CacheBuilder$NullListener[] f6039a;

    static {
        CacheBuilder$NullListener cacheBuilder$NullListener = new CacheBuilder$NullListener("INSTANCE", 0);
        INSTANCE = cacheBuilder$NullListener;
        f6039a = new CacheBuilder$NullListener[]{cacheBuilder$NullListener};
    }

    public static CacheBuilder$NullListener valueOf(String str) {
        return (CacheBuilder$NullListener) Enum.valueOf(CacheBuilder$NullListener.class, str);
    }

    public static CacheBuilder$NullListener[] values() {
        return (CacheBuilder$NullListener[]) f6039a.clone();
    }

    @Override // com.google.common.cache.s0
    public void onRemoval(RemovalNotification<Object, Object> removalNotification) {
    }
}
