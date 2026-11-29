package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.i2;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends i2 implements c {
    @Override // com.google.common.cache.c
    public ConcurrentMap<Object, Object> asMap() {
        return delegate().asMap();
    }

    @Override // com.google.common.cache.c
    public void cleanUp() {
        delegate().cleanUp();
    }

    @Override // com.google.common.collect.i2
    public abstract c delegate();

    @Override // com.google.common.cache.c
    public Object get(Object obj, Callable<Object> callable) throws ExecutionException {
        return delegate().get(obj, callable);
    }

    @Override // com.google.common.cache.c
    public ImmutableMap<Object, Object> getAllPresent(Iterable<? extends Object> iterable) {
        return delegate().getAllPresent(iterable);
    }

    @Override // com.google.common.cache.c
    public Object getIfPresent(Object obj) {
        return delegate().getIfPresent(obj);
    }

    @Override // com.google.common.cache.c
    public void invalidate(Object obj) {
        delegate().invalidate(obj);
    }

    @Override // com.google.common.cache.c
    public void invalidateAll(Iterable<? extends Object> iterable) {
        delegate().invalidateAll(iterable);
    }

    @Override // com.google.common.cache.c
    public void put(Object obj, Object obj2) {
        delegate().put(obj, obj2);
    }

    @Override // com.google.common.cache.c
    public void putAll(Map<Object, Object> map) {
        delegate().putAll(map);
    }

    @Override // com.google.common.cache.c
    public long size() {
        return delegate().size();
    }

    @Override // com.google.common.cache.c
    public j stats() {
        return delegate().stats();
    }

    @Override // com.google.common.cache.c
    public void invalidateAll() {
        delegate().invalidateAll();
    }
}
