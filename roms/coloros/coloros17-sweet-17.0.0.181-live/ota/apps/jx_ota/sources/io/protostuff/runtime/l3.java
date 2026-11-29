package io.protostuff.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class l3 extends o {
    public final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f10089e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(int i9, String str, io.protostuff.t tVar, long j2, n nVar, n0 n0Var) {
        super(i9, str, false, tVar);
        this.d = j2;
        this.f10089e = nVar;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        s4.f10180a.putObject(obj, this.d, this.f10089e.b(bVar));
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        Enum r6 = (Enum) s4.f10180a.getObject(obj, this.d);
        if (r6 != null) {
            this.f10089e.c(pVar, this.f10140a, this.c, r6);
        }
    }
}
