package l1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f6880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f6881b;

    public c(float[] fArr, int[] iArr) {
        this.f6880a = fArr;
        this.f6881b = iArr;
    }

    public final void a(c cVar) {
        int i7 = 0;
        while (true) {
            int[] iArr = cVar.f6881b;
            if (i7 >= iArr.length) {
                return;
            }
            this.f6880a[i7] = cVar.f6880a[i7];
            this.f6881b[i7] = iArr[i7];
            i7++;
        }
    }

    public final c b(float[] fArr) {
        int iE;
        int[] iArr = new int[fArr.length];
        for (int i7 = 0; i7 < fArr.length; i7++) {
            float f2 = fArr[i7];
            float[] fArr2 = this.f6880a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f2);
            int[] iArr2 = this.f6881b;
            if (iBinarySearch >= 0) {
                iE = iArr2[iBinarySearch];
            } else {
                int i10 = -(iBinarySearch + 1);
                if (i10 == 0) {
                    iE = iArr2[0];
                } else if (i10 == iArr2.length - 1) {
                    iE = iArr2[iArr2.length - 1];
                } else {
                    int i11 = i10 - 1;
                    float f10 = fArr2[i11];
                    iE = com.bumptech.glide.c.e(iArr2[i11], iArr2[i10], (f2 - f10) / (fArr2[i10] - f10));
                }
            }
            iArr[i7] = iE;
        }
        return new c(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (Arrays.equals(this.f6880a, cVar.f6880a) && Arrays.equals(this.f6881b, cVar.f6881b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6881b) + (Arrays.hashCode(this.f6880a) * 31);
    }
}
