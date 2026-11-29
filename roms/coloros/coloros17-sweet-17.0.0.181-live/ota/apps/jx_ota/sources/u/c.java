package u;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f13207e = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13209b;
    public final int c;
    public final int d;

    public c(int i9, int i10, int i11, int i12) {
        this.f13208a = i9;
        this.f13209b = i10;
        this.c = i11;
        this.d = i12;
    }

    public static c a(int i9, int i10, int i11, int i12) {
        return (i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) ? f13207e : new c(i9, i10, i11, i12);
    }

    public final Insets b() {
        return b.a(this.f13208a, this.f13209b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.d == cVar.d && this.f13208a == cVar.f13208a && this.c == cVar.c && this.f13209b == cVar.f13209b;
    }

    public final int hashCode() {
        return (((((this.f13208a * 31) + this.f13209b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f13208a);
        sb2.append(", top=");
        sb2.append(this.f13209b);
        sb2.append(", right=");
        sb2.append(this.c);
        sb2.append(", bottom=");
        return dc.a.g(sb2, this.d, '}');
    }
}
