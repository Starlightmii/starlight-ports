package h8;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f9511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f9512b;

    public c(float[] fArr, int[] iArr) {
        this.f9511a = fArr;
        this.f9512b = iArr;
    }

    public final c a(float[] fArr) {
        int iN;
        int[] iArr = new int[fArr.length];
        for (int i9 = 0; i9 < fArr.length; i9++) {
            float f3 = fArr[i9];
            float[] fArr2 = this.f9511a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f3);
            int[] iArr2 = this.f9512b;
            if (iBinarySearch >= 0) {
                iN = iArr2[iBinarySearch];
            } else {
                int i10 = -(iBinarySearch + 1);
                if (i10 == 0) {
                    iN = iArr2[0];
                } else if (i10 == iArr2.length - 1) {
                    iN = iArr2[iArr2.length - 1];
                } else {
                    int i11 = i10 - 1;
                    float f10 = fArr2[i11];
                    iN = o9.e.n(iArr2[i11], iArr2[i10], (f3 - f10) / (fArr2[i10] - f10));
                }
            }
            iArr[i9] = iN;
        }
        return new c(fArr, iArr);
    }
}
