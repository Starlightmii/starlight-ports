package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class MutableClassToInstanceMap<B> extends e2 implements Map, Serializable {
    private final Map<Class<? extends B>, B> delegate;

    public static final class SerializedForm<B> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Map<Class<? extends B>, B> backingMap;

        public SerializedForm(Map<Class<? extends B>, B> map) {
            this.backingMap = map;
        }

        public Object readResolve() {
            return MutableClassToInstanceMap.create(this.backingMap);
        }
    }

    public MutableClassToInstanceMap(Map map) {
        map.getClass();
        this.delegate = map;
    }

    public static Object access$000(Class cls, Object obj) {
        Map map = com.google.common.primitives.i.f6682a;
        cls.getClass();
        Class cls2 = (Class) com.google.common.primitives.i.f6682a.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.cast(obj);
    }

    public static Map.Entry access$100(Map.Entry entry) {
        return new d7(entry, 0);
    }

    public static <B> MutableClassToInstanceMap<B> create() {
        return new MutableClassToInstanceMap<>(new HashMap());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new SerializedForm(delegate());
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public Set<Map.Entry<Class<? extends B>, B>> entrySet() {
        return new d(this, 2);
    }

    public <T extends B> T getInstance(Class<T> cls) {
        Object obj = get(cls);
        Map map = com.google.common.primitives.i.f6682a;
        cls.getClass();
        Class<T> cls2 = (Class) com.google.common.primitives.i.f6682a.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.cast(obj);
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public void putAll(Map<? extends Class<? extends B>, ? extends B> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Class cls = (Class) entry.getKey();
            Object value = entry.getValue();
            Map map2 = com.google.common.primitives.i.f6682a;
            cls.getClass();
            Class cls2 = (Class) com.google.common.primitives.i.f6682a.get(cls);
            if (cls2 != null) {
                cls = cls2;
            }
            cls.cast(value);
        }
        super.putAll(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends B> T putInstance(Class<T> cls, T t4) {
        B bPut = put((Class<? extends T>) cls, t4);
        Map map = com.google.common.primitives.i.f6682a;
        cls.getClass();
        Class cls2 = (Class) com.google.common.primitives.i.f6682a.get(cls);
        Class cls3 = cls;
        if (cls2 != null) {
            cls3 = (Class<T>) cls2;
        }
        return (T) cls3.cast(bPut);
    }

    public static <B> MutableClassToInstanceMap<B> create(Map<Class<? extends B>, B> map) {
        return new MutableClassToInstanceMap<>(map);
    }

    @Override // com.google.common.collect.i2
    public Map<Class<? extends B>, B> delegate() {
        return this.delegate;
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public B put(Class<? extends B> cls, B b4) {
        Map map = com.google.common.primitives.i.f6682a;
        cls.getClass();
        Class<? extends B> cls2 = (Class) com.google.common.primitives.i.f6682a.get(cls);
        if (cls2 == null) {
            cls2 = cls;
        }
        cls2.cast(b4);
        return (B) super.put((Object) cls, (Object) b4);
    }
}
