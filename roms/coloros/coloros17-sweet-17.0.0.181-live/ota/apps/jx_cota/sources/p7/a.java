package p7;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o7.e f8219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o7.a f8220c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8221e;

    public a(String str, o7.e eVar, o7.a aVar, boolean z10, boolean z11) {
        this.f8218a = str;
        this.f8219b = eVar;
        this.f8220c = aVar;
        this.d = z10;
        this.f8221e = z11;
    }

    @Override // p7.b
    public final k7.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar) {
        return new k7.f(iVar, bVar, this);
    }
}
