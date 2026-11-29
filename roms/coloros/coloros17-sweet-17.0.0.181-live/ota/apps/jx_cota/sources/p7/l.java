package p7;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f8266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8267c;
    public final o7.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o7.a f8268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8269f;

    public l(String str, boolean z10, Path.FillType fillType, o7.a aVar, o7.a aVar2, boolean z11) {
        this.f8267c = str;
        this.f8265a = z10;
        this.f8266b = fillType;
        this.d = aVar;
        this.f8268e = aVar2;
        this.f8269f = z11;
    }

    @Override // p7.b
    public final k7.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar) {
        return new k7.g(iVar, bVar, this);
    }

    public final String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f8265a + '}';
    }
}
