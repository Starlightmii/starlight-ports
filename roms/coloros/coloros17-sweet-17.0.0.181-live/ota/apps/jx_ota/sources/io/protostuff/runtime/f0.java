package io.protostuff.runtime;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends d {
    @Override // io.protostuff.runtime.c, io.protostuff.runtime.t0
    public final void e(Object obj, Object obj2) {
        if (io.protostuff.k.class == obj2.getClass()) {
            ((io.protostuff.k) obj2).f10001b = obj;
        } else {
            ((Collection) obj2).add(obj);
        }
    }
}
