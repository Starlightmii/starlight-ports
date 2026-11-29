package io.protostuff.runtime;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class z3 extends o {
    public final /* synthetic */ long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(int i9, String str, io.protostuff.t tVar, long j2) {
        super(i9, str, false, tVar);
        this.d = j2;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        Unsafe unsafe = s4.f10180a;
        throw null;
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        if (s4.f10180a.getObject(obj, this.d) != null) {
            throw null;
        }
    }
}
