package io.protostuff.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class k4 extends o {
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(int i9, String str, io.protostuff.t tVar, boolean z10, long j2) {
        super(i9, str, false, tVar);
        this.d = z10;
        this.f10086e = j2;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        boolean z10 = this.d;
        long j2 = this.f10086e;
        if (z10) {
            s4.f10180a.putFloat(obj, j2, bVar.k());
        } else {
            s4.f10180a.putObject(obj, j2, new Float(bVar.k()));
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        boolean z10 = this.d;
        long j2 = this.f10086e;
        int i9 = this.f10140a;
        if (z10) {
            pVar.f(s4.f10180a.getFloat(obj, j2), i9);
            return;
        }
        Float f3 = (Float) s4.f10180a.getObject(obj, j2);
        if (f3 != null) {
            pVar.f(f3.floatValue(), i9);
        }
    }
}
