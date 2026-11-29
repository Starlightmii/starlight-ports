package com.google.common.collect;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface y4 extends t6 {
    @Override // com.google.common.collect.t6
    List get(Object obj);

    @Override // com.google.common.collect.t6
    List removeAll(Object obj);

    @Override // com.google.common.collect.t6
    List replaceValues(Object obj, Iterable iterable);
}
