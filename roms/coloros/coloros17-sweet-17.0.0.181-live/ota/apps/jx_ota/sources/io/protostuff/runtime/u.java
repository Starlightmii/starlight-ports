package io.protostuff.runtime;

import io.protostuff.ProtostuffException;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends e {
    @Override // io.protostuff.runtime.c, io.protostuff.runtime.t0
    public final void e(Object obj, Object obj2) {
        if (io.protostuff.k.class == obj2.getClass()) {
            ((io.protostuff.k) obj2).f10001b = obj;
        } else {
            ((Collection) obj2).add(obj);
        }
    }

    @Override // io.protostuff.runtime.e, io.protostuff.q
    public final void f(io.protostuff.p pVar, Object obj) throws IOException {
        k(pVar, obj, obj.getClass().getComponentType().isPrimitive());
    }

    @Override // io.protostuff.runtime.e, io.protostuff.runtime.c
    public final Object g(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        if (1 != bVar.i()) {
            throw new ProtostuffException("Corrupt input.");
        }
        int iL = bVar.l();
        return iL >= 0 ? i(bVar, iL) : h(bVar, (-iL) - 1);
    }

    @Override // io.protostuff.runtime.e
    public final void j(io.protostuff.p pVar, int i9, boolean z10) {
        if (z10) {
            pVar.g(1, i9);
        } else {
            pVar.g(1, -(i9 + 1));
        }
    }
}
