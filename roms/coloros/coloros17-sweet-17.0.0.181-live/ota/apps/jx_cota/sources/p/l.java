package p;

/* JADX INFO: loaded from: classes.dex */
public final class l extends m {
    @Override // p.m
    public final void V(int i7, int i10, int i11, int i12) {
        int iR = this.A0 + this.B0;
        int iL = this.f8100w0 + this.f8101x0;
        if (this.f8098v0 > 0) {
            iR += this.f8097u0[0].r();
            iL += this.f8097u0[0].l();
        }
        int iMax = Math.max(this.d0, iR);
        int iMax2 = Math.max(this.f8028e0, iL);
        if (i7 != 1073741824) {
            if (i7 == Integer.MIN_VALUE) {
                i10 = Math.min(iMax, i10);
            } else {
                i10 = i7 == 0 ? iMax : 0;
            }
        }
        if (i11 != 1073741824) {
            if (i11 == Integer.MIN_VALUE) {
                i12 = Math.min(iMax2, i12);
            } else {
                i12 = i11 == 0 ? iMax2 : 0;
            }
        }
        this.D0 = i10;
        this.E0 = i12;
        P(i10);
        M(i12);
        this.C0 = this.f8098v0 > 0;
    }

    @Override // p.e
    public final void b(n.c cVar, boolean z10) {
        super.b(cVar, z10);
        if (this.f8098v0 > 0) {
            e eVar = this.f8097u0[0];
            eVar.E();
            eVar.f8032g0 = 0.5f;
            eVar.f8030f0 = 0.5f;
            eVar.e(2, this, 2, 0);
            eVar.e(4, this, 4, 0);
            eVar.e(3, this, 3, 0);
            eVar.e(5, this, 5, 0);
        }
    }
}
