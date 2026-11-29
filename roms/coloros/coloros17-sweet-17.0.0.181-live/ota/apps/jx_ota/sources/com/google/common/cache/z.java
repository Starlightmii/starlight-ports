package com.google.common.cache;

/* JADX INFO: loaded from: classes.dex */
public final class z extends a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f6148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r0 f6149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r0 f6150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile long f6151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r0 f6152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public r0 f6153j;

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final long getAccessTime() {
        return this.f6148e;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final r0 getNextInAccessQueue() {
        return this.f6149f;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final r0 getNextInWriteQueue() {
        return this.f6152i;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final r0 getPreviousInAccessQueue() {
        return this.f6150g;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final r0 getPreviousInWriteQueue() {
        return this.f6153j;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final long getWriteTime() {
        return this.f6151h;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final void setAccessTime(long j2) {
        this.f6148e = j2;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final void setNextInAccessQueue(r0 r0Var) {
        this.f6149f = r0Var;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final void setNextInWriteQueue(r0 r0Var) {
        this.f6152i = r0Var;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final void setPreviousInAccessQueue(r0 r0Var) {
        this.f6150g = r0Var;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final void setPreviousInWriteQueue(r0 r0Var) {
        this.f6153j = r0Var;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final void setWriteTime(long j2) {
        this.f6151h = j2;
    }
}
