package com.google.common.cache;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class g0 extends WeakReference implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r0 f6081b;
    public volatile c0 c;

    public g0(int i9, r0 r0Var, Object obj, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        this.c = m0.C;
        this.f6080a = i9;
        this.f6081b = r0Var;
    }

    public long getAccessTime() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.r0
    public final int getHash() {
        return this.f6080a;
    }

    @Override // com.google.common.cache.r0
    public final Object getKey() {
        return get();
    }

    @Override // com.google.common.cache.r0
    public final r0 getNext() {
        return this.f6081b;
    }

    public r0 getNextInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    public r0 getNextInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    public r0 getPreviousInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    public r0 getPreviousInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.r0
    public final c0 getValueReference() {
        return this.c;
    }

    public long getWriteTime() {
        throw new UnsupportedOperationException();
    }

    public void setAccessTime(long j2) {
        throw new UnsupportedOperationException();
    }

    public void setNextInAccessQueue(r0 r0Var) {
        throw new UnsupportedOperationException();
    }

    public void setNextInWriteQueue(r0 r0Var) {
        throw new UnsupportedOperationException();
    }

    public void setPreviousInAccessQueue(r0 r0Var) {
        throw new UnsupportedOperationException();
    }

    public void setPreviousInWriteQueue(r0 r0Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.r0
    public final void setValueReference(c0 c0Var) {
        this.c = c0Var;
    }

    public void setWriteTime(long j2) {
        throw new UnsupportedOperationException();
    }
}
