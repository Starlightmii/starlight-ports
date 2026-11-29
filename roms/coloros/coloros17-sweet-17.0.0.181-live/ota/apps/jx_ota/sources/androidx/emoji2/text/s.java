package androidx.emoji2.text;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f1583b;

    public s(int i9) {
        this.f1582a = new SparseArray(i9);
    }

    public final void a(o oVar, int i9, int i10) {
        int iA = oVar.a(i9);
        SparseArray sparseArray = this.f1582a;
        s sVar = sparseArray == null ? null : (s) sparseArray.get(iA);
        if (sVar == null) {
            sVar = new s(1);
            sparseArray.put(oVar.a(i9), sVar);
        }
        if (i10 > i9) {
            sVar.a(oVar, i9 + 1, i10);
        } else {
            sVar.f1583b = oVar;
        }
    }
}
