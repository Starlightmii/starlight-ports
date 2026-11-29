package io.protostuff.runtime;

import io.protostuff.ProtobufException;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends n {
    @Override // io.protostuff.runtime.n
    public final Enum b(io.protostuff.b bVar) throws ProtobufException {
        bVar.a();
        return (Enum) this.f10102i.get(Integer.valueOf(bVar.p()));
    }
}
