package h8;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g8.e f9509b;
    public final g8.a c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9510e;

    public a(String str, g8.e eVar, g8.a aVar, boolean z10, boolean z11) {
        this.f9508a = str;
        this.f9509b = eVar;
        this.c = aVar;
        this.d = z10;
        this.f9510e = z11;
    }

    @Override // h8.b
    public final c8.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar) {
        return new c8.f(iVar, cVar, this);
    }
}
