package com.oplus.systemui.plugins.r8;

import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ze, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0736ze implements Map.Entry {
    public C0736ze b;
    public C0736ze c;
    public C0736ze d;
    public C0736ze e;
    public C0736ze f;
    public final Object g;
    public final boolean h;
    public Object i;
    public int j;

    public C0736ze(boolean z) {
        this.g = null;
        this.h = z;
        this.f = this;
        this.e = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.g;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.i;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.g;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.g;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.i;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.h) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.i;
        this.i = obj;
        return obj2;
    }

    public final String toString() {
        return this.g + "=" + this.i;
    }

    public C0736ze(boolean z, C0736ze c0736ze, Object obj, C0736ze c0736ze2, C0736ze c0736ze3) {
        this.b = c0736ze;
        this.g = obj;
        this.h = z;
        this.j = 1;
        this.e = c0736ze2;
        this.f = c0736ze3;
        c0736ze3.e = this;
        c0736ze2.f = this;
    }
}
