package h8;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f9551b;
    public final String c;
    public final g8.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g8.a f9552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9553f;

    public l(String str, boolean z10, Path.FillType fillType, g8.a aVar, g8.a aVar2, boolean z11) {
        this.c = str;
        this.f9550a = z10;
        this.f9551b = fillType;
        this.d = aVar;
        this.f9552e = aVar2;
        this.f9553f = z11;
    }

    @Override // h8.b
    public final c8.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar) {
        return new c8.g(iVar, cVar, this);
    }

    public final String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f9550a + '}';
    }
}
