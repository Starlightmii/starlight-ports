package com.oplus.systemui.plugins.r8;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Eb {
    public final float[] a;
    public final int[] b;

    public Eb(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public final void a(Eb eb) {
        int i = 0;
        while (true) {
            int[] iArr = eb.b;
            if (i >= iArr.length) {
                return;
            }
            this.a[i] = eb.a[i];
            this.b[i] = iArr[i];
            i++;
        }
    }

    public final Eb b(float[] fArr) {
        int iP;
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            float f = fArr[i];
            float[] fArr2 = this.a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.b;
            if (iBinarySearch >= 0) {
                iP = iArr2[iBinarySearch];
            } else {
                int i2 = -(iBinarySearch + 1);
                if (i2 == 0) {
                    iP = iArr2[0];
                } else if (i2 == iArr2.length - 1) {
                    iP = iArr2[iArr2.length - 1];
                } else {
                    int i3 = i2 - 1;
                    float f2 = fArr2[i3];
                    iP = AbstractC0324kl.p((f - f2) / (fArr2[i2] - f2), iArr2[i3], iArr2[i2]);
                }
            }
            iArr[i] = iP;
        }
        return new Eb(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Eb.class == obj.getClass()) {
            Eb eb = (Eb) obj;
            if (Arrays.equals(this.a, eb.a) && Arrays.equals(this.b, eb.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31);
    }
}
