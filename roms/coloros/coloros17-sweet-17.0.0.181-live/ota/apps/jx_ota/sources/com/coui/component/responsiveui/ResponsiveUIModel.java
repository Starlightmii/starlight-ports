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
import com.heytap.nearx.tangramconfig.strategy.Fields;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 H2\u00020\u0001:\u0001HB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\fB!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0006\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0015\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0017J\u001d\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001e¢\u0006\u0004\b!\u0010 J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\r¢\u0006\u0004\b+\u0010#J\r\u0010,\u001a\u00020\r¢\u0006\u0004\b,\u0010#J\r\u0010-\u001a\u00020(¢\u0006\u0004\b-\u0010*J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020(0.¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\r¢\u0006\u0004\b1\u0010#J\u001d\u00104\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\r¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\r2\u0006\u00106\u001a\u00020\r¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\r¢\u0006\u0004\b9\u0010#J\r\u0010;\u001a\u00020:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0004¢\u0006\u0004\b=\u0010>R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010>\"\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/coui/component/responsiveui/ResponsiveUIModel;", "", "Landroid/content/Context;", "mContext", "Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "mWindowSize", "<init>", "(Landroid/content/Context;Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;)V", "context", "", "totalWidthDp", "totalHeightDp", "(Landroid/content/Context;FF)V", "", "totalWidthPx", "totalHeightPx", "(Landroid/content/Context;II)V", "Lcom/coui/component/responsiveui/IResponsiveUI;", "getResponsiveUI", "()Lcom/coui/component/responsiveui/IResponsiveUI;", "windowSize", "rebuild", "(Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;)Lcom/coui/component/responsiveui/ResponsiveUIModel;", "(FF)Lcom/coui/component/responsiveui/ResponsiveUIModel;", "(II)Lcom/coui/component/responsiveui/ResponsiveUIModel;", "Landroid/content/res/Configuration;", "newConfig", "Lkotlin/n;", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", "showWindowStatusInfo", "()Ljava/lang/String;", "showLayoutGridInfo", "layoutGridWindowWidth", "()I", "Lcom/coui/component/responsiveui/layoutgrid/MarginType;", "marginType", "chooseMargin", "(Lcom/coui/component/responsiveui/layoutgrid/MarginType;)Lcom/coui/component/responsiveui/ResponsiveUIModel;", "", "allMargin", "()[I", "margin", "columnCount", "columnWidth", "", "allColumnWidth", "()[[I", "gutter", "fromColumnIndex", "toColumnIndex", Fields.WIDTH_FIELD, "(II)I", "gridNumber", "calculateGridWidth", "(I)I", "windowOrientation", "Lcom/coui/component/responsiveui/window/WindowSizeClass;", "windowSizeClass", "()Lcom/coui/component/responsiveui/window/WindowSizeClass;", "layoutGridWindowSize", "()Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "b", "Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "getMWindowSize", "setMWindowSize", "(Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;)V", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ResponsiveUIModel {
    public static final boolean d;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public LayoutGridWindowSize mWindowSize;
    public final ResponsiveUIProxy c;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        d = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("ResponsiveUIModel", 3);
    }

    public ResponsiveUIModel(Context mContext, LayoutGridWindowSize mWindowSize) {
        j.g(mContext, "mContext");
        j.g(mWindowSize, "mWindowSize");
        this.mContext = mContext;
        this.mWindowSize = mWindowSize;
        WindowStatus windowStatus = new WindowStatus(mContext.getResources().getConfiguration().orientation, WindowSizeClass.INSTANCE.calculateFromSize(DpKt.pixel2Dp(this.mWindowSize.getWidth(), mContext), DpKt.pixel2Dp(this.mWindowSize.getHeight(), mContext)), new LayoutGridWindowSize(this.mWindowSize));
        LayoutGridSystem layoutGridSystem = new LayoutGridSystem(mContext, windowStatus.windowSizeClass(), this.mWindowSize.getWidth());
        if (d) {
            Log.d("ResponsiveUIModel", "[init]: " + windowStatus);
            Log.d("ResponsiveUIModel", "[init]: " + layoutGridSystem);
        }
        this.c = new ResponsiveUIProxy(layoutGridSystem, windowStatus);
    }

    public final int[][] allColumnWidth() {
        return this.c.allColumnWidth();
    }

    public final int[] allMargin() {
        return this.c.allMargin();
    }

    public final int calculateGridWidth(int gridNumber) {
        ResponsiveUIProxy responsiveUIProxy = this.c;
        if (gridNumber > responsiveUIProxy.columnCount()) {
            if (d) {
                Log.w("ResponsiveUIModel", "calculateGridWidth: requested grid number larger then current grid total number, fill the whole grid");
            }
            gridNumber = responsiveUIProxy.columnCount();
        }
        int iColumnCount = (responsiveUIProxy.columnCount() - gridNumber) / 2;
        return responsiveUIProxy.width(iColumnCount, (gridNumber + iColumnCount) - 1);
    }

    public final ResponsiveUIModel chooseMargin(MarginType marginType) {
        j.g(marginType, "marginType");
        this.c.chooseMargin(marginType);
        return this;
    }

    public final int columnCount() {
        return this.c.columnCount();
    }

    public final int[] columnWidth() {
        return this.c.columnWidth();
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final LayoutGridWindowSize getMWindowSize() {
        return this.mWindowSize;
    }

    public final IResponsiveUI getResponsiveUI() {
        return this.c;
    }

    public final int gutter() {
        return this.c.gutter();
    }

    public final LayoutGridWindowSize layoutGridWindowSize() {
        return this.c.layoutGridWindowSize();
    }

    public final int layoutGridWindowWidth() {
        return this.c.getC();
    }

    public final int margin() {
        return this.c.margin();
    }

    public final void onConfigurationChanged(Configuration newConfig) {
        j.g(newConfig, "newConfig");
        LayoutGridWindowSize layoutGridWindowSize = this.mWindowSize;
        Dp dp = new Dp(newConfig.screenWidthDp);
        Context context = this.mContext;
        layoutGridWindowSize.setWidth((int) dp.toPixel(context));
        this.mWindowSize.setHeight((int) new Dp(newConfig.screenWidthDp).toPixel(context));
        this.c.rebuild(context, this.mWindowSize);
    }

    public final ResponsiveUIModel rebuild(LayoutGridWindowSize windowSize) {
        j.g(windowSize, "windowSize");
        this.mWindowSize = windowSize;
        this.c.rebuild(this.mContext, windowSize);
        return this;
    }

    public final void setMWindowSize(LayoutGridWindowSize layoutGridWindowSize) {
        j.g(layoutGridWindowSize, "<set-?>");
        this.mWindowSize = layoutGridWindowSize;
    }

    public final String showLayoutGridInfo() {
        return this.c.showLayoutGridInfo();
    }

    public final String showWindowStatusInfo() {
        return this.c.showWindowStatusInfo();
    }

    public final int width(int fromColumnIndex, int toColumnIndex) {
        return this.c.width(fromColumnIndex, toColumnIndex);
    }

    public final int windowOrientation() {
        return this.c.windowOrientation();
    }

    public final WindowSizeClass windowSizeClass() {
        return this.c.windowSizeClass();
    }

    public final ResponsiveUIModel rebuild(float totalWidthDp, float totalHeightDp) {
        LayoutGridWindowSize layoutGridWindowSize = this.mWindowSize;
        Dp dp = new Dp(totalWidthDp);
        Context context = this.mContext;
        layoutGridWindowSize.setWidth((int) dp.toPixel(context));
        this.mWindowSize.setHeight((int) new Dp(totalHeightDp).toPixel(context));
        this.c.rebuild(context, this.mWindowSize);
        return this;
    }

    public final ResponsiveUIModel rebuild(int totalWidthPx, int totalHeightPx) {
        this.mWindowSize.setWidth(totalWidthPx);
        this.mWindowSize.setHeight(totalHeightPx);
        this.c.rebuild(this.mContext, this.mWindowSize);
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResponsiveUIModel(Context context, float f3, float f10) {
        this(context, new LayoutGridWindowSize(context, new Dp(f3), new Dp(f10)));
        j.g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResponsiveUIModel(Context context, int i9, int i10) {
        this(context, new LayoutGridWindowSize(i9, i10));
        j.g(context, "context");
    }
}
