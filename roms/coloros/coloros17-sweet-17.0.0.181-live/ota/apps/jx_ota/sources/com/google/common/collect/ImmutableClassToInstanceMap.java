package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ImmutableClassToInstanceMap<B> extends e2 implements Map, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ImmutableClassToInstanceMap f6195a = new ImmutableClassToInstanceMap(ImmutableMap.of());
    private final ImmutableMap<Class<? extends B>, B> delegate;

    public static <B> v2 builder() {
        v2 v2Var = new v2();
        ImmutableMap.builder();
        return v2Var;
    }

    public static <B, S extends B> ImmutableClassToInstanceMap<B> copyOf(Map<? extends Class<? extends S>, ? extends S> map) {
        if (map instanceof ImmutableClassToInstanceMap) {
            return (ImmutableClassToInstanceMap) map;
        }
        e3 e3VarBuilder = ImmutableMap.builder();
        for (Map.Entry<? extends Class<? extends S>, ? extends S> entry : map.entrySet()) {
            Class<? extends S> key = entry.getKey();
            S value = entry.getValue();
            Map map2 = com.google.common.primitives.i.f6682a;
            key.getClass();
            Class<? extends S> cls = (Class) com.google.common.primitives.i.f6682a.get(key);
            if (cls == null) {
                cls = key;
            }
            e3VarBuilder.g(key, cls.cast(value));
        }
        ImmutableMap immutableMapD = e3VarBuilder.d();
        return immutableMapD.isEmpty() ? of() : new ImmutableClassToInstanceMap<>(immutableMapD);
    }

    public static <B> ImmutableClassToInstanceMap<B> of() {
        return f6195a;
    }

    public <T extends B> T getInstance(Class<T> cls) {
        ImmutableMap<Class<? extends B>, B> immutableMap = this.delegate;
        cls.getClass();
        return immutableMap.get(cls);
    }

    @Deprecated
    public <T extends B> T putInstance(Class<T> cls, T t4) {
        throw new UnsupportedOperationException();
    }

    public Object readResolve() {
        return isEmpty() ? of() : this;
    }

    public ImmutableClassToInstanceMap(ImmutableMap immutableMap) {
        this.delegate = immutableMap;
    }

    public static <B, T extends B> ImmutableClassToInstanceMap<B> of(Class<T> cls, T t4) {
        return new ImmutableClassToInstanceMap<>(ImmutableMap.of(cls, t4));
    }

    @Override // com.google.common.collect.i2
    public Map<Class<? extends B>, B> delegate() {
        return this.delegate;
    }
}
