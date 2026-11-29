package p7;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o7.a f8233c;
    public final o7.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o7.a f8234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o7.a f8235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o7.b f8236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8238i;
    public final float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f8239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o7.b f8240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f8241m;

    public e(String str, int i7, o7.a aVar, o7.a aVar2, o7.a aVar3, o7.a aVar4, o7.b bVar, int i10, int i11, float f2, ArrayList arrayList, o7.b bVar2, boolean z10) {
        this.f8231a = str;
        this.f8232b = i7;
        this.f8233c = aVar;
        this.d = aVar2;
        this.f8234e = aVar3;
        this.f8235f = aVar4;
        this.f8236g = bVar;
        this.f8237h = i10;
        this.f8238i = i11;
        this.j = f2;
        this.f8239k = arrayList;
        this.f8240l = bVar2;
        this.f8241m = z10;
    }

    @Override // p7.b
    public final k7.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar) {
        return new k7.i(iVar, bVar, this);
    }
}
