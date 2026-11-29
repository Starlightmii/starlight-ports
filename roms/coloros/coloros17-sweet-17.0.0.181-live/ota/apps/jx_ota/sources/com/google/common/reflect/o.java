package com.google.common.reflect;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.a3;

/* JADX INFO: loaded from: classes.dex */
public final class o extends q {
    public final q c;

    public o(q qVar) {
        this.c = qVar;
    }

    @Override // com.google.common.reflect.q
    public final ImmutableList b(ImmutableCollection immutableCollection) {
        a3 a3VarBuilder = ImmutableList.builder();
        for (Object obj : immutableCollection) {
            if (!this.c.d(obj).isInterface()) {
                a3VarBuilder.d(obj);
            }
        }
        return super.b(a3VarBuilder.b());
    }

    @Override // com.google.common.reflect.q
    public final Iterable c(Object obj) {
        return ImmutableSet.of();
    }

    @Override // com.google.common.reflect.q
    public final Class d(Object obj) {
        return this.c.d(obj);
    }

    @Override // com.google.common.reflect.q
    public final Object e(Object obj) {
        return this.c.e(obj);
    }
}
