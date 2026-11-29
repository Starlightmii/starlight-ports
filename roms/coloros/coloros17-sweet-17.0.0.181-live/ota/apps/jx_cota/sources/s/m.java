package s;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f8739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SparseArray f8740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SparseArray f8741i;
    public float[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float[] f8742k;

    @Override // s.p
    public final boolean b(float f2, long j, View view, o.e eVar) {
        this.f8744a.q(f2, this.j);
        float[] fArr = this.j;
        float f10 = fArr[fArr.length - 2];
        float f11 = fArr[fArr.length - 1];
        long j3 = j - this.f8747e;
        if (Float.isNaN(this.f8748f)) {
            float fC = eVar.c(view, this.f8739g);
            this.f8748f = fC;
            if (Float.isNaN(fC)) {
                this.f8748f = 0.0f;
            }
        }
        float f12 = (float) ((((j3 * 1.0E-9d) * ((double) f10)) + ((double) this.f8748f)) % 1.0d);
        this.f8748f = f12;
        this.f8747e = j;
        float fSin = (float) Math.sin(f12 * 6.2831855f);
        this.d = false;
        int i7 = 0;
        while (true) {
            float[] fArr2 = this.f8742k;
            if (i7 >= fArr2.length) {
                break;
            }
            boolean z10 = this.d;
            float f13 = this.j[i7];
            this.d = z10 | (((double) f13) != 0.0d);
            fArr2[i7] = (f13 * fSin) + f11;
            i7++;
        }
        b0.B((androidx.constraintlayout.widget.a) this.f8740h.valueAt(0), view, this.f8742k);
        if (f10 != 0.0f) {
            this.d = true;
        }
        return this.d;
    }

    @Override // s.p
    public final void c(int i7) {
        SparseArray sparseArray = this.f8740h;
        int size = sparseArray.size();
        int iC = ((androidx.constraintlayout.widget.a) sparseArray.valueAt(0)).c();
        double[] dArr = new double[size];
        int i10 = iC + 2;
        this.j = new float[i10];
        this.f8742k = new float[iC];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i10);
        for (int i11 = 0; i11 < size; i11++) {
            int iKeyAt = sparseArray.keyAt(i11);
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) sparseArray.valueAt(i11);
            float[] fArr = (float[]) this.f8741i.valueAt(i11);
            dArr[i11] = ((double) iKeyAt) * 0.01d;
            aVar.b(this.j);
            int i12 = 0;
            while (true) {
                float[] fArr2 = this.j;
                if (i12 < fArr2.length) {
                    dArr2[i11][i12] = fArr2[i12];
                    i12++;
                }
            }
            double[] dArr3 = dArr2[i11];
            dArr3[iC] = fArr[0];
            dArr3[iC + 1] = fArr[1];
        }
        this.f8744a = pa.e.i(i7, dArr, dArr2);
    }
}
