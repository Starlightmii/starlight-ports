package androidx.constraintlayout.solver.widgets.analyzer;

/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1166m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof k) {
            this.f1158e = DependencyNode$Type.HORIZONTAL_DIMENSION;
        } else {
            this.f1158e = DependencyNode$Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void d(int i9) {
        if (this.f1163j) {
            return;
        }
        this.f1163j = true;
        this.f1160g = i9;
        for (d dVar : this.f1164k) {
            dVar.a(dVar);
        }
    }
}
