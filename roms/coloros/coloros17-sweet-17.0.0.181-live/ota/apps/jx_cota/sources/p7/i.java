package p7;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8256a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o7.b f8258c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o7.e f8259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f8260f;

    public i(String str, o7.b bVar, o7.b bVar2, o7.d dVar, boolean z10) {
        this.f8257b = str;
        this.f8258c = bVar;
        this.f8259e = bVar2;
        this.f8260f = dVar;
        this.d = z10;
    }

    @Override // p7.b
    public final k7.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar) {
        switch (this.f8256a) {
            case 0:
                return new k7.o(iVar, bVar, this);
            default:
                return new k7.p(iVar, bVar, this);
        }
    }

    public String toString() {
        switch (this.f8256a) {
            case 0:
                return "RectangleShape{position=" + this.f8259e + ", size=" + ((o7.a) this.f8260f) + '}';
            default:
                return super.toString();
        }
    }

    public i(String str, o7.e eVar, o7.a aVar, o7.b bVar, boolean z10) {
        this.f8257b = str;
        this.f8259e = eVar;
        this.f8260f = aVar;
        this.f8258c = bVar;
        this.d = z10;
    }
}
