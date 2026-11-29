package kotlin.collections;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends e implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f10867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10868b;
    public final int c;

    public d(e list, int i9, int i10) {
        kotlin.jvm.internal.j.g(list, "list");
        this.f10867a = list;
        this.f10868b = i9;
        b bVar = e.Companion;
        int size = list.size();
        bVar.getClass();
        b.c(i9, i10, size);
        this.c = i10 - i9;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        b bVar = e.Companion;
        int i10 = this.c;
        bVar.getClass();
        b.a(i9, i10);
        return this.f10867a.get(this.f10868b + i9);
    }

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.c;
    }
}
