package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public abstract class n2 extends i2 implements n8 {
    @Override // com.google.common.collect.n8
    public boolean contains(Object obj, Object obj2) {
        return delegate().contains(obj, obj2);
    }

    @Override // com.google.common.collect.n8
    public boolean containsColumn(Object obj) {
        return delegate().containsColumn(obj);
    }

    @Override // com.google.common.collect.n8
    public boolean containsRow(Object obj) {
        return delegate().containsRow(obj);
    }

    @Override // com.google.common.collect.n8
    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.i2
    public abstract n8 delegate();

    @Override // com.google.common.collect.n8
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // com.google.common.collect.n8
    public Object get(Object obj, Object obj2) {
        return delegate().get(obj, obj2);
    }

    @Override // com.google.common.collect.n8
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.n8
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    @Override // com.google.common.collect.n8
    public int size() {
        return delegate().size();
    }
}
