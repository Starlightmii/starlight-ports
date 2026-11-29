package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k1 f1492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f1493c;

    public c(m mVar, ArrayList arrayList, k1 k1Var) {
        this.f1493c = mVar;
        this.f1491a = arrayList;
        this.f1492b = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f1491a;
        k1 k1Var = this.f1492b;
        if (arrayList.contains(k1Var)) {
            arrayList.remove(k1Var);
            this.f1493c.getClass();
            a0.c.a(k1Var.f1547c.mView, k1Var.f1545a);
        }
    }
}
