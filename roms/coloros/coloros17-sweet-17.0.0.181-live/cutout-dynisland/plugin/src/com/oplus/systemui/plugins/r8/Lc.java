package com.oplus.systemui.plugins.r8;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes2.dex */
public final class Lc {
    public static final Lc e = new Lc(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public Lc(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static Lc a(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new Lc(i, i2, i3, i4);
    }

    public final Insets b() {
        return Kc.a(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Lc.class != obj.getClass()) {
            return false;
        }
        Lc lc = (Lc) obj;
        return this.d == lc.d && this.a == lc.a && this.c == lc.c && this.b == lc.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
