package io.protostuff.runtime;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class o4 extends o {
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10144e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(int i9, String str, io.protostuff.t tVar, boolean z10, long j2) {
        super(i9, str, false, tVar);
        this.d = z10;
        this.f10144e = j2;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        boolean z10 = this.d;
        long j2 = this.f10144e;
        if (z10) {
            s4.f10180a.putBoolean(obj, j2, bVar.e());
        } else {
            s4.f10180a.putObject(obj, j2, bVar.e() ? Boolean.TRUE : Boolean.FALSE);
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) throws IOException {
        boolean z10 = this.d;
        long j2 = this.f10144e;
        int i9 = this.f10140a;
        if (z10) {
            pVar.a(i9, s4.f10180a.getBoolean(obj, j2));
            return;
        }
        Boolean bool = (Boolean) s4.f10180a.getObject(obj, j2);
        if (bool != null) {
            pVar.a(i9, bool.booleanValue());
        }
    }
}
