package com.google.common.cache;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes.dex */
public class x extends SoftReference implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f6143a;

    public x(ReferenceQueue referenceQueue, Object obj, r0 r0Var) {
        super(obj, referenceQueue);
        this.f6143a = r0Var;
    }

    @Override // com.google.common.cache.c0
    public final boolean a() {
        return true;
    }

    @Override // com.google.common.cache.c0
    public final r0 b() {
        return this.f6143a;
    }

    @Override // com.google.common.cache.c0
    public final boolean c() {
        return false;
    }

    @Override // com.google.common.cache.c0
    public final Object d() {
        return get();
    }

    public c0 e(ReferenceQueue referenceQueue, Object obj, r0 r0Var) {
        return new x(referenceQueue, obj, r0Var);
    }

    @Override // com.google.common.cache.c0
    public final void f(Object obj) {
    }

    public int g() {
        return 1;
    }
}
