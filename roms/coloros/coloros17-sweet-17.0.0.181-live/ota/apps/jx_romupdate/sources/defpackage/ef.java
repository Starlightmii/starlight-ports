package defpackage;

import androidx.appcompat.widget.j;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ef extends yb {
    public final /* synthetic */ int d;
    public boolean e;
    public int f;
    public /* synthetic */ Object g;

    @Override // defpackage.vg
    public final void a() {
        switch (this.d) {
            case 0:
                if (!this.e) {
                    ((j) this.g).a.setVisibility(this.f);
                }
                break;
            default:
                int i = this.f + 1;
                this.f = i;
                ug ugVar = (ug) this.g;
                if (i == ugVar.a.size()) {
                    vg vgVar = ugVar.d;
                    if (vgVar != null) {
                        vgVar.a();
                    }
                    this.f = 0;
                    this.e = false;
                    ugVar.e = false;
                }
                break;
        }
    }

    @Override // defpackage.yb, defpackage.vg
    public void b() {
        switch (this.d) {
            case 0:
                this.e = true;
                break;
        }
    }

    @Override // defpackage.yb, defpackage.vg
    public final void c() {
        switch (this.d) {
            case 0:
                ((j) this.g).a.setVisibility(0);
                break;
            default:
                if (!this.e) {
                    this.e = true;
                    vg vgVar = ((ug) this.g).d;
                    if (vgVar != null) {
                        vgVar.c();
                    }
                    break;
                }
                break;
        }
    }
}
