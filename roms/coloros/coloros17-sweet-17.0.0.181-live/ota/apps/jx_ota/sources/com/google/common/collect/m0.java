package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 implements n8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Set f6422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Collection f6423b;

    public abstract Iterator cellIterator();

    public Set<m8> createCellSet() {
        return new j1(this, 2);
    }

    public Collection<Object> createValues() {
        return new k1(this, 2);
    }

    @Override // com.google.common.collect.n8
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n8) {
            return cellSet().equals(((n8) obj).cellSet());
        }
        return false;
    }

    @Override // com.google.common.collect.n8
    public int hashCode() {
        return cellSet().hashCode();
    }

    @Override // com.google.common.collect.n8
    public void putAll(n8 n8Var) {
        for (m8 m8Var : n8Var.cellSet()) {
            put(m8Var.getRowKey(), m8Var.getColumnKey(), m8Var.getValue());
        }
    }

    public String toString() {
        return rowMap().toString();
    }

    public Iterator<Object> valuesIterator() {
        return new l0(cellSet().iterator(), 0);
    }
}
