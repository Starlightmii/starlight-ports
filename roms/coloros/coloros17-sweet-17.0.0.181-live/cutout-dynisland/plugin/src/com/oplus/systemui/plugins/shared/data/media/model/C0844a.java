package com.oplus.systemui.plugins.shared.data.media.model;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.data.media.model.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0844a {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public C0844a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0844a)) {
            return false;
        }
        C0844a c0844a = (C0844a) obj;
        return this.a == c0844a.a && this.b == c0844a.b && this.c == c0844a.c && this.d == c0844a.d && this.e == c0844a.e && this.f == c0844a.f && this.g == c0844a.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + com.heytap.log.a.c(this.f, com.heytap.log.a.c(this.e, com.heytap.log.a.c(this.d, com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtColors(primary80=");
        sb.append(this.a);
        sb.append(", primary60=");
        sb.append(this.b);
        sb.append(", primary5=");
        sb.append(this.c);
        sb.append(", tertiary5=");
        sb.append(this.d);
        sb.append(", primary2=");
        sb.append(this.e);
        sb.append(", secondary60=");
        sb.append(this.f);
        sb.append(", secondary5=");
        return com.heytap.log.a.i(sb, this.g, ")");
    }
}
