package io.protostuff;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f10000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10001b;

    public k(Map map) {
        this.f10000a = map;
    }

    public final void a(Object obj, Object obj2) {
        if (obj == null) {
            this.f10001b = obj2;
        } else {
            this.f10000a.put(obj, obj2);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f10001b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f10001b;
        this.f10001b = obj;
        return obj2;
    }
}
