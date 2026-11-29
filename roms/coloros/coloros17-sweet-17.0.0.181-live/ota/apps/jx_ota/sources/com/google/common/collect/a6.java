package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public final class a6 extends b6 {
    public final b6 c;

    public a6(ReferenceQueue referenceQueue, Object obj, int i9, b6 b6Var) {
        super(referenceQueue, obj, i9);
        this.c = b6Var;
    }

    @Override // com.google.common.collect.c5, com.google.common.collect.g5
    public final g5 getNext() {
        return this.c;
    }
}
