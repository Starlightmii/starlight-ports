package io.protostuff.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class c4 extends o {
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10051e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(int i9, String str, io.protostuff.t tVar, boolean z10, long j2) {
        super(i9, str, false, tVar);
        this.d = z10;
        this.f10051e = j2;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        boolean z10 = this.d;
        long j2 = this.f10051e;
        if (z10) {
            s4.f10180a.putShort(obj, j2, (short) bVar.r());
        } else {
            s4.f10180a.putObject(obj, j2, Short.valueOf((short) bVar.r()));
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        boolean z10 = this.d;
        long j2 = this.f10051e;
        int i9 = this.f10140a;
        if (z10) {
            pVar.k(i9, s4.f10180a.getShort(obj, j2));
            return;
        }
        Short sh = (Short) s4.f10180a.getObject(obj, j2);
        if (sh != null) {
            pVar.k(i9, sh.shortValue());
        }
    }
}
