package a0;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f9e = new f(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12c;
    public final int d;

    public f(int i7, int i10, int i11, int i12) {
        this.f10a = i7;
        this.f11b = i10;
        this.f12c = i11;
        this.d = i12;
    }

    public static f a(int i7, int i10, int i11, int i12) {
        return (i7 == 0 && i10 == 0 && i11 == 0 && i12 == 0) ? f9e : new f(i7, i10, i11, i12);
    }

    public final Insets b() {
        return e.a(this.f10a, this.f11b, this.f12c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.d == fVar.d && this.f10a == fVar.f10a && this.f12c == fVar.f12c && this.f11b == fVar.f11b;
    }

    public final int hashCode() {
        return (((((this.f10a * 31) + this.f11b) * 31) + this.f12c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.f10a + ", top=" + this.f11b + ", right=" + this.f12c + ", bottom=" + this.d + '}';
    }
}
