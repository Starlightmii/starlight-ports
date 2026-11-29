package p7;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f8225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o7.a f8226c;
    public final o7.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o7.a f8227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o7.a f8228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f8229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8230h;

    public d(String str, int i7, Path.FillType fillType, o7.a aVar, o7.a aVar2, o7.a aVar3, o7.a aVar4, boolean z10) {
        this.f8224a = i7;
        this.f8225b = fillType;
        this.f8226c = aVar;
        this.d = aVar2;
        this.f8227e = aVar3;
        this.f8228f = aVar4;
        this.f8229g = str;
        this.f8230h = z10;
    }

    @Override // p7.b
    public final k7.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar) {
        return new k7.h(iVar, aVar, bVar, this);
    }
}
