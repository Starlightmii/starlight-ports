package androidx.emoji2.text;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w f1411b;

    public s(int i7) {
        this.f1410a = new SparseArray(i7);
    }

    public final void a(w wVar, int i7, int i10) {
        int iA = wVar.a(i7);
        SparseArray sparseArray = this.f1410a;
        s sVar = sparseArray == null ? null : (s) sparseArray.get(iA);
        if (sVar == null) {
            sVar = new s(1);
            sparseArray.put(wVar.a(i7), sVar);
        }
        if (i10 > i7) {
            sVar.a(wVar, i7 + 1, i10);
        } else {
            sVar.f1411b = wVar;
        }
    }
}
