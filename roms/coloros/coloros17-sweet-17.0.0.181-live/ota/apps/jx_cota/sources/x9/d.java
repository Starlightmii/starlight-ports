package x9;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f10703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10705c;

    public d(e eVar, int i7, int i10) {
        this.f10703a = eVar;
        this.f10704b = i7;
        b bVar = e.Companion;
        int size = eVar.size();
        bVar.getClass();
        b.c(i7, i10, size);
        this.f10705c = i10 - i7;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        b bVar = e.Companion;
        int i10 = this.f10705c;
        bVar.getClass();
        b.a(i7, i10);
        return this.f10703a.get(this.f10704b + i7);
    }

    @Override // x9.a
    public final int getSize() {
        return this.f10705c;
    }
}
