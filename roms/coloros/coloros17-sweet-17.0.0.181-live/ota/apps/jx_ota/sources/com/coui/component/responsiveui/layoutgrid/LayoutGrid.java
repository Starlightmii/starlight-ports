package com.coui.component.responsiveui.layoutgrid;

import dc.a;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.k;
import kotlin.collections.l;
import kotlin.jvm.internal.j;
import kotlin.text.o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J>\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010 R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010 R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/LayoutGrid;", "", "", "columnCount", "", "", "columnsWidth", "gutter", "margin", "<init>", "(I[[II[I)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "component1", "component2", "()[[I", "component3", "component4", "()[I", "copy", "(I[[II[I)Lcom/coui/component/responsiveui/layoutgrid/LayoutGrid;", "a", "I", "getColumnCount", "setColumnCount", "(I)V", "b", "[[I", "getColumnsWidth", "setColumnsWidth", "([[I)V", "c", "getGutter", "setGutter", "d", "[I", "getMargin", "setMargin", "([I)V", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class LayoutGrid {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int columnCount;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int[][] columnsWidth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int gutter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int[] margin;

    public LayoutGrid(int i9, int[][] columnsWidth, int i10, int[] margin) {
        j.g(columnsWidth, "columnsWidth");
        j.g(margin, "margin");
        this.columnCount = i9;
        this.columnsWidth = columnsWidth;
        this.gutter = i10;
        this.margin = margin;
    }

    public static /* synthetic */ LayoutGrid copy$default(LayoutGrid layoutGrid, int i9, int[][] iArr, int i10, int[] iArr2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = layoutGrid.columnCount;
        }
        if ((i11 & 2) != 0) {
            iArr = layoutGrid.columnsWidth;
        }
        if ((i11 & 4) != 0) {
            i10 = layoutGrid.gutter;
        }
        if ((i11 & 8) != 0) {
            iArr2 = layoutGrid.margin;
        }
        return layoutGrid.copy(i9, iArr, i10, iArr2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getColumnCount() {
        return this.columnCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int[][] getColumnsWidth() {
        return this.columnsWidth;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getGutter() {
        return this.gutter;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int[] getMargin() {
        return this.margin;
    }

    public final LayoutGrid copy(int columnCount, int[][] columnsWidth, int gutter, int[] margin) {
        j.g(columnsWidth, "columnsWidth");
        j.g(margin, "margin");
        return new LayoutGrid(columnCount, columnsWidth, gutter, margin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!LayoutGrid.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        j.e(other, "null cannot be cast to non-null type com.coui.component.responsiveui.layoutgrid.LayoutGrid");
        LayoutGrid layoutGrid = (LayoutGrid) other;
        return this.columnCount == layoutGrid.columnCount && k.K(this.columnsWidth, layoutGrid.columnsWidth) && this.gutter == layoutGrid.gutter && Arrays.equals(this.margin, layoutGrid.margin);
    }

    public final int getColumnCount() {
        return this.columnCount;
    }

    public final int[][] getColumnsWidth() {
        return this.columnsWidth;
    }

    public final int getGutter() {
        return this.gutter;
    }

    public final int[] getMargin() {
        return this.margin;
    }

    public int hashCode() {
        return Arrays.hashCode(this.margin) + ((((Arrays.deepHashCode(this.columnsWidth) + (this.columnCount * 31)) * 31) + this.gutter) * 31);
    }

    public final void setColumnCount(int i9) {
        this.columnCount = i9;
    }

    public final void setColumnsWidth(int[][] iArr) {
        j.g(iArr, "<set-?>");
        this.columnsWidth = iArr;
    }

    public final void setGutter(int i9) {
        this.gutter = i9;
    }

    public final void setMargin(int[] iArr) {
        j.g(iArr, "<set-?>");
        this.margin = iArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(a.h(new StringBuilder("[LayoutGrid] columnCount = "), this.columnCount, ", "));
        stringBuffer.append("gutter = " + this.gutter + ", ");
        StringBuilder sb2 = new StringBuilder("margins = ");
        int[] iArr = this.margin;
        j.g(iArr, "<this>");
        sb2.append(new l(iArr));
        sb2.append(", ");
        stringBuffer.append(sb2.toString());
        stringBuffer.append("columnWidth = [");
        for (int[] iArr2 : this.columnsWidth) {
            j.g(iArr2, "<this>");
            stringBuffer.append(new l(iArr2).toString());
            stringBuffer.append(", ");
        }
        stringBuffer.delete(o.b0(stringBuffer) - 1, o.b0(stringBuffer) + 1);
        stringBuffer.append("]");
        String string = stringBuffer.toString();
        j.f(string, "toString(...)");
        return string;
    }
}
