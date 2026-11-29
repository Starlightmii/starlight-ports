package com.google.common.cache;

import com.google.common.collect.ImmutableMap;

/* JADX INFO: loaded from: classes.dex */
public interface l extends c, com.google.common.base.o {
    @Override // com.google.common.base.o
    Object apply(Object obj);

    Object get(Object obj);

    ImmutableMap getAll(Iterable iterable);

    Object getUnchecked(Object obj);

    void refresh(Object obj);
}
