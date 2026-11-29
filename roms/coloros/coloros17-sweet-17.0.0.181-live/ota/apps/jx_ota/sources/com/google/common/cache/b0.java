package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6054a;

    public b0(Object obj) {
        this.f6054a = obj;
    }

    @Override // com.google.common.cache.c0
    public final boolean a() {
        return true;
    }

    @Override // com.google.common.cache.c0
    public final r0 b() {
        return null;
    }

    @Override // com.google.common.cache.c0
    public final boolean c() {
        return false;
    }

    @Override // com.google.common.cache.c0
    public final Object d() {
        return this.f6054a;
    }

    @Override // com.google.common.cache.c0
    public final c0 e(ReferenceQueue referenceQueue, Object obj, r0 r0Var) {
        return this;
    }

    @Override // com.google.common.cache.c0
    public final void f(Object obj) {
    }

    @Override // com.google.common.cache.c0
    public int g() {
        return 1;
    }

    @Override // com.google.common.cache.c0
    public final Object get() {
        return this.f6054a;
    }
}
