package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray f2158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2159b;

    public final k1 a(int i9) {
        SparseArray sparseArray = this.f2158a;
        k1 k1Var = (k1) sparseArray.get(i9);
        if (k1Var != null) {
            return k1Var;
        }
        k1 k1Var2 = new k1();
        sparseArray.put(i9, k1Var2);
        return k1Var2;
    }

    public final void b(w1 w1Var) {
        int itemViewType = w1Var.getItemViewType();
        ArrayList arrayList = a(itemViewType).f2146a;
        if (((k1) this.f2158a.get(itemViewType)).f2147b <= arrayList.size()) {
            return;
        }
        w1Var.resetInternal();
        arrayList.add(w1Var);
    }
}
