package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w0 f1773b;
    public final /* synthetic */ l c;

    public /* synthetic */ u0(l lVar, w0 w0Var, int i9) {
        this.f1772a = i9;
        this.c = lVar;
        this.f1773b = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1772a) {
            case 0:
                ArrayList arrayList = this.c.f1707b;
                w0 w0Var = this.f1773b;
                if (arrayList.contains(w0Var)) {
                    w0Var.f1778a.applyState(w0Var.c.L);
                }
                break;
            default:
                l lVar = this.c;
                ArrayList arrayList2 = lVar.f1707b;
                w0 w0Var2 = this.f1773b;
                arrayList2.remove(w0Var2);
                lVar.c.remove(w0Var2);
                break;
        }
    }
}
