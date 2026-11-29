package io.protostuff.runtime;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class n3 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10139e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(g gVar, int i9, String str, io.protostuff.t tVar, long j2, Field field) {
        super(gVar, i9, str, false, tVar);
        this.f10139e = j2;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        Unsafe unsafe = s4.f10180a;
        long j2 = this.f10139e;
        unsafe.putObject(obj, j2, bVar.c(unsafe.getObject(obj, j2), f()));
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        Object object = s4.f10180a.getObject(obj, this.f10139e);
        if (object != null) {
            pVar.i(this.f10140a, object, f());
        }
    }
}
