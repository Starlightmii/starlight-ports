package io.protostuff.runtime;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class f2 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Field f10062e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(g gVar, int i9, String str, io.protostuff.t tVar, Field field) {
        super(gVar, i9, str, false, tVar);
        this.f10062e = field;
        field.setAccessible(true);
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        try {
            Field field = this.f10062e;
            field.set(obj, bVar.c(field.get(obj), ((g) this.d).a()));
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        try {
            Object obj2 = this.f10062e.get(obj);
            if (obj2 != null) {
                pVar.i(this.f10140a, obj2, ((g) this.d).a());
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }
}
