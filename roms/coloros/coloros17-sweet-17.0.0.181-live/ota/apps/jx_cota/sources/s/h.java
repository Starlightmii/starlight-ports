package s;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray f8731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f8732g;

    @Override // s.k
    public final void b(float f2, int i7) {
        throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
    }

    @Override // s.k
    public final void c(View view, float f2) {
        this.f8734a.q(f2, this.f8732g);
        b0.B((androidx.constraintlayout.widget.a) this.f8731f.valueAt(0), view, this.f8732g);
    }

    @Override // s.k
    public final void d(int i7) {
        SparseArray sparseArray = this.f8731f;
        int size = sparseArray.size();
        int iC = ((androidx.constraintlayout.widget.a) sparseArray.valueAt(0)).c();
        double[] dArr = new double[size];
        this.f8732g = new float[iC];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iC);
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) sparseArray.valueAt(i10);
            dArr[i10] = ((double) iKeyAt) * 0.01d;
            aVar.b(this.f8732g);
            int i11 = 0;
            while (true) {
                float[] fArr = this.f8732g;
                if (i11 < fArr.length) {
                    dArr2[i10][i11] = fArr[i11];
                    i11++;
                }
            }
        }
        this.f8734a = pa.e.i(i7, dArr, dArr2);
    }
}
