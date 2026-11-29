package p7;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f8222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f8223b;

    public c(float[] fArr, int[] iArr) {
        this.f8222a = fArr;
        this.f8223b = iArr;
    }

    public final c a(float[] fArr) {
        int iG;
        int[] iArr = new int[fArr.length];
        for (int i7 = 0; i7 < fArr.length; i7++) {
            float f2 = fArr[i7];
            float[] fArr2 = this.f8222a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f2);
            int[] iArr2 = this.f8223b;
            if (iBinarySearch >= 0) {
                iG = iArr2[iBinarySearch];
            } else {
                int i10 = -(iBinarySearch + 1);
                if (i10 == 0) {
                    iG = iArr2[0];
                } else if (i10 == iArr2.length - 1) {
                    iG = iArr2[iArr2.length - 1];
                } else {
                    int i11 = i10 - 1;
                    float f10 = fArr2[i11];
                    iG = com.bumptech.glide.d.g(iArr2[i11], iArr2[i10], (f2 - f10) / (fArr2[i10] - f10));
                }
            }
            iArr[i7] = iG;
        }
        return new c(fArr, iArr);
    }
}
