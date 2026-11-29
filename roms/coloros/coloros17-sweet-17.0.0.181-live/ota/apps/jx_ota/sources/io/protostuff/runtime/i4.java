package io.protostuff.runtime;

import io.protostuff.ProtobufException;

/* JADX INFO: loaded from: classes2.dex */
public final class i4 extends o {
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(int i9, String str, io.protostuff.t tVar, boolean z10, long j2) {
        super(i9, str, false, tVar);
        this.d = z10;
        this.f10082e = j2;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) throws ProtobufException {
        if (this.d) {
            s4.f10180a.putLong(obj, this.f10082e, bVar.m());
        } else {
            s4.f10180a.putObject(obj, this.f10082e, Long.valueOf(bVar.m()));
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        boolean z10 = this.d;
        long j2 = this.f10082e;
        int i9 = this.f10140a;
        if (z10) {
            pVar.h(i9, s4.f10180a.getLong(obj, j2));
            return;
        }
        Long l4 = (Long) s4.f10180a.getObject(obj, j2);
        if (l4 != null) {
            pVar.h(i9, l4.longValue());
        }
    }
}
