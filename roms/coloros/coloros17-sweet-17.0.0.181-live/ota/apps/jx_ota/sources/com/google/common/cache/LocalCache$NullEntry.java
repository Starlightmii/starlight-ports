package com.google.common.cache;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class LocalCache$NullEntry implements r0 {
    public static final LocalCache$NullEntry INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ LocalCache$NullEntry[] f6042a;

    static {
        LocalCache$NullEntry localCache$NullEntry = new LocalCache$NullEntry("INSTANCE", 0);
        INSTANCE = localCache$NullEntry;
        f6042a = new LocalCache$NullEntry[]{localCache$NullEntry};
    }

    public static LocalCache$NullEntry valueOf(String str) {
        return (LocalCache$NullEntry) Enum.valueOf(LocalCache$NullEntry.class, str);
    }

    public static LocalCache$NullEntry[] values() {
        return (LocalCache$NullEntry[]) f6042a.clone();
    }

    @Override // com.google.common.cache.r0
    public long getAccessTime() {
        return 0L;
    }

    @Override // com.google.common.cache.r0
    public int getHash() {
        return 0;
    }

    @Override // com.google.common.cache.r0
    public Object getKey() {
        return null;
    }

    @Override // com.google.common.cache.r0
    public r0 getNext() {
        return null;
    }

    @Override // com.google.common.cache.r0
    public r0 getNextInAccessQueue() {
        return this;
    }

    @Override // com.google.common.cache.r0
    public r0 getNextInWriteQueue() {
        return this;
    }

    @Override // com.google.common.cache.r0
    public r0 getPreviousInAccessQueue() {
        return this;
    }

    @Override // com.google.common.cache.r0
    public r0 getPreviousInWriteQueue() {
        return this;
    }

    @Override // com.google.common.cache.r0
    public c0 getValueReference() {
        return null;
    }

    @Override // com.google.common.cache.r0
    public long getWriteTime() {
        return 0L;
    }

    @Override // com.google.common.cache.r0
    public void setAccessTime(long j2) {
    }

    @Override // com.google.common.cache.r0
    public void setNextInAccessQueue(r0 r0Var) {
    }

    @Override // com.google.common.cache.r0
    public void setNextInWriteQueue(r0 r0Var) {
    }

    @Override // com.google.common.cache.r0
    public void setPreviousInAccessQueue(r0 r0Var) {
    }

    @Override // com.google.common.cache.r0
    public void setPreviousInWriteQueue(r0 r0Var) {
    }

    @Override // com.google.common.cache.r0
    public void setValueReference(c0 c0Var) {
    }

    @Override // com.google.common.cache.r0
    public void setWriteTime(long j2) {
    }
}
