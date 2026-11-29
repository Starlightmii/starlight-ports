package io.protostuff.runtime;

import io.protostuff.ProtobufException;

/* JADX INFO: loaded from: classes2.dex */
public final class m4 extends o {
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10093e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(int i9, String str, io.protostuff.t tVar, boolean z10, long j2) {
        super(i9, str, false, tVar);
        this.d = z10;
        this.f10093e = j2;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) throws ProtobufException {
        if (this.d) {
            s4.f10180a.putDouble(obj, this.f10093e, bVar.h());
        } else {
            s4.f10180a.putObject(obj, this.f10093e, new Double(bVar.h()));
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        boolean z10 = this.d;
        long j2 = this.f10093e;
        int i9 = this.f10140a;
        if (z10) {
            pVar.d(i9, s4.f10180a.getDouble(obj, j2));
            return;
        }
        Double d = (Double) s4.f10180a.getObject(obj, j2);
        if (d != null) {
            pVar.d(i9, d.doubleValue());
        }
    }
}
