package h8;

import c8.t;

/* JADX INFO: loaded from: classes.dex */
public final class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9557b;
    public final g8.a c;
    public final boolean d;

    public n(String str, int i9, g8.a aVar, boolean z10) {
        this.f9556a = str;
        this.f9557b = i9;
        this.c = aVar;
        this.d = z10;
    }

    @Override // h8.b
    public final c8.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar) {
        return new t(iVar, cVar, this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapePath{name=");
        sb2.append(this.f9556a);
        sb2.append(", index=");
        return dc.a.g(sb2, this.f9557b, '}');
    }
}
