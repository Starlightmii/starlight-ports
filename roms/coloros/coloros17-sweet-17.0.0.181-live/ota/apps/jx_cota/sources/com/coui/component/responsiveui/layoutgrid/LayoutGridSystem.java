package com.coui.component.responsiveui.layoutgrid;

import android.content.Context;
import android.util.Log;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.support.responsiveui.R$dimen;
import ka.f;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutGridSystem implements ILayoutGrid {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f4141g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f4142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4144c;
    public LayoutGrid d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MarginType f4145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AccumulationCalculator f4146f;

    public static final class Companion {
        public Companion(f fVar) {
        }
    }

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4141g = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("LayoutGridSystem", 3);
    }

    public LayoutGridSystem(Context context, WindowSizeClass windowSizeClass, int i7) {
        i.e(context, "context");
        i.e(windowSizeClass, "windowSizeClass");
        this.f4142a = new int[MarginType.values().length];
        this.f4145e = MarginType.MARGIN_LARGE;
        this.f4146f = new AccumulationCalculator();
        rebuild(context, windowSizeClass, i7);
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[][] allColumnWidth() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getColumnsWidth();
        }
        i.h("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[] allMargin() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getMargin();
        }
        i.h("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public ILayoutGrid chooseMargin(MarginType marginType) {
        i.e(marginType, "marginType");
        this.f4145e = marginType;
        return this;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int columnCount() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getColumnCount();
        }
        i.h("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[] columnWidth() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getColumnsWidth()[this.f4145e.ordinal()];
        }
        i.h("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int gutter() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getGutter();
        }
        i.h("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int layoutGridWindowWidth() {
        return this.f4144c;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int margin() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getMargin()[this.f4145e.ordinal()];
        }
        i.h("layoutGrid");
        throw null;
    }

    public final void rebuild(Context context, WindowSizeClass windowSizeClass, int i7) {
        int[] iArr;
        i.e(context, "context");
        i.e(windowSizeClass, "windowSizeClass");
        MarginType[] marginTypeArrValues = MarginType.values();
        int length = marginTypeArrValues.length;
        int i10 = 0;
        while (true) {
            iArr = this.f4142a;
            if (i10 >= length) {
                break;
            }
            MarginType marginType = marginTypeArrValues[i10];
            int iOrdinal = marginType.ordinal();
            WindowTotalSizeClass windowTotalSizeClass = windowSizeClass.getWindowTotalSizeClass();
            iArr[iOrdinal] = i.a(windowTotalSizeClass, WindowTotalSizeClass.Compact) ? context.getResources().getDimensionPixelSize(marginType.resId()[0]) : i.a(windowTotalSizeClass, WindowTotalSizeClass.Expanded) ? context.getResources().getDimensionPixelSize(marginType.resId()[2]) : context.getResources().getDimensionPixelSize(marginType.resId()[1]);
            i10++;
        }
        this.f4143b = i.a(windowSizeClass.getWindowTotalSizeClass(), WindowTotalSizeClass.Expanded) ? context.getResources().getDimensionPixelSize(R$dimen.layout_grid_gutter_expanded) : context.getResources().getDimensionPixelSize(R$dimen.layout_grid_gutter);
        this.f4144c = i7;
        WindowTotalSizeClass windowTotalSizeClass2 = windowSizeClass.getWindowTotalSizeClass();
        AccumulationCalculator accumulationCalculator = this.f4146f;
        int i11 = i.a(windowTotalSizeClass2, WindowTotalSizeClass.Compact) ? 4 : i.a(windowTotalSizeClass2, WindowTotalSizeClass.MediumLandScape) ? true : i.a(windowTotalSizeClass2, WindowTotalSizeClass.MediumPortrait) ? true : i.a(windowTotalSizeClass2, WindowTotalSizeClass.MediumSquare) ? true : i.a(windowTotalSizeClass2, WindowTotalSizeClass.ExpandedLandPortrait) ? true : i.a(windowTotalSizeClass2, WindowTotalSizeClass.ExpandedPortrait) ? 8 : 12;
        MarginType[] marginTypeArrValues2 = MarginType.values();
        int length2 = marginTypeArrValues2.length;
        int[][] iArr2 = new int[length2][];
        for (int i12 = 0; i12 < length2; i12++) {
            iArr2[i12] = new int[i11];
        }
        for (MarginType marginType2 : marginTypeArrValues2) {
            iArr2[marginType2.ordinal()] = accumulationCalculator.calculate(this.f4144c, iArr[marginType2.ordinal()], this.f4143b, i11);
        }
        LayoutGrid layoutGrid = new LayoutGrid(i11, iArr2, this.f4143b, iArr);
        if (f4141g) {
            Log.d("LayoutGridSystem", "[calculateLayoutGrid] widthSizeClass: " + windowTotalSizeClass2 + ", layoutGridWindowWidth: " + this.f4144c + ", " + layoutGrid);
        }
        this.d = layoutGrid;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("layout-grid width = ");
        sb.append(this.f4144c);
        sb.append(", current margin = ");
        sb.append(margin());
        sb.append(", all margin = ");
        sb.append(allMargin());
        sb.append(", ");
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            sb.append(layoutGrid);
            return sb.toString();
        }
        i.h("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int width(int i7, int i10) {
        int i11 = i7 > i10 ? i10 : i7;
        if (i7 < i10) {
            i7 = i10;
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("column index must not be negative");
        }
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid == null) {
            i.h("layoutGrid");
            throw null;
        }
        if (i7 >= layoutGrid.getColumnCount()) {
            StringBuilder sb = new StringBuilder("column index must be less than ");
            LayoutGrid layoutGrid2 = this.d;
            if (layoutGrid2 == null) {
                i.h("layoutGrid");
                throw null;
            }
            sb.append(layoutGrid2.getColumnCount());
            throw new IllegalArgumentException(sb.toString());
        }
        int i12 = i7 - i11;
        LayoutGrid layoutGrid3 = this.d;
        if (layoutGrid3 == null) {
            i.h("layoutGrid");
            throw null;
        }
        int gutter = i12 * layoutGrid3.getGutter();
        if (i11 > i7) {
            return gutter;
        }
        while (true) {
            LayoutGrid layoutGrid4 = this.d;
            if (layoutGrid4 == null) {
                i.h("layoutGrid");
                throw null;
            }
            gutter += layoutGrid4.getColumnsWidth()[this.f4145e.ordinal()][i11];
            if (i11 == i7) {
                return gutter;
            }
            i11++;
        }
    }
}
