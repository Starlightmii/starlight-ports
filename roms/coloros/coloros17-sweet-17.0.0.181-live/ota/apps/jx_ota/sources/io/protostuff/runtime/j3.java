package io.protostuff.runtime;

import io.protostuff.ProtobufException;

/* JADX INFO: loaded from: classes2.dex */
public final class j3 extends o {
    public final /* synthetic */ long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(int i9, String str, io.protostuff.t tVar, long j2) {
        super(i9, str, false, tVar);
        this.d = j2;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) throws ProtobufException {
        s4.f10180a.putObject(obj, this.d, bVar.f());
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        byte[] bArr = (byte[]) s4.f10180a.getObject(obj, this.d);
        if (bArr != null) {
            pVar.b(this.f10140a, bArr);
        }
    }
}
