package io.protostuff.runtime;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f10087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10088b;

    public l0(Map map) {
        this.f10087a = map;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f10088b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f10088b;
        this.f10088b = obj;
        return obj2;
    }
}
