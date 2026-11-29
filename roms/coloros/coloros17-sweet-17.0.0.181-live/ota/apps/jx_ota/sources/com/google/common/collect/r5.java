package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public class r5 extends b5 implements c6 {
    public volatile d6 c;

    public r5(Object obj, int i9) {
        super(obj, i9);
        this.c = MapMakerInternalMap.unsetWeakValueReference();
    }

    @Override // com.google.common.collect.g5
    public final Object getValue() {
        return this.c.get();
    }

    @Override // com.google.common.collect.c6
    public final d6 getValueReference() {
        return this.c;
    }
}
