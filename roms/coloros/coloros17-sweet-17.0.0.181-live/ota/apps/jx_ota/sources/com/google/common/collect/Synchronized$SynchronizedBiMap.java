package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class Synchronized$SynchronizedBiMap<K, V> extends Synchronized$SynchronizedMap<K, V> implements v0 {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Set f6255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient v0 f6256b;

    @Override // com.google.common.collect.v0
    public V forcePut(K k3, V v5) {
        V v7;
        synchronized (this.mutex) {
            v7 = (V) delegate().forcePut(k3, v5);
        }
        return v7;
    }

    @Override // com.google.common.collect.v0
    public v0 inverse() {
        v0 v0Var;
        synchronized (this.mutex) {
            try {
                if (this.f6256b == null) {
                    this.f6256b = new Synchronized$SynchronizedBiMap(delegate().inverse(), this.mutex, this);
                }
                v0Var = this.f6256b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v0Var;
    }

    public Synchronized$SynchronizedBiMap(v0 v0Var, Object obj, v0 v0Var2) {
        super(v0Var, obj);
        this.f6256b = v0Var2;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMap, java.util.Map
    public Set<V> values() {
        Set<V> set;
        synchronized (this.mutex) {
            try {
                if (this.f6255a == null) {
                    this.f6255a = new Synchronized$SynchronizedSet(delegate().values(), this.mutex);
                }
                set = this.f6255a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedMap, com.google.common.collect.Synchronized$SynchronizedObject
    public v0 delegate() {
        return (v0) super.delegate();
    }
}
