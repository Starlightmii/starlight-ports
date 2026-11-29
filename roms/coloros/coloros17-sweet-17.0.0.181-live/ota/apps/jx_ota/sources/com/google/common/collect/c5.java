package com.google.common.collect;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class c5 extends WeakReference implements g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6292a;

    public c5(ReferenceQueue referenceQueue, Object obj, int i9) {
        super(obj, referenceQueue);
        this.f6292a = i9;
    }

    @Override // com.google.common.collect.g5
    public final int getHash() {
        return this.f6292a;
    }

    @Override // com.google.common.collect.g5
    public final Object getKey() {
        return get();
    }

    public g5 getNext() {
        return null;
    }
}
