package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public final class u5 extends v5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v5 f6505b;

    public u5(ReferenceQueue referenceQueue, Object obj, int i9, v5 v5Var) {
        super(referenceQueue, obj, i9);
        this.f6505b = v5Var;
    }

    @Override // com.google.common.collect.c5, com.google.common.collect.g5
    public final g5 getNext() {
        return this.f6505b;
    }

    @Override // com.google.common.collect.v5, com.google.common.collect.g5
    public final Object getValue() {
        return MapMaker$Dummy.VALUE;
    }
}
