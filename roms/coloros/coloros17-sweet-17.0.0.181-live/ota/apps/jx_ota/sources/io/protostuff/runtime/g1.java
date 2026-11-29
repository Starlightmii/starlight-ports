package io.protostuff.runtime;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g1 extends o implements s0 {
    public final Object d;

    public g1(Class cls, int i9, String str, boolean z10, io.protostuff.t tVar, r0 r0Var, n0 n0Var) {
        super(i9, str, z10, tVar);
        this.d = r0Var.newSchema(cls, n0Var, this);
    }

    public abstract void d(io.protostuff.b bVar, Collection collection);

    public abstract void e(io.protostuff.b bVar, io.protostuff.q qVar, Object obj);

    public io.protostuff.q f() {
        return ((g) this.d).a();
    }

    public abstract Object g(io.protostuff.b bVar, io.protostuff.k kVar);

    public abstract void h(io.protostuff.p pVar, Object obj);

    public abstract void i(io.protostuff.b bVar, io.protostuff.k kVar, Object obj);

    public abstract void j(io.protostuff.p pVar, Object obj);

    public abstract void k(io.protostuff.p pVar, Object obj);

    public g1(g gVar, int i9, String str, boolean z10, io.protostuff.t tVar) {
        super(i9, str, z10, tVar);
        this.d = gVar;
    }

    public g1(int i9, String str, io.protostuff.t tVar, io.protostuff.e eVar) {
        super(i9, str, false, tVar);
        this.d = new f1(this, eVar);
    }

    public g1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar) {
        super(i9, str, false, tVar);
        this.d = new q1(this, lVar);
    }

    public g1(int i9, String str, boolean z10, io.protostuff.t tVar, n0 n0Var) {
        super(i9, str, z10, tVar);
        this.d = new l1(this, n0Var);
    }
}
