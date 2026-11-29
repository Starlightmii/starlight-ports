package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface s7 extends t6 {
    @Override // com.google.common.collect.t6
    Set entries();

    @Override // com.google.common.collect.t6
    Set get(Object obj);

    @Override // com.google.common.collect.t6
    Set removeAll(Object obj);

    @Override // com.google.common.collect.t6
    Set replaceValues(Object obj, Iterable iterable);
}
