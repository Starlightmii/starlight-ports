package x4;

import com.coui.appcompat.poplist.COUIPopupMenuRootView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x0 implements b4.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f10684a;

    public /* synthetic */ x0(y0 y0Var) {
        this.f10684a = y0Var;
    }

    @Override // b4.v
    public void g(b4.f fVar, boolean z10, float f2, float f10) {
        l lVar;
        y0 y0Var = this.f10684a;
        if (z10) {
            t8.a aVar = y0Var.f10474q;
            if (aVar == null || (lVar = ((COUIPopupMenuRootView) aVar.d).f3415s) == null) {
                return;
            }
            j.d((j) ((r7.b) lVar).f8510a, false);
            return;
        }
        if (f2 != 0.0f) {
            t8.a aVar2 = y0Var.f10474q;
            if (aVar2 != null) {
                aVar2.v();
                return;
            }
            return;
        }
        y0Var.B = 0.0f;
        y0Var.l();
        t8.a aVar3 = y0Var.f10474q;
        if (aVar3 != null) {
            aVar3.w();
        }
    }
}
