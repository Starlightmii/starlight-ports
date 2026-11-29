package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6091b;

    public k0(int i9, r0 r0Var, Object obj, ReferenceQueue referenceQueue) {
        super(referenceQueue, obj, r0Var);
        this.f6091b = i9;
    }

    @Override // com.google.common.cache.h0, com.google.common.cache.c0
    public final c0 e(ReferenceQueue referenceQueue, Object obj, r0 r0Var) {
        return new k0(this.f6091b, r0Var, obj, referenceQueue);
    }

    @Override // com.google.common.cache.h0, com.google.common.cache.c0
    public final int g() {
        return this.f6091b;
    }
}
