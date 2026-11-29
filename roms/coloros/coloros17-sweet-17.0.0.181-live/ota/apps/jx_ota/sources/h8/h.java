package h8;

import com.oplus.anim.model.content.PolystarShape$Type;

/* JADX INFO: loaded from: classes.dex */
public final class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PolystarShape$Type f9535b;
    public final g8.b c;
    public final g8.e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g8.b f9536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g8.b f9537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g8.b f9538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g8.b f9539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g8.b f9540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f9541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f9542k;

    public h(String str, PolystarShape$Type polystarShape$Type, g8.b bVar, g8.e eVar, g8.b bVar2, g8.b bVar3, g8.b bVar4, g8.b bVar5, g8.b bVar6, boolean z10, boolean z11) {
        this.f9534a = str;
        this.f9535b = polystarShape$Type;
        this.c = bVar;
        this.d = eVar;
        this.f9536e = bVar2;
        this.f9537f = bVar3;
        this.f9538g = bVar4;
        this.f9539h = bVar5;
        this.f9540i = bVar6;
        this.f9541j = z10;
        this.f9542k = z11;
    }

    @Override // h8.b
    public final c8.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar) {
        return new c8.p(iVar, cVar, this);
    }
}
