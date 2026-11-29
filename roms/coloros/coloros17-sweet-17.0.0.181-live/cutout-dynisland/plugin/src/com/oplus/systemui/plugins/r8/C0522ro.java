package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ro, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0522ro extends AbstractC0411no {
    public final /* synthetic */ int a = 1;
    public AbstractC0383mo b;

    public /* synthetic */ C0522ro() {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void d(AbstractC0383mo abstractC0383mo) {
        switch (this.a) {
            case 0:
                this.b.A();
                abstractC0383mo.y(this);
                break;
            default:
                N2 n2 = (N2) this.b;
                int i = n2.F - 1;
                n2.F = i;
                if (i == 0) {
                    n2.G = false;
                    n2.l();
                }
                abstractC0383mo.y(this);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0411no, com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public void e(AbstractC0383mo abstractC0383mo) {
        switch (this.a) {
            case 1:
                N2 n2 = (N2) this.b;
                if (!n2.G) {
                    n2.H();
                    n2.G = true;
                }
                break;
        }
    }

    public C0522ro(AbstractC0383mo abstractC0383mo) {
        this.b = abstractC0383mo;
    }
}
