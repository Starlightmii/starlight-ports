package com.coui.component.responsiveui.layoutgrid;

import com.coui.component.responsiveui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import o9.e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J3\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000bJ(\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/AccumulationCalculator;", "Lcom/coui/component/responsiveui/layoutgrid/IColumnsWidthCalculator;", "()V", "calculate", "", "Lcom/coui/component/responsiveui/unit/Dp;", "layoutGridWidth", "margin", "gutter", "columnCount", "", "(Lcom/coui/component/responsiveui/unit/Dp;Lcom/coui/component/responsiveui/unit/Dp;Lcom/coui/component/responsiveui/unit/Dp;I)[Lcom/coui/component/responsiveui/unit/Dp;", "", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AccumulationCalculator implements IColumnsWidthCalculator {
    @Override // com.coui.component.responsiveui.layoutgrid.IColumnsWidthCalculator
    public Dp[] calculate(Dp layoutGridWidth, Dp margin, Dp gutter, int columnCount) {
        j.g(layoutGridWidth, "layoutGridWidth");
        j.g(margin, "margin");
        j.g(gutter, "gutter");
        Dp[] dpArr = new Dp[columnCount];
        int i9 = 0;
        for (int i10 = 0; i10 < columnCount; i10++) {
            dpArr[i10] = new Dp(0.0f);
        }
        int i11 = columnCount - 1;
        float f3 = i11;
        if ((((double) margin.getValue()) * 2.0d) + ((double) (gutter.getValue() * f3)) > layoutGridWidth.getValue()) {
            return dpArr;
        }
        double value = ((((double) layoutGridWidth.getValue()) - (((double) margin.getValue()) * 2.0d)) - ((double) (gutter.getValue() * f3))) / ((double) columnCount);
        if (i11 >= 0) {
            double d = 0.0d;
            while (true) {
                int i12 = i9 + 1;
                int iZ = e.Z((((double) i12) * value) - d);
                dpArr[i9] = new Dp(iZ);
                d += (double) iZ;
                if (i9 == i11) {
                    break;
                }
                i9 = i12;
            }
        }
        return dpArr;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.IColumnsWidthCalculator
    public int[] calculate(int layoutGridWidth, int margin, int gutter, int columnCount) {
        int[] iArr = new int[columnCount];
        int i9 = columnCount - 1;
        double d = gutter * i9;
        double d10 = ((double) margin) * 2.0d;
        double d11 = layoutGridWidth;
        if (d + d10 > d11) {
            return iArr;
        }
        double d12 = ((d11 - d10) - d) / ((double) columnCount);
        if (i9 >= 0) {
            double d13 = 0.0d;
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                int iZ = e.Z((((double) i11) * d12) - d13);
                iArr[i10] = iZ;
                d13 += (double) iZ;
                if (i10 == i9) {
                    break;
                }
                i10 = i11;
            }
        }
        return iArr;
    }
}
