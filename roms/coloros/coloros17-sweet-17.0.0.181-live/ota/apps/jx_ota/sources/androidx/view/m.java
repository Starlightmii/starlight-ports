package androidx.view;

import androidx.fragment.app.d0;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class m implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f344b;

    public m(n nVar, d0 d0Var) {
        this.f344b = nVar;
        this.f343a = d0Var;
    }

    @Override // androidx.view.a
    public final void cancel() {
        n nVar = this.f344b;
        ArrayDeque arrayDeque = nVar.f346b;
        d0 d0Var = this.f343a;
        arrayDeque.remove(d0Var);
        d0Var.f1661b.remove(this);
        d0Var.c = null;
        nVar.c();
    }
}
