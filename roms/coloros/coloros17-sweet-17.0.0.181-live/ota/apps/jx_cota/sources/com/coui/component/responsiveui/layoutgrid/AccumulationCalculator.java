package com.coui.component.responsiveui.layoutgrid;

import com.bumptech.glide.c;
import com.coui.component.responsiveui.unit.Dp;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class AccumulationCalculator implements IColumnsWidthCalculator {
    @Override // com.coui.component.responsiveui.layoutgrid.IColumnsWidthCalculator
    public Dp[] calculate(Dp dp, Dp dp2, Dp dp3, int i7) {
        i.e(dp, "layoutGridWidth");
        i.e(dp2, "margin");
        i.e(dp3, "gutter");
        Dp[] dpArr = new Dp[i7];
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            dpArr[i11] = new Dp(0.0f);
        }
        int i12 = i7 - 1;
        float f2 = i12;
        if ((((double) dp2.getValue()) * 2.0d) + ((double) (dp3.getValue() * f2)) <= dp.getValue()) {
            double value = ((((double) dp.getValue()) - (((double) dp2.getValue()) * 2.0d)) - ((double) (dp3.getValue() * f2))) / ((double) i7);
            if (i12 >= 0) {
                double d = 0.0d;
                while (true) {
                    int i13 = i10 + 1;
                    int iQ = c.q((((double) i13) * value) - d);
                    dpArr[i10] = new Dp(iQ);
                    d += (double) iQ;
                    if (i10 == i12) {
                        break;
                    }
                    i10 = i13;
                }
            }
        }
        return dpArr;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.IColumnsWidthCalculator
    public int[] calculate(int i7, int i10, int i11, int i12) {
        int[] iArr = new int[i12];
        int i13 = i12 - 1;
        double d = i11 * i13;
        double d2 = ((double) i10) * 2.0d;
        double d9 = i7;
        if (d + d2 <= d9) {
            double d10 = ((d9 - d2) - d) / ((double) i12);
            if (i13 >= 0) {
                double d11 = 0.0d;
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    int iQ = c.q((((double) i15) * d10) - d11);
                    iArr[i14] = iQ;
                    d11 += (double) iQ;
                    if (i14 == i13) {
                        break;
                    }
                    i14 = i15;
                }
            }
        }
        return iArr;
    }
}
