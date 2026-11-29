package com.coui.component.responsiveui.layoutgrid;

import java.util.Arrays;
import ka.i;
import okio.a;
import sa.e;
import x9.j;
import x9.k;

/* JADX INFO: loaded from: classes.dex */
final class LayoutGrid {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[][] f4139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4140c;
    public int[] d;

    public LayoutGrid(int i7, int[][] iArr, int i10, int[] iArr2) {
        i.e(iArr, "columnsWidth");
        i.e(iArr2, "margin");
        this.f4138a = i7;
        this.f4139b = iArr;
        this.f4140c = i10;
        this.d = iArr2;
    }

    public static /* synthetic */ LayoutGrid copy$default(LayoutGrid layoutGrid, int i7, int[][] iArr, int i10, int[] iArr2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i7 = layoutGrid.f4138a;
        }
        if ((i11 & 2) != 0) {
            iArr = layoutGrid.f4139b;
        }
        if ((i11 & 4) != 0) {
            i10 = layoutGrid.f4140c;
        }
        if ((i11 & 8) != 0) {
            iArr2 = layoutGrid.d;
        }
        return layoutGrid.copy(i7, iArr, i10, iArr2);
    }

    public final int component1() {
        return this.f4138a;
    }

    public final int[][] component2() {
        return this.f4139b;
    }

    public final int component3() {
        return this.f4140c;
    }

    public final int[] component4() {
        return this.d;
    }

    public final LayoutGrid copy(int i7, int[][] iArr, int i10, int[] iArr2) {
        i.e(iArr, "columnsWidth");
        i.e(iArr2, "margin");
        return new LayoutGrid(i7, iArr, i10, iArr2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!LayoutGrid.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        i.c(obj, "null cannot be cast to non-null type com.coui.component.responsiveui.layoutgrid.LayoutGrid");
        LayoutGrid layoutGrid = (LayoutGrid) obj;
        return this.f4138a == layoutGrid.f4138a && j.A(this.f4139b, layoutGrid.f4139b) && this.f4140c == layoutGrid.f4140c && Arrays.equals(this.d, layoutGrid.d);
    }

    public final int getColumnCount() {
        return this.f4138a;
    }

    public final int[][] getColumnsWidth() {
        return this.f4139b;
    }

    public final int getGutter() {
        return this.f4140c;
    }

    public final int[] getMargin() {
        return this.d;
    }

    public int hashCode() {
        return Arrays.hashCode(this.d) + ((((Arrays.deepHashCode(this.f4139b) + (this.f4138a * 31)) * 31) + this.f4140c) * 31);
    }

    public final void setColumnCount(int i7) {
        this.f4138a = i7;
    }

    public final void setColumnsWidth(int[][] iArr) {
        i.e(iArr, "<set-?>");
        this.f4139b = iArr;
    }

    public final void setGutter(int i7) {
        this.f4140c = i7;
    }

    public final void setMargin(int[] iArr) {
        i.e(iArr, "<set-?>");
        this.d = iArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(a.l(new StringBuilder("[LayoutGrid] columnCount = "), this.f4138a, ", "));
        stringBuffer.append("gutter = " + this.f4140c + ", ");
        stringBuffer.append("margins = " + new k(this.d) + ", ");
        stringBuffer.append("columnWidth = [");
        for (int[] iArr : this.f4139b) {
            i.e(iArr, "<this>");
            stringBuffer.append(new k(iArr).toString());
            stringBuffer.append(", ");
        }
        stringBuffer.delete(e.M(stringBuffer) - 1, e.M(stringBuffer) + 1);
        stringBuffer.append("]");
        String string = stringBuffer.toString();
        i.d(string, "toString(...)");
        return string;
    }
}
