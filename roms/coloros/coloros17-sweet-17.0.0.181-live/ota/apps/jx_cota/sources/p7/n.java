package p7;

import k7.r;

/* JADX INFO: loaded from: classes.dex */
public final class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o7.a f8275c;
    public final boolean d;

    public n(String str, int i7, o7.a aVar, boolean z10) {
        this.f8273a = str;
        this.f8274b = i7;
        this.f8275c = aVar;
        this.d = z10;
    }

    @Override // p7.b
    public final k7.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar) {
        return new r(iVar, bVar, this);
    }

    public final String toString() {
        return "ShapePath{name=" + this.f8273a + ", index=" + this.f8274b + '}';
    }
}
