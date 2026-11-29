package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public abstract class b5 implements g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6284b;

    public b5(Object obj, int i9) {
        this.f6283a = obj;
        this.f6284b = i9;
    }

    @Override // com.google.common.collect.g5
    public final int getHash() {
        return this.f6284b;
    }

    @Override // com.google.common.collect.g5
    public final Object getKey() {
        return this.f6283a;
    }

    @Override // com.google.common.collect.g5
    public g5 getNext() {
        return null;
    }
}
