package z2;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f10909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f10910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f10911c;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x2.f f10912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f10913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile d3.r f10915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f10916i;

    public c(List list, g gVar, e eVar) {
        this.f10909a = list;
        this.f10910b = gVar;
        this.f10911c = eVar;
    }

    @Override // z2.f
    public final boolean b() {
        while (true) {
            List list = this.f10913f;
            boolean z10 = false;
            if (list != null && this.f10914g < list.size()) {
                this.f10915h = null;
                while (!z10 && this.f10914g < this.f10913f.size()) {
                    List list2 = this.f10913f;
                    int i7 = this.f10914g;
                    this.f10914g = i7 + 1;
                    d3.s sVar = (d3.s) list2.get(i7);
                    File file = this.f10916i;
                    g gVar = this.f10910b;
                    this.f10915h = sVar.b(file, gVar.f10928e, gVar.f10929f, gVar.f10932i);
                    if (this.f10915h != null && this.f10910b.c(this.f10915h.f5398c.a()) != null) {
                        this.f10915h.f5398c.f(this.f10910b.f10937o, this);
                        z10 = true;
                    }
                }
                return z10;
            }
            int i10 = this.d + 1;
            this.d = i10;
            if (i10 >= this.f10909a.size()) {
                return false;
            }
            x2.f fVar = (x2.f) this.f10909a.get(this.d);
            g gVar2 = this.f10910b;
            File fileJ = gVar2.f10931h.a().j(new d(fVar, gVar2.f10936n));
            this.f10916i = fileJ;
            if (fileJ != null) {
                this.f10912e = fVar;
                this.f10913f = this.f10910b.f10927c.a().f(fileJ);
                this.f10914g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        this.f10911c.c(this.f10912e, exc, this.f10915h.f5398c, 3);
    }

    @Override // z2.f
    public final void cancel() {
        d3.r rVar = this.f10915h;
        if (rVar != null) {
            rVar.f5398c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void d(Object obj) {
        this.f10911c.a(this.f10912e, obj, this.f10915h.f5398c, 3, this.f10912e);
    }
}
