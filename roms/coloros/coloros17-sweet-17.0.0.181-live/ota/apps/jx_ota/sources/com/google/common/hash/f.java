package com.google.common.hash;

import java.util.function.BinaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        BloomFilter bloomFilter = (BloomFilter) obj;
        int i9 = BloomFilter.c;
        bloomFilter.putAll((BloomFilter) obj2);
        return bloomFilter;
    }
}
