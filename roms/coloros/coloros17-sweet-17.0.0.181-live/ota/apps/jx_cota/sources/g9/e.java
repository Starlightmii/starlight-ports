package g9;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e9.a f6089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f9.b f6090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f9.a f6091m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6092n;

    @Override // g9.c
    public final boolean c() {
        a aVar;
        if (this.f6080b) {
            this.f6083f.f6101g.b(this.j);
            this.j = null;
            this.f6080b = false;
            this.f6083f.f6101g.b(this.f6091m);
            this.f6089k.f5618i = false;
        }
        if (!this.f6081c) {
            return false;
        }
        g gVar = this.f6083f;
        gVar.f6096a.remove(this);
        HashMap map = gVar.d;
        if (map != null && (aVar = (a) map.get(this)) != null) {
            aVar.onAnimationEnd(this);
        }
        this.f6081c = false;
        return true;
    }

    public final void e() {
        float f2;
        float f10;
        if (this.f6080b) {
            this.f6083f.f6101g.b(this.j);
            this.j = null;
            this.f6080b = false;
            this.f6083f.f6101g.b(this.f6091m);
            this.f6089k.f5618i = false;
        }
        e9.a aVar = this.f6089k;
        float f11 = 0.0f;
        if (aVar != null) {
            b4.d dVar = aVar.f5614e;
            float f12 = dVar.f2545b;
            if (f12 == 0.0f) {
                f10 = 0.0f;
            } else {
                f10 = (f12 / (f12 > 0.0f ? f12 : -f12)) * (-0.0f);
            }
            float f13 = dVar.f2546c;
            if (f13 != 0.0f) {
                f11 = (f13 / (f13 > 0.0f ? f13 : -f13)) * (-0.0f);
            }
            f2 = f11;
            f11 = f10;
        } else {
            f2 = 0.0f;
        }
        b4.d dVar2 = this.f6084g.f6107f;
        dVar2.f2545b = f11;
        dVar2.f2546c = f2;
        this.f6092n = false;
        this.f6085h.getClass();
    }
}
