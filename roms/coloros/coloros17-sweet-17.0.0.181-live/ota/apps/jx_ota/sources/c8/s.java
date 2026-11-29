package c8;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s implements d8.a, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.oplus.anim.i f2866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d8.e f2867b;
    public h8.k c;

    public s(com.oplus.anim.i iVar, i8.c cVar, h8.j jVar) {
        this.f2866a = iVar;
        jVar.getClass();
        d8.e eVarC = jVar.f9547a.c();
        this.f2867b = eVarC;
        cVar.d(eVarC);
        eVarC.a(this);
    }

    public static int d(int i9, int i10) {
        int i11 = i9 / i10;
        if ((i9 ^ i10) < 0 && i11 * i10 != i9) {
            i11--;
        }
        return i9 - (i11 * i10);
    }

    @Override // d8.a
    public final void b() {
        this.f2866a.invalidateSelf();
    }

    @Override // c8.c
    public final void c(List list, List list2) {
    }
}
