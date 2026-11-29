package androidx.view;

import androidx.fragment.app.d0;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.r;
import androidx.lifecycle.w;
import androidx.lifecycle.y;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements w, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f330b;
    public m c;
    public final /* synthetic */ n d;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(n nVar, r rVar, d0 d0Var) {
        this.d = nVar;
        this.f329a = rVar;
        this.f330b = d0Var;
        rVar.a(this);
    }

    @Override // androidx.view.a
    public final void cancel() {
        this.f329a.b(this);
        this.f330b.f1661b.remove(this);
        m mVar = this.c;
        if (mVar != null) {
            mVar.cancel();
            this.c = null;
        }
    }

    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_START) {
            n nVar = this.d;
            ArrayDeque arrayDeque = nVar.f346b;
            d0 d0Var = this.f330b;
            arrayDeque.add(d0Var);
            m mVar = new m(nVar, d0Var);
            d0Var.f1661b.add(mVar);
            nVar.c();
            d0Var.c = nVar.c;
            this.c = mVar;
            return;
        }
        if (lifecycle$Event != Lifecycle$Event.ON_STOP) {
            if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                cancel();
            }
        } else {
            m mVar2 = this.c;
            if (mVar2 != null) {
                mVar2.cancel();
            }
        }
    }
}
