package com.google.common.collect;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes.dex */
public final class v1 extends f {
    public int c = -1;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DenseImmutableTable.ImmutableArrayMap f6508e;

    public v1(DenseImmutableTable.ImmutableArrayMap immutableArrayMap) {
        this.f6508e = immutableArrayMap;
        this.d = immutableArrayMap.keyToIndex().size();
    }

    @Override // com.google.common.collect.f
    public final Object a() {
        int i9 = this.c;
        while (true) {
            this.c = i9 + 1;
            int i10 = this.c;
            if (i10 >= this.d) {
                this.f6332a = AbstractIterator$State.DONE;
                return null;
            }
            DenseImmutableTable.ImmutableArrayMap immutableArrayMap = this.f6508e;
            Object value = immutableArrayMap.getValue(i10);
            if (value != null) {
                return new AbstractMap.SimpleImmutableEntry(immutableArrayMap.getKey(this.c), value);
            }
            i9 = this.c;
        }
    }
}
