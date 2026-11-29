package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes2.dex */
public final class Rn extends Hc {
    public final /* synthetic */ int k;
    public boolean l;
    public int m;
    public final /* synthetic */ Object n;

    public Rn(Sn sn, int i) {
        this.k = 0;
        this.n = sn;
        this.m = i;
        this.l = false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public final void a() {
        switch (this.k) {
            case 0:
                if (!this.l) {
                    ((Sn) this.n).a.setVisibility(this.m);
                }
                break;
            default:
                int i = this.m + 1;
                this.m = i;
                C0552sq c0552sq = (C0552sq) this.n;
                if (i == c0552sq.a.size()) {
                    Hc hc = c0552sq.d;
                    if (hc != null) {
                        hc.a();
                    }
                    this.m = 0;
                    this.l = false;
                    c0552sq.e = false;
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Hc, com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public void b() {
        switch (this.k) {
            case 0:
                this.l = true;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Hc, com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public final void c() {
        switch (this.k) {
            case 0:
                ((Sn) this.n).a.setVisibility(0);
                break;
            default:
                if (!this.l) {
                    this.l = true;
                    Hc hc = ((C0552sq) this.n).d;
                    if (hc != null) {
                        hc.c();
                    }
                    break;
                }
                break;
        }
    }

    public Rn(C0552sq c0552sq) {
        this.k = 1;
        this.n = c0552sq;
        this.l = false;
        this.m = 0;
    }
}
