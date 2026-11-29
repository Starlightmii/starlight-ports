package com.google.common.hash;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
final class LongAddables$PureJavaLongAddable extends AtomicLong implements s {
    private LongAddables$PureJavaLongAddable() {
    }

    @Override // com.google.common.hash.s
    public void add(long j2) {
        getAndAdd(j2);
    }

    @Override // com.google.common.hash.s
    public void increment() {
        getAndIncrement();
    }

    @Override // com.google.common.hash.s
    public long sum() {
        return get();
    }

    public /* synthetic */ LongAddables$PureJavaLongAddable(t tVar) {
        this();
    }
}
