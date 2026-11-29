package p7;

import k7.t;

/* JADX INFO: loaded from: classes.dex */
public final class p implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o7.b f8285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o7.b f8286c;
    public final o7.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8287e;

    public p(String str, int i7, o7.b bVar, o7.b bVar2, o7.b bVar3, boolean z10) {
        this.f8284a = i7;
        this.f8285b = bVar;
        this.f8286c = bVar2;
        this.d = bVar3;
        this.f8287e = z10;
    }

    @Override // p7.b
    public final k7.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar) {
        return new t(bVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.f8285b + ", end: " + this.f8286c + ", offset: " + this.d + "}";
    }
}
