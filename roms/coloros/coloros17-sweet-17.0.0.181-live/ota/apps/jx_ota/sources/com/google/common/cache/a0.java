package com.google.common.cache;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6053b;
    public final r0 c;
    public volatile c0 d = m0.C;

    public a0(Object obj, int i9, r0 r0Var) {
        this.f6052a = obj;
        this.f6053b = i9;
        this.c = r0Var;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final int getHash() {
        return this.f6053b;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final Object getKey() {
        return this.f6052a;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final r0 getNext() {
        return this.c;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final c0 getValueReference() {
        return this.d;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public final void setValueReference(c0 c0Var) {
        this.d = c0Var;
    }
}
