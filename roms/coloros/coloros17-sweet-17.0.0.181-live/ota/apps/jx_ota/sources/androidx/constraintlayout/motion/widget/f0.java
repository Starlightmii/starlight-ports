package androidx.constraintlayout.motion.widget;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends i0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray f1006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f1007g;

    @Override // androidx.constraintlayout.motion.widget.i0
    public final void b(float f3, int i9) {
        throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
    }

    @Override // androidx.constraintlayout.motion.widget.i0
    public final void c(View view, float f3) {
        this.f1015a.w(f3, this.f1007g);
        ((androidx.constraintlayout.widget.b) this.f1006f.valueAt(0)).g(view, this.f1007g);
    }

    @Override // androidx.constraintlayout.motion.widget.i0
    public final void d(int i9) {
        SparseArray sparseArray = this.f1006f;
        int size = sparseArray.size();
        int iD = ((androidx.constraintlayout.widget.b) sparseArray.valueAt(0)).d();
        double[] dArr = new double[size];
        this.f1007g = new float[iD];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iD);
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) sparseArray.valueAt(i10);
            dArr[i10] = ((double) iKeyAt) * 0.01d;
            bVar.c(this.f1007g);
            int i11 = 0;
            while (true) {
                float[] fArr = this.f1007g;
                if (i11 < fArr.length) {
                    dArr2[i10][i11] = fArr[i11];
                    i11++;
                }
            }
        }
        this.f1015a = s4.a.n(i9, dArr, dArr2);
    }
}
