package com.google.common.cache;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends g0 {
    public volatile long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r0 f6060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r0 f6061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f6062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r0 f6063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r0 f6064i;

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final long getAccessTime() {
        return this.d;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final r0 getNextInAccessQueue() {
        return this.f6060e;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final r0 getNextInWriteQueue() {
        return this.f6063h;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final r0 getPreviousInAccessQueue() {
        return this.f6061f;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final r0 getPreviousInWriteQueue() {
        return this.f6064i;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final long getWriteTime() {
        return this.f6062g;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final void setAccessTime(long j2) {
        this.d = j2;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final void setNextInAccessQueue(r0 r0Var) {
        this.f6060e = r0Var;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final void setNextInWriteQueue(r0 r0Var) {
        this.f6063h = r0Var;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final void setPreviousInAccessQueue(r0 r0Var) {
        this.f6061f = r0Var;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final void setPreviousInWriteQueue(r0 r0Var) {
        this.f6064i = r0Var;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public final void setWriteTime(long j2) {
        this.f6062g = j2;
    }
}
