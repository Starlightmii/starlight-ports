package io.protostuff.runtime;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class d2 extends o {
    public final /* synthetic */ Field d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f10054e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(int i9, String str, io.protostuff.t tVar, Field field, n nVar, n0 n0Var) {
        super(i9, str, false, tVar);
        this.d = field;
        this.f10054e = nVar;
        field.setAccessible(true);
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        try {
            this.d.set(obj, this.f10054e.b(bVar));
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        try {
            Enum r6 = (Enum) this.d.get(obj);
            if (r6 != null) {
                this.f10054e.c(pVar, this.f10140a, this.c, r6);
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }
}
