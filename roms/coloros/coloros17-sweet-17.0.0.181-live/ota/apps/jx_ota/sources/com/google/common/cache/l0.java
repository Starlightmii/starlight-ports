package com.google.common.cache;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6093b;
    public final /* synthetic */ m0 c;

    public l0(m0 m0Var, Object obj, Object obj2) {
        this.c = m0Var;
        this.f6092a = obj;
        this.f6093b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f6092a.equals(entry.getKey()) && this.f6093b.equals(entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f6092a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6093b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f6093b.hashCode() ^ this.f6092a.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object objPut = this.c.put(this.f6092a, obj);
        this.f6093b = obj;
        return objPut;
    }

    public final String toString() {
        return this.f6092a + "=" + this.f6093b;
    }
}
