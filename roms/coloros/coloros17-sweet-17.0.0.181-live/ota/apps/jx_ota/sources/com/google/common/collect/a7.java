package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface a7 extends Collection {
    int add(Object obj, int i9);

    int count(Object obj);

    Set elementSet();

    Set entrySet();

    @Override // com.google.common.collect.a7
    boolean equals(Object obj);

    @Override // com.google.common.collect.a7
    int hashCode();

    int remove(Object obj, int i9);

    int setCount(Object obj, int i9);

    boolean setCount(Object obj, int i9, int i10);
}
