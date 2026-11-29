package androidx.constraintlayout.motion.widget;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends n0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SparseArray f1023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SparseArray f1024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f1025i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[] f1026j;

    @Override // androidx.constraintlayout.motion.widget.n0
    public final boolean b(float f3, long j2, View view, w wVar) {
        this.f1028a.w(f3, this.f1025i);
        float[] fArr = this.f1025i;
        float f10 = fArr[fArr.length - 2];
        float f11 = fArr[fArr.length - 1];
        float f12 = (float) (((((j2 - this.f1030e) * 1.0E-9d) * ((double) f10)) + ((double) this.f1031f)) % 1.0d);
        this.f1031f = f12;
        this.f1030e = j2;
        float fSin = (float) Math.sin(f12 * 6.2831855f);
        this.d = false;
        int i9 = 0;
        while (true) {
            float[] fArr2 = this.f1026j;
            if (i9 >= fArr2.length) {
                break;
            }
            boolean z10 = this.d;
            float f13 = this.f1025i[i9];
            this.d = z10 | (((double) f13) != 0.0d);
            fArr2[i9] = (f13 * fSin) + f11;
            i9++;
        }
        ((androidx.constraintlayout.widget.b) this.f1023g.valueAt(0)).g(view, this.f1026j);
        if (f10 != 0.0f) {
            this.d = true;
        }
        return this.d;
    }

    @Override // androidx.constraintlayout.motion.widget.n0
    public final void c(int i9) {
        SparseArray sparseArray = this.f1023g;
        int size = sparseArray.size();
        int iD = ((androidx.constraintlayout.widget.b) sparseArray.valueAt(0)).d();
        double[] dArr = new double[size];
        int i10 = iD + 2;
        this.f1025i = new float[i10];
        this.f1026j = new float[iD];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i10);
        for (int i11 = 0; i11 < size; i11++) {
            int iKeyAt = sparseArray.keyAt(i11);
            androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) sparseArray.valueAt(i11);
            float[] fArr = (float[]) this.f1024h.valueAt(i11);
            dArr[i11] = ((double) iKeyAt) * 0.01d;
            bVar.c(this.f1025i);
            int i12 = 0;
            while (true) {
                float[] fArr2 = this.f1025i;
                if (i12 < fArr2.length) {
                    dArr2[i11][i12] = fArr2[i12];
                    i12++;
                }
            }
            double[] dArr3 = dArr2[i11];
            dArr3[iD] = fArr[0];
            dArr3[iD + 1] = fArr[1];
        }
        this.f1028a = s4.a.n(i9, dArr, dArr2);
    }
}
