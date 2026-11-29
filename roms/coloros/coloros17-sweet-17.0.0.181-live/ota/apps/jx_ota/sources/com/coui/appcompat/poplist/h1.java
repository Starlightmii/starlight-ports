package com.coui.appcompat.poplist;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h1 implements j1.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f4010a;

    public /* synthetic */ h1(i1 i1Var) {
        this.f4010a = i1Var;
    }

    @Override // j1.q
    public void r(j1.d dVar, boolean z10, float f3, float f10) {
        o oVar;
        i1 i1Var = this.f4010a;
        if (z10) {
            ta.d dVar2 = i1Var.f3948n;
            if (dVar2 == null || (oVar = ((COUIPopupMenuRootView) dVar2.d).G) == null) {
                return;
            }
            m.c((m) ((sc.c) oVar).f13066a, false);
            return;
        }
        if (f3 != 0.0f) {
            ta.d dVar3 = i1Var.f3948n;
            if (dVar3 != null) {
                dVar3.o();
                return;
            }
            return;
        }
        i1Var.C = 0.0f;
        i1Var.w();
        i1Var.z();
        ta.d dVar4 = i1Var.f3948n;
        if (dVar4 != null) {
            dVar4.p();
        }
    }
}
