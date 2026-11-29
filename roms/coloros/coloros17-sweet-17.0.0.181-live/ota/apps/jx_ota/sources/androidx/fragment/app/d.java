package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w0 f1659b;
    public final /* synthetic */ l c;

    public d(l lVar, ArrayList arrayList, w0 w0Var) {
        this.c = lVar;
        this.f1658a = arrayList;
        this.f1659b = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f1658a;
        w0 w0Var = this.f1659b;
        if (arrayList.contains(w0Var)) {
            arrayList.remove(w0Var);
            this.c.getClass();
            w0Var.f1778a.applyState(w0Var.c.L);
        }
    }
}
