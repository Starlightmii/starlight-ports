package io.protostuff.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class h3 extends o {
    public final /* synthetic */ long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(int i9, String str, io.protostuff.t tVar, long j2) {
        super(i9, str, false, tVar);
        this.d = j2;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        s4.f10180a.putObject(obj, this.d, bVar.g());
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        io.protostuff.c cVar = (io.protostuff.c) s4.f10180a.getObject(obj, this.d);
        if (cVar != null) {
            pVar.c(this.f10140a, cVar, false);
        }
    }
}
