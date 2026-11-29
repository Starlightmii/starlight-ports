package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public abstract class g2 extends i2 implements t6 {
    @Override // com.google.common.collect.t6
    public boolean containsEntry(Object obj, Object obj2) {
        return delegate().containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.t6
    public boolean containsKey(Object obj) {
        return delegate().containsKey(obj);
    }

    @Override // com.google.common.collect.t6
    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.i2
    public abstract t6 delegate();

    @Override // com.google.common.collect.t6
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // com.google.common.collect.t6
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.t6
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    @Override // com.google.common.collect.t6
    public int size() {
        return delegate().size();
    }
}
