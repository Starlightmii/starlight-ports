package io.protostuff.runtime;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class t4 extends c7.g {
    public static final i6.e d = new i6.e(18);
    public final long c;

    public t4(Field field) {
        super(field, 4);
        this.c = s4.f10180a.objectFieldOffset(field);
    }

    @Override // c7.g
    public final Object k(Object obj) {
        return s4.f10180a.getObject(obj, this.c);
    }

    @Override // c7.g
    public final void p(Object obj, Object obj2) {
        s4.f10180a.putObject(obj, this.c, obj2);
    }
}
