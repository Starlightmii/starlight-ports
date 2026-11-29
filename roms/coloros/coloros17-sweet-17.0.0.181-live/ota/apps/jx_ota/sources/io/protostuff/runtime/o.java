package io.protostuff.runtime;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10141b;
    public final boolean c;

    public o(int i9, String str, boolean z10, io.protostuff.t tVar) {
        this.f10140a = i9;
        this.f10141b = str;
        this.c = z10;
        if (tVar == null) {
            return;
        }
        tVar.groupFilter();
    }

    public abstract void b(io.protostuff.b bVar, Object obj);

    public abstract void c(io.protostuff.p pVar, Object obj);
}
