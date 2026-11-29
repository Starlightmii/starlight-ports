package k7;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q implements l7.a, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.oplus.anim.i f6712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l7.c f6713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p7.k f6714c;

    public q(com.oplus.anim.i iVar, q7.b bVar, p7.j jVar) {
        this.f6712a = iVar;
        jVar.getClass();
        l7.c cVarA = jVar.f8261a.a();
        this.f6713b = cVarA;
        bVar.d(cVarA);
        cVarA.a(this);
    }

    public static int d(int i7, int i10) {
        int i11 = i7 / i10;
        if ((i7 ^ i10) < 0 && i11 * i10 != i7) {
            i11--;
        }
        return i7 - (i11 * i10);
    }

    @Override // l7.a
    public final void b() {
        this.f6712a.invalidateSelf();
    }

    @Override // k7.c
    public final void c(List list, List list2) {
    }
}
