package androidx.recyclerview.widget;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray f1947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1948b;

    public final g1 a(int i7) {
        SparseArray sparseArray = this.f1947a;
        g1 g1Var = (g1) sparseArray.get(i7);
        if (g1Var != null) {
            return g1Var;
        }
        g1 g1Var2 = new g1();
        sparseArray.put(i7, g1Var2);
        return g1Var2;
    }
}
