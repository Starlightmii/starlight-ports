package com.google.common.cache;

import com.google.common.util.concurrent.AbstractFuture;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public final class u implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile c0 f6126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.util.concurrent.q0 f6127b;
    public final com.google.common.base.d0 c;

    public u() {
        this(m0.C);
    }

    @Override // com.google.common.cache.c0
    public final boolean a() {
        return this.f6126a.a();
    }

    @Override // com.google.common.cache.c0
    public final r0 b() {
        return null;
    }

    @Override // com.google.common.cache.c0
    public final boolean c() {
        return true;
    }

    @Override // com.google.common.cache.c0
    public final Object d() {
        return com.google.common.util.concurrent.w.c(this.f6127b);
    }

    @Override // com.google.common.cache.c0
    public final c0 e(ReferenceQueue referenceQueue, Object obj, r0 r0Var) {
        return this;
    }

    @Override // com.google.common.cache.c0
    public final void f(Object obj) {
        if (obj != null) {
            this.f6127b.set(obj);
        } else {
            this.f6126a = m0.C;
        }
    }

    @Override // com.google.common.cache.c0
    public final int g() {
        return this.f6126a.g();
    }

    @Override // com.google.common.cache.c0
    public final Object get() {
        return this.f6126a.get();
    }

    public final com.google.common.util.concurrent.d0 h(Object obj, i iVar) {
        AbstractFuture.e zVar;
        try {
            this.c.b();
            Object obj2 = this.f6126a.get();
            if (obj2 != null) {
                com.google.common.util.concurrent.d0 d0VarReload = iVar.reload(obj, obj2);
                return d0VarReload == null ? com.google.common.util.concurrent.a0.f6741b : com.google.common.util.concurrent.w.d(d0VarReload, new androidx.window.area.c(this, 5), com.google.common.util.concurrent.w.b());
            }
            Object objLoad = iVar.load(obj);
            if (this.f6127b.set(objLoad)) {
                return this.f6127b;
            }
            return objLoad == null ? com.google.common.util.concurrent.a0.f6741b : new com.google.common.util.concurrent.a0(objLoad);
        } catch (Throwable th) {
            if (this.f6127b.setException(th)) {
                zVar = this.f6127b;
            } else {
                zVar = new com.google.common.util.concurrent.z();
                zVar.setException(th);
            }
            if (th instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            return zVar;
        }
    }

    public u(c0 c0Var) {
        this.f6127b = new com.google.common.util.concurrent.q0();
        this.c = new com.google.common.base.d0();
        this.f6126a = c0Var;
    }
}
