package p;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends j {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f8100w0 = 0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f8101x0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f8102y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f8103z0 = 0;
    public int A0 = 0;
    public int B0 = 0;
    public boolean C0 = false;
    public int D0 = 0;
    public int E0 = 0;
    public final q.b F0 = new q.b();
    public androidx.constraintlayout.widget.d G0 = null;

    @Override // p.j
    public final void U() {
        for (int i7 = 0; i7 < this.f8098v0; i7++) {
            e eVar = this.f8097u0[i7];
            if (eVar != null) {
                eVar.G = true;
            }
        }
    }

    public abstract void V(int i7, int i10, int i11, int i12);

    public final void W(e eVar, d dVar, int i7, d dVar2, int i10) {
        androidx.constraintlayout.widget.d dVar3;
        e eVar2;
        while (true) {
            dVar3 = this.G0;
            if (dVar3 != null || (eVar2 = this.V) == null) {
                break;
            } else {
                this.G0 = ((f) eVar2).f8068y0;
            }
        }
        q.b bVar = this.F0;
        bVar.f8311a = dVar;
        bVar.f8312b = dVar2;
        bVar.f8313c = i7;
        bVar.d = i10;
        dVar3.b(eVar, bVar);
        eVar.P(bVar.f8314e);
        eVar.M(bVar.f8315f);
        eVar.E = bVar.f8317h;
        eVar.J(bVar.f8316g);
    }
}
