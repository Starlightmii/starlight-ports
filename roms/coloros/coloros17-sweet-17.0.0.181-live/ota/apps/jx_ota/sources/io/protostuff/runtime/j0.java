package io.protostuff.runtime;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class j0 extends d1 {
    @Override // io.protostuff.runtime.t0
    public final void e(Object obj, Object obj2) {
        if (io.protostuff.k.class == obj2.getClass()) {
            ((io.protostuff.k) obj2).f10001b = obj;
        } else {
            ((Collection) obj2).add(obj);
        }
    }
}
