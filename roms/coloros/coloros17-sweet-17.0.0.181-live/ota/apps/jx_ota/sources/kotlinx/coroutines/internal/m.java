package kotlinx.coroutines.internal;

import kotlinx.coroutines.c0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.h0;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends kotlinx.coroutines.u implements d0 {
    public final /* synthetic */ d0 c;
    public final kotlinx.coroutines.u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11178e;

    /* JADX WARN: Multi-variable type inference failed */
    public m(kotlinx.coroutines.u uVar, String str) {
        d0 d0Var = uVar instanceof d0 ? (d0) uVar : null;
        this.c = d0Var == null ? c0.f11003a : d0Var;
        this.d = uVar;
        this.f11178e = str;
    }

    @Override // kotlinx.coroutines.d0
    public final h0 e(long j2, Runnable runnable, kotlin.coroutines.i iVar) {
        return this.c.e(j2, runnable, iVar);
    }

    @Override // kotlinx.coroutines.d0
    public final void f(long j2, kotlinx.coroutines.i iVar) {
        this.c.f(j2, iVar);
    }

    @Override // kotlinx.coroutines.u
    public final void g(kotlin.coroutines.i iVar, Runnable runnable) {
        this.d.g(iVar, runnable);
    }

    @Override // kotlinx.coroutines.u
    public final void j(kotlin.coroutines.i iVar, Runnable runnable) {
        this.d.j(iVar, runnable);
    }

    @Override // kotlinx.coroutines.u
    public final boolean k(kotlin.coroutines.i iVar) {
        return this.d.k(iVar);
    }

    @Override // kotlinx.coroutines.u
    public final String toString() {
        return this.f11178e;
    }
}
