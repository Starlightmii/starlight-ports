package com.google.common.collect;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface v0 extends Map {
    Object forcePut(Object obj, Object obj2);

    v0 inverse();

    @Override // java.util.Map, com.google.common.collect.v0
    Set values();
}
