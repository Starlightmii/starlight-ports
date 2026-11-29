package p7;

import java.util.ArrayList;
import k7.s;

/* JADX INFO: loaded from: classes.dex */
public final class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o7.b f8277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8278c;
    public final o7.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o7.a f8279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o7.b f8280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f8283i;
    public final boolean j;

    public o(String str, o7.b bVar, ArrayList arrayList, o7.a aVar, o7.a aVar2, o7.b bVar2, int i7, int i10, float f2, boolean z10) {
        this.f8276a = str;
        this.f8277b = bVar;
        this.f8278c = arrayList;
        this.d = aVar;
        this.f8279e = aVar2;
        this.f8280f = bVar2;
        this.f8281g = i7;
        this.f8282h = i10;
        this.f8283i = f2;
        this.j = z10;
    }

    @Override // p7.b
    public final k7.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar) {
        return new s(iVar, bVar, this);
    }
}
