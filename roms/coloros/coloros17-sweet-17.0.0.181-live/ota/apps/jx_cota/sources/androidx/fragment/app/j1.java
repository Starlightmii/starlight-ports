package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k1 f1541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f1542c;

    public /* synthetic */ j1(m mVar, k1 k1Var, int i7) {
        this.f1540a = i7;
        this.f1542c = mVar;
        this.f1541b = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1540a) {
            case 0:
                ArrayList arrayList = this.f1542c.f1556b;
                k1 k1Var = this.f1541b;
                if (arrayList.contains(k1Var)) {
                    a0.c.a(k1Var.f1547c.mView, k1Var.f1545a);
                }
                break;
            default:
                m mVar = this.f1542c;
                ArrayList arrayList2 = mVar.f1556b;
                k1 k1Var2 = this.f1541b;
                arrayList2.remove(k1Var2);
                mVar.f1557c.remove(k1Var2);
                break;
        }
    }
}
