package com.oplus.anim.parser.moshi;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f7347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f7348b;
    public g c;
    public g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f7349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f7350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f7352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7353i;

    public g() {
        this.f7350f = null;
        this.f7351g = -1;
        this.f7349e = this;
        this.d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.f7350f;
        if (obj2 == null) {
            if (entry.getKey() != null) {
                return false;
            }
        } else if (!obj2.equals(entry.getKey())) {
            return false;
        }
        Object obj3 = this.f7352h;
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
        return this.f7350f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f7352h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f7350f;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f7352h;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f7352h;
        this.f7352h = obj;
        return obj2;
    }

    public final String toString() {
        return this.f7350f + "=" + this.f7352h;
    }

    public g(g gVar, Object obj, int i9, g gVar2, g gVar3) {
        this.f7347a = gVar;
        this.f7350f = obj;
        this.f7351g = i9;
        this.f7353i = 1;
        this.d = gVar2;
        this.f7349e = gVar3;
        gVar3.d = this;
        gVar2.f7349e = this;
    }
}
