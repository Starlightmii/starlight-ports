package com.oplus.systemui.plugins.r8;

import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.jk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0295jk implements Map.Entry {
    public final Object b;
    public final Object c;
    public C0295jk d;
    public C0295jk e;

    public C0295jk(Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0295jk)) {
            return false;
        }
        C0295jk c0295jk = (C0295jk) obj;
        return this.b.equals(c0295jk.b) && this.c.equals(c0295jk.c);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.c.hashCode() ^ this.b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.b + "=" + this.c;
    }
}
