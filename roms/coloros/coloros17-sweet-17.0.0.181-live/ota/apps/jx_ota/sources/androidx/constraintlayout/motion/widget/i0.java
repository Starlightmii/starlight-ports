package androidx.constraintlayout.motion.widget;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s4.a f1015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f1016b = new int[10];
    public float[] c = new float[10];
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1017e;

    public final float a(float f3) {
        return (float) this.f1015a.u(f3);
    }

    public void b(float f3, int i9) {
        int[] iArr = this.f1016b;
        if (iArr.length < this.d + 1) {
            this.f1016b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.c;
            this.c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f1016b;
        int i10 = this.d;
        iArr2[i10] = i9;
        this.c[i10] = f3;
        this.d = i10 + 1;
    }

    public abstract void c(View view, float f3);

    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    public void d(int i9) {
        int i10 = this.d;
        if (i10 == 0) {
            return;
        }
        int[] iArr = this.f1016b;
        float[] fArr = this.c;
        int[] iArr2 = new int[iArr.length + 10];
        iArr2[0] = i10 - 1;
        iArr2[1] = 0;
        int i11 = 2;
        while (i11 > 0) {
            int i12 = i11 - 1;
            int i13 = iArr2[i12];
            int i14 = i11 - 2;
            int i15 = iArr2[i14];
            if (i13 < i15) {
                int i16 = iArr[i15];
                int i17 = i13;
                int i18 = i17;
                while (i17 < i15) {
                    int i19 = iArr[i17];
                    if (i19 <= i16) {
                        int i20 = iArr[i18];
                        iArr[i18] = i19;
                        iArr[i17] = i20;
                        float f3 = fArr[i18];
                        fArr[i18] = fArr[i17];
                        fArr[i17] = f3;
                        i18++;
                    }
                    i17++;
                }
                int i21 = iArr[i18];
                iArr[i18] = iArr[i15];
                iArr[i15] = i21;
                float f10 = fArr[i18];
                fArr[i18] = fArr[i15];
                fArr[i15] = f10;
                iArr2[i14] = i18 - 1;
                iArr2[i12] = i13;
                int i22 = i11 + 1;
                iArr2[i11] = i15;
                i11 += 2;
                iArr2[i22] = i18 + 1;
            } else {
                i11 = i14;
            }
        }
        int i23 = 1;
        for (int i24 = 1; i24 < this.d; i24++) {
            int[] iArr3 = this.f1016b;
            if (iArr3[i24 - 1] != iArr3[i24]) {
                i23++;
            }
        }
        double[] dArr = new double[i23];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i23, 1);
        int i25 = 0;
        for (int i26 = 0; i26 < this.d; i26++) {
            if (i26 > 0) {
                int[] iArr4 = this.f1016b;
                if (iArr4[i26] != iArr4[i26 - 1]) {
                    dArr[i25] = ((double) this.f1016b[i26]) * 0.01d;
                    dArr2[i25][0] = this.c[i26];
                    i25++;
                }
            } else {
                dArr[i25] = ((double) this.f1016b[i26]) * 0.01d;
                dArr2[i25][0] = this.c[i26];
                i25++;
            }
        }
        this.f1015a = s4.a.n(i9, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f1017e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i9 = 0; i9 < this.d; i9++) {
            StringBuilder sbU = androidx.view.e.u(string, "[");
            sbU.append(this.f1016b[i9]);
            sbU.append(" , ");
            sbU.append(decimalFormat.format(this.c[i9]));
            sbU.append("] ");
            string = sbU.toString();
        }
        return string;
    }
}
