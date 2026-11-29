package com.google.common.cache;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
final class LongAddables$PureJavaLongAddable extends AtomicLong implements n0 {
    private LongAddables$PureJavaLongAddable() {
    }

    @Override // com.google.common.cache.n0
    public void add(long j2) {
        getAndAdd(j2);
    }

    @Override // com.google.common.cache.n0
    public void increment() {
        getAndIncrement();
    }

    @Override // com.google.common.cache.n0
    public long sum() {
        return get();
    }

    public /* synthetic */ LongAddables$PureJavaLongAddable(o0 o0Var) {
        this();
    }
}
