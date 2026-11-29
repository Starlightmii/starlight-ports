package androidx.activity;

import androidx.lifecycle.s;
import androidx.lifecycle.u;

/* JADX INFO: loaded from: classes.dex */
final class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements s, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.o f222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f224c;
    public final /* synthetic */ q d;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(q qVar, androidx.lifecycle.o oVar, l lVar) {
        ka.i.e(lVar, "onBackPressedCallback");
        this.d = qVar;
        this.f222a = oVar;
        this.f223b = lVar;
        oVar.a(this);
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, androidx.lifecycle.m mVar) {
        if (mVar != androidx.lifecycle.m.ON_START) {
            if (mVar != androidx.lifecycle.m.ON_STOP) {
                if (mVar == androidx.lifecycle.m.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                p pVar = this.f224c;
                if (pVar != null) {
                    pVar.cancel();
                    return;
                }
                return;
            }
        }
        q qVar = this.d;
        qVar.getClass();
        l lVar = this.f223b;
        ka.i.e(lVar, "onBackPressedCallback");
        qVar.f251b.addLast(lVar);
        p pVar2 = new p(qVar, lVar);
        lVar.f241b.add(pVar2);
        qVar.c();
        lVar.f242c = qVar.f252c;
        this.f224c = pVar2;
    }

    @Override // androidx.activity.a
    public final void cancel() {
        this.f222a.b(this);
        this.f223b.f241b.remove(this);
        p pVar = this.f224c;
        if (pVar != null) {
            pVar.cancel();
        }
        this.f224c = null;
    }
}
