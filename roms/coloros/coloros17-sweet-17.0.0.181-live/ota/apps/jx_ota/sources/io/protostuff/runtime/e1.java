package io.protostuff.runtime;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class e1 extends c7.g {
    public static final te.a c = new te.a(17);

    @Override // c7.g
    public final Object k(Object obj) {
        try {
            return ((Field) this.f2749b).get(obj);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (IllegalArgumentException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // c7.g
    public final void p(Object obj, Object obj2) {
        try {
            ((Field) this.f2749b).set(obj, obj2);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (IllegalArgumentException e10) {
            throw new RuntimeException(e10);
        }
    }
}
