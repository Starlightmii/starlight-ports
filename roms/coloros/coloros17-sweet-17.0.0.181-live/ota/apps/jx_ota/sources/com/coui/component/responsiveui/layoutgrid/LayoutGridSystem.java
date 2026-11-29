package com.coui.component.responsiveui.layoutgrid;

import android.content.Context;
import android.util.Log;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.support.responsiveui.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\tJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/LayoutGridSystem;", "Lcom/coui/component/responsiveui/layoutgrid/ILayoutGrid;", "Landroid/content/Context;", "context", "Lcom/coui/component/responsiveui/window/WindowSizeClass;", "windowSizeClass", "", "windowWidth", "<init>", "(Landroid/content/Context;Lcom/coui/component/responsiveui/window/WindowSizeClass;I)V", "layoutGridWindowWidth", "()I", "columnCount", "", "columnWidth", "()[I", "", "allColumnWidth", "()[[I", "allMargin", "margin", "gutter", "fromColumnIndex", "toColumnIndex", Fields.WIDTH_FIELD, "(II)I", "Lcom/coui/component/responsiveui/layoutgrid/MarginType;", "marginType", "chooseMargin", "(Lcom/coui/component/responsiveui/layoutgrid/MarginType;)Lcom/coui/component/responsiveui/layoutgrid/ILayoutGrid;", "Lkotlin/n;", "rebuild", "", "toString", "()Ljava/lang/String;", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LayoutGridSystem implements ILayoutGrid {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f4865g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f4866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4867b;
    public int c;
    public LayoutGrid d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MarginType f4868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AccumulationCalculator f4869f;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4865g = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("LayoutGridSystem", 3);
    }

    public LayoutGridSystem(Context context, WindowSizeClass windowSizeClass, int i9) {
        j.g(context, "context");
        j.g(windowSizeClass, "windowSizeClass");
        this.f4866a = new int[MarginType.values().length];
        this.f4868e = MarginType.MARGIN_LARGE;
        this.f4869f = new AccumulationCalculator();
        rebuild(context, windowSizeClass, i9);
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[][] allColumnWidth() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getColumnsWidth();
        }
        j.n("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[] allMargin() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getMargin();
        }
        j.n("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public ILayoutGrid chooseMargin(MarginType marginType) {
        j.g(marginType, "marginType");
        this.f4868e = marginType;
        return this;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int columnCount() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getColumnCount();
        }
        j.n("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int[] columnWidth() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getColumnsWidth()[this.f4868e.ordinal()];
        }
        j.n("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int gutter() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getGutter();
        }
        j.n("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    /* JADX INFO: renamed from: layoutGridWindowWidth, reason: from getter */
    public int getC() {
        return this.c;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int margin() {
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            return layoutGrid.getMargin()[this.f4868e.ordinal()];
        }
        j.n("layoutGrid");
        throw null;
    }

    public final void rebuild(Context context, WindowSizeClass windowSizeClass, int windowWidth) {
        int[] iArr;
        j.g(context, "context");
        j.g(windowSizeClass, "windowSizeClass");
        MarginType[] marginTypeArrValues = MarginType.values();
        int length = marginTypeArrValues.length;
        int i9 = 0;
        while (true) {
            iArr = this.f4866a;
            if (i9 >= length) {
                break;
            }
            MarginType marginType = marginTypeArrValues[i9];
            int iOrdinal = marginType.ordinal();
            WindowTotalSizeClass windowTotalSizeClass = windowSizeClass.getWindowTotalSizeClass();
            iArr[iOrdinal] = j.b(windowTotalSizeClass, WindowTotalSizeClass.Compact) ? context.getResources().getDimensionPixelSize(marginType.getResId()[0]) : j.b(windowTotalSizeClass, WindowTotalSizeClass.Expanded) ? context.getResources().getDimensionPixelSize(marginType.getResId()[2]) : context.getResources().getDimensionPixelSize(marginType.getResId()[1]);
            i9++;
        }
        this.f4867b = j.b(windowSizeClass.getWindowTotalSizeClass(), WindowTotalSizeClass.Expanded) ? context.getResources().getDimensionPixelSize(R$dimen.layout_grid_gutter_expanded) : context.getResources().getDimensionPixelSize(R$dimen.layout_grid_gutter);
        this.c = windowWidth;
        WindowTotalSizeClass windowTotalSizeClass2 = windowSizeClass.getWindowTotalSizeClass();
        AccumulationCalculator accumulationCalculator = this.f4869f;
        int i10 = j.b(windowTotalSizeClass2, WindowTotalSizeClass.Compact) ? 4 : j.b(windowTotalSizeClass2, WindowTotalSizeClass.MediumLandScape) ? true : j.b(windowTotalSizeClass2, WindowTotalSizeClass.MediumPortrait) ? true : j.b(windowTotalSizeClass2, WindowTotalSizeClass.MediumSquare) ? true : j.b(windowTotalSizeClass2, WindowTotalSizeClass.ExpandedLandPortrait) ? true : j.b(windowTotalSizeClass2, WindowTotalSizeClass.ExpandedPortrait) ? 8 : 12;
        MarginType[] marginTypeArrValues2 = MarginType.values();
        int length2 = marginTypeArrValues2.length;
        int[][] iArr2 = new int[length2][];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr2[i11] = new int[i10];
        }
        for (MarginType marginType2 : marginTypeArrValues2) {
            iArr2[marginType2.ordinal()] = accumulationCalculator.calculate(this.c, iArr[marginType2.ordinal()], this.f4867b, i10);
        }
        LayoutGrid layoutGrid = new LayoutGrid(i10, iArr2, this.f4867b, iArr);
        if (f4865g) {
            Log.d("LayoutGridSystem", "[calculateLayoutGrid] widthSizeClass: " + windowTotalSizeClass2 + ", layoutGridWindowWidth: " + this.c + ", " + layoutGrid);
        }
        this.d = layoutGrid;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("layout-grid width = ");
        sb2.append(this.c);
        sb2.append(", current margin = ");
        sb2.append(margin());
        sb2.append(", all margin = ");
        sb2.append(allMargin());
        sb2.append(", ");
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid != null) {
            sb2.append(layoutGrid);
            return sb2.toString();
        }
        j.n("layoutGrid");
        throw null;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.ILayoutGrid
    public int width(int fromColumnIndex, int toColumnIndex) {
        int i9 = fromColumnIndex > toColumnIndex ? toColumnIndex : fromColumnIndex;
        if (fromColumnIndex < toColumnIndex) {
            fromColumnIndex = toColumnIndex;
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("column index must not be negative");
        }
        LayoutGrid layoutGrid = this.d;
        if (layoutGrid == null) {
            j.n("layoutGrid");
            throw null;
        }
        if (fromColumnIndex >= layoutGrid.getColumnCount()) {
            StringBuilder sb2 = new StringBuilder("column index must be less than ");
            LayoutGrid layoutGrid2 = this.d;
            if (layoutGrid2 == null) {
                j.n("layoutGrid");
                throw null;
            }
            sb2.append(layoutGrid2.getColumnCount());
            throw new IllegalArgumentException(sb2.toString());
        }
        int i10 = fromColumnIndex - i9;
        LayoutGrid layoutGrid3 = this.d;
        if (layoutGrid3 == null) {
            j.n("layoutGrid");
            throw null;
        }
        int gutter = i10 * layoutGrid3.getGutter();
        if (i9 <= fromColumnIndex) {
            while (true) {
                LayoutGrid layoutGrid4 = this.d;
                if (layoutGrid4 == null) {
                    j.n("layoutGrid");
                    throw null;
                }
                gutter += layoutGrid4.getColumnsWidth()[this.f4868e.ordinal()][i9];
                if (i9 != fromColumnIndex) {
                    i9++;
                }
            }
        }
        return gutter;
    }
}
