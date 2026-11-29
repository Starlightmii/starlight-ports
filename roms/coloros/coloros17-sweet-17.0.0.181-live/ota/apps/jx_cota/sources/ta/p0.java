package ta;

/* JADX INFO: loaded from: classes.dex */
public class p0 extends u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9466b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0() {
        super(true);
        boolean z10 = true;
        x(null);
        g gVarT = t();
        h hVar = gVarT instanceof h ? (h) gVarT : null;
        if (hVar == null) {
            z10 = false;
            break;
        }
        u0 u0VarO = hVar.o();
        while (!u0VarO.q()) {
            g gVarT2 = u0VarO.t();
            h hVar2 = gVarT2 instanceof h ? (h) gVarT2 : null;
            if (hVar2 == null) {
                z10 = false;
                break;
            }
            u0VarO = hVar2.o();
        }
        this.f9466b = z10;
    }

    @Override // ta.u0
    public final boolean q() {
        return this.f9466b;
    }

    @Override // ta.u0
    public final boolean r() {
        return true;
    }
}
