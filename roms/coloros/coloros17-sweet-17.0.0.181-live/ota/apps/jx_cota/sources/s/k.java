package s;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public pa.e f8734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8735b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f8736c = new float[10];
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8737e;

    public final float a(float f2) {
        return (float) this.f8734a.p(f2);
    }

    public void b(float f2, int i7) {
        int[] iArr = this.f8735b;
        if (iArr.length < this.d + 1) {
            this.f8735b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f8736c;
            this.f8736c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f8735b;
        int i10 = this.d;
        iArr2[i10] = i7;
        this.f8736c[i10] = f2;
        this.d = i10 + 1;
    }

    public abstract void c(View view, float f2);

    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    public void d(int i7) {
        int i10 = this.d;
        if (i10 == 0) {
            return;
        }
        int[] iArr = this.f8735b;
        float[] fArr = this.f8736c;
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
                        float f2 = fArr[i18];
                        fArr[i18] = fArr[i17];
                        fArr[i17] = f2;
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
            int[] iArr3 = this.f8735b;
            if (iArr3[i24 - 1] != iArr3[i24]) {
                i23++;
            }
        }
        double[] dArr = new double[i23];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i23, 1);
        int i25 = 0;
        for (int i26 = 0; i26 < this.d; i26++) {
            if (i26 > 0) {
                int[] iArr4 = this.f8735b;
                if (iArr4[i26] != iArr4[i26 - 1]) {
                    dArr[i25] = ((double) this.f8735b[i26]) * 0.01d;
                    dArr2[i25][0] = this.f8736c[i26];
                    i25++;
                }
            } else {
                dArr[i25] = ((double) this.f8735b[i26]) * 0.01d;
                dArr2[i25][0] = this.f8736c[i26];
                i25++;
            }
        }
        this.f8734a = pa.e.i(i7, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f8737e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i7 = 0; i7 < this.d; i7++) {
            StringBuilder sbB = n.f.b(string, "[");
            sbB.append(this.f8735b[i7]);
            sbB.append(" , ");
            sbB.append(decimalFormat.format(this.f8736c[i7]));
            sbB.append("] ");
            string = sbB.toString();
        }
        return string;
    }
}
