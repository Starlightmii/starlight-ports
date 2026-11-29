package com.coui.component.responsiveui;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import com.coui.component.responsiveui.layoutgrid.LayoutGridSystem;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.coui.component.responsiveui.proxy.ResponsiveUIProxy;
import com.coui.component.responsiveui.status.WindowStatus;
import com.coui.component.responsiveui.unit.Dp;
import com.coui.component.responsiveui.unit.DpKt;
import com.coui.component.responsiveui.window.LayoutGridWindowSize;
import com.coui.component.responsiveui.window.WindowSizeClass;
import ka.f;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class ResponsiveUIModel {
    public static final Companion Companion = new Companion(null);
    public static final boolean d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutGridWindowSize f4136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ResponsiveUIProxy f4137c;

    public static final class Companion {
        public Companion(f fVar) {
        }
    }

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        d = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("ResponsiveUIModel", 3);
    }

    public ResponsiveUIModel(Context context, LayoutGridWindowSize layoutGridWindowSize) {
        i.e(context, "mContext");
        i.e(layoutGridWindowSize, "mWindowSize");
        this.f4135a = context;
        this.f4136b = layoutGridWindowSize;
        WindowStatus windowStatus = new WindowStatus(context.getResources().getConfiguration().orientation, WindowSizeClass.Companion.calculateFromSize(DpKt.pixel2Dp(this.f4136b.getWidth(), context), DpKt.pixel2Dp(this.f4136b.getHeight(), context)), new LayoutGridWindowSize(this.f4136b));
        LayoutGridSystem layoutGridSystem = new LayoutGridSystem(context, windowStatus.windowSizeClass(), this.f4136b.getWidth());
        if (d) {
            Log.d("ResponsiveUIModel", "[init]: " + windowStatus);
            Log.d("ResponsiveUIModel", "[init]: " + layoutGridSystem);
        }
        this.f4137c = new ResponsiveUIProxy(layoutGridSystem, windowStatus);
    }

    public final int[][] allColumnWidth() {
        return this.f4137c.allColumnWidth();
    }

    public final int[] allMargin() {
        return this.f4137c.allMargin();
    }

    public final int calculateGridWidth(int i7) {
        ResponsiveUIProxy responsiveUIProxy = this.f4137c;
        if (i7 > responsiveUIProxy.columnCount()) {
            if (d) {
                Log.w("ResponsiveUIModel", "calculateGridWidth: requested grid number larger then current grid total number, fill the whole grid");
            }
            i7 = responsiveUIProxy.columnCount();
        }
        int iColumnCount = (responsiveUIProxy.columnCount() - i7) / 2;
        return responsiveUIProxy.width(iColumnCount, (i7 + iColumnCount) - 1);
    }

    public final ResponsiveUIModel chooseMargin(MarginType marginType) {
        i.e(marginType, "marginType");
        this.f4137c.chooseMargin(marginType);
        return this;
    }

    public final int columnCount() {
        return this.f4137c.columnCount();
    }

    public final int[] columnWidth() {
        return this.f4137c.columnWidth();
    }

    public final Context getMContext() {
        return this.f4135a;
    }

    public final LayoutGridWindowSize getMWindowSize() {
        return this.f4136b;
    }

    public final IResponsiveUI getResponsiveUI() {
        return this.f4137c;
    }

    public final int gutter() {
        return this.f4137c.gutter();
    }

    public final LayoutGridWindowSize layoutGridWindowSize() {
        return this.f4137c.layoutGridWindowSize();
    }

    public final int layoutGridWindowWidth() {
        return this.f4137c.layoutGridWindowWidth();
    }

    public final int margin() {
        return this.f4137c.margin();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        i.e(configuration, "newConfig");
        LayoutGridWindowSize layoutGridWindowSize = this.f4136b;
        Dp dp = new Dp(configuration.screenWidthDp);
        Context context = this.f4135a;
        layoutGridWindowSize.setWidth((int) dp.toPixel(context));
        this.f4136b.setHeight((int) new Dp(configuration.screenWidthDp).toPixel(context));
        this.f4137c.rebuild(context, this.f4136b);
    }

    public final ResponsiveUIModel rebuild(LayoutGridWindowSize layoutGridWindowSize) {
        i.e(layoutGridWindowSize, "windowSize");
        this.f4136b = layoutGridWindowSize;
        this.f4137c.rebuild(this.f4135a, layoutGridWindowSize);
        return this;
    }

    public final void setMWindowSize(LayoutGridWindowSize layoutGridWindowSize) {
        i.e(layoutGridWindowSize, "<set-?>");
        this.f4136b = layoutGridWindowSize;
    }

    public final String showLayoutGridInfo() {
        return this.f4137c.showLayoutGridInfo();
    }

    public final String showWindowStatusInfo() {
        return this.f4137c.showWindowStatusInfo();
    }

    public final int width(int i7, int i10) {
        return this.f4137c.width(i7, i10);
    }

    public final int windowOrientation() {
        return this.f4137c.windowOrientation();
    }

    public final WindowSizeClass windowSizeClass() {
        return this.f4137c.windowSizeClass();
    }

    public final ResponsiveUIModel rebuild(float f2, float f10) {
        LayoutGridWindowSize layoutGridWindowSize = this.f4136b;
        Dp dp = new Dp(f2);
        Context context = this.f4135a;
        layoutGridWindowSize.setWidth((int) dp.toPixel(context));
        this.f4136b.setHeight((int) new Dp(f10).toPixel(context));
        this.f4137c.rebuild(context, this.f4136b);
        return this;
    }

    public final ResponsiveUIModel rebuild(int i7, int i10) {
        this.f4136b.setWidth(i7);
        this.f4136b.setHeight(i10);
        this.f4137c.rebuild(this.f4135a, this.f4136b);
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResponsiveUIModel(Context context, float f2, float f10) {
        this(context, new LayoutGridWindowSize(context, new Dp(f2), new Dp(f10)));
        i.e(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResponsiveUIModel(Context context, int i7, int i10) {
        this(context, new LayoutGridWindowSize(i7, i10));
        i.e(context, "context");
    }
}
