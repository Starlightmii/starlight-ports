package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public class b6 extends c5 implements c6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile d6 f6285b;

    public b6(ReferenceQueue referenceQueue, Object obj, int i9) {
        super(referenceQueue, obj, i9);
        this.f6285b = MapMakerInternalMap.unsetWeakValueReference();
    }

    @Override // com.google.common.collect.g5
    public final Object getValue() {
        return this.f6285b.get();
    }

    @Override // com.google.common.collect.c6
    public final d6 getValueReference() {
        return this.f6285b;
    }
}
