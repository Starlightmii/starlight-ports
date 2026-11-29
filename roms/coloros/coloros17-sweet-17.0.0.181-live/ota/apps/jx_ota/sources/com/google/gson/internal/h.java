package com.google.gson.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f7072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f7073b;
    public h c;
    public h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f7074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f7075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f7077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7078i;

    public h(boolean z10) {
        this.f7075f = null;
        this.f7076g = z10;
        this.f7074e = this;
        this.d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.f7075f;
        if (obj2 == null) {
            if (entry.getKey() != null) {
                return false;
            }
        } else if (!obj2.equals(entry.getKey())) {
            return false;
        }
        Object obj3 = this.f7077h;
        if (obj3 == null) {
            if (entry.getValue() != null) {
                return false;
            }
        } else if (!obj3.equals(entry.getValue())) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f7075f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f7077h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f7075f;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f7077h;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f7076g) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.f7077h;
        this.f7077h = obj;
        return obj2;
    }

    public final String toString() {
        return this.f7075f + "=" + this.f7077h;
    }

    public h(boolean z10, h hVar, Object obj, h hVar2, h hVar3) {
        this.f7072a = hVar;
        this.f7075f = obj;
        this.f7076g = z10;
        this.f7078i = 1;
        this.d = hVar2;
        this.f7074e = hVar3;
        hVar3.d = this;
        hVar2.f7074e = this;
    }
}
