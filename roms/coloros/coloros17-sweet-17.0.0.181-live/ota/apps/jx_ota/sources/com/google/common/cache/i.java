package com.google.common.cache;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static <K, V> i asyncReloading(i iVar, Executor executor) {
        iVar.getClass();
        executor.getClass();
        return new h(iVar, executor);
    }

    public static <K, V> i from(com.google.common.base.o oVar) {
        return new CacheLoader$FunctionToCacheLoader(oVar);
    }

    public abstract Object load(Object obj);

    public Map<Object, Object> loadAll(Iterable<Object> iterable) throws Exception {
        throw new UnsupportedOperationException() { // from class: com.google.common.cache.CacheLoader$UnsupportedLoadingOperationException
        };
    }

    public com.google.common.util.concurrent.d0 reload(Object obj, Object obj2) throws Exception {
        obj.getClass();
        obj2.getClass();
        Object objLoad = load(obj);
        return objLoad == null ? com.google.common.util.concurrent.a0.f6741b : new com.google.common.util.concurrent.a0(objLoad);
    }

    public static <V> i from(com.google.common.base.e0 e0Var) {
        return new CacheLoader$SupplierToCacheLoader(e0Var);
    }
}
