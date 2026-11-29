package com.google.common.cache;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class h0 extends WeakReference implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f6084a;

    public h0(ReferenceQueue referenceQueue, Object obj, r0 r0Var) {
        super(obj, referenceQueue);
        this.f6084a = r0Var;
    }

    @Override // com.google.common.cache.c0
    public final boolean a() {
        return true;
    }

    @Override // com.google.common.cache.c0
    public final r0 b() {
        return this.f6084a;
    }

    @Override // com.google.common.cache.c0
    public final boolean c() {
        return false;
    }

    @Override // com.google.common.cache.c0
    public final Object d() {
        return get();
    }

    @Override // com.google.common.cache.c0
    public c0 e(ReferenceQueue referenceQueue, Object obj, r0 r0Var) {
        return new h0(referenceQueue, obj, r0Var);
    }

    @Override // com.google.common.cache.c0
    public final void f(Object obj) {
    }

    @Override // com.google.common.cache.c0
    public int g() {
        return 1;
    }
}
