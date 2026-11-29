package com.coui.component.responsiveui.window;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.view.e;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.breakpoints.Breakpoints;
import com.coui.component.responsiveui.unit.Dp;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "", "", "toString", "()Ljava/lang/String;", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WindowTotalSizeClass {
    public static final WindowTotalSizeClass Compact;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final WindowTotalSizeClass Expanded;
    public static final WindowTotalSizeClass ExpandedLandPortrait;
    public static final WindowTotalSizeClass ExpandedPortrait;
    public static final WindowTotalSizeClass MediumLandScape;
    public static final WindowTotalSizeClass MediumPortrait;
    public static final WindowTotalSizeClass MediumSquare;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f4896b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4897a;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4896b = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowSizeClass", 3);
        Compact = new WindowTotalSizeClass("Compact");
        MediumLandScape = new WindowTotalSizeClass("MediumLandScape");
        MediumSquare = new WindowTotalSizeClass("MediumSquare");
        MediumPortrait = new WindowTotalSizeClass("MediumPortrait");
        Expanded = new WindowTotalSizeClass("Expanded");
        ExpandedLandPortrait = new WindowTotalSizeClass("ExpandedLandPortrait");
        ExpandedPortrait = new WindowTotalSizeClass("ExpandedPortrait");
    }

    public WindowTotalSizeClass(String str) {
        this.f4897a = str;
    }

    public String toString() {
        return e.p(new StringBuilder(), this.f4897a, " window base-total");
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\n¢\u0006\u0004\b\u0006\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowTotalSizeClass$Companion;", "", "Lcom/coui/component/responsiveui/unit/Dp;", Fields.WIDTH_FIELD, Fields.HEIGHT_FIELD, "Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "fromWidthAndHeight", "(Lcom/coui/component/responsiveui/unit/Dp;Lcom/coui/component/responsiveui/unit/Dp;)Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "Landroid/content/Context;", "context", "", "(Landroid/content/Context;II)Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "Compact", "Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "", "DEBUG", "Z", "Expanded", "ExpandedLandPortrait", "ExpandedPortrait", "MediumLandScape", "MediumPortrait", "MediumSquare", "", "TAG", "Ljava/lang/String;", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(f fVar) {
        }

        public static WindowTotalSizeClass a(float f3, float f10) {
            WindowWidthSizeClass windowWidthSizeClass_hide_fromWidth = WindowWidthSizeClass.INSTANCE._hide_fromWidth(f3);
            if (j.b(windowWidthSizeClass_hide_fromWidth, WindowWidthSizeClass.Compact)) {
                return WindowTotalSizeClass.Compact;
            }
            if (j.b(windowWidthSizeClass_hide_fromWidth, WindowWidthSizeClass.Medium)) {
                WindowHeightSizeClass windowHeightSizeClass_hide_fromHeight = WindowHeightSizeClass.INSTANCE._hide_fromHeight(f10);
                if (j.b(windowHeightSizeClass_hide_fromHeight, WindowHeightSizeClass.Compact)) {
                    return WindowTotalSizeClass.MediumLandScape;
                }
                return j.b(windowHeightSizeClass_hide_fromHeight, WindowHeightSizeClass.Medium) ? WindowTotalSizeClass.MediumSquare : WindowTotalSizeClass.MediumPortrait;
            }
            WindowHeightSizeClass windowHeightSizeClass_hide_fromHeight2 = WindowHeightSizeClass.INSTANCE._hide_fromHeight(f10);
            if (j.b(windowHeightSizeClass_hide_fromHeight2, WindowHeightSizeClass.Compact)) {
                return WindowTotalSizeClass.ExpandedLandPortrait;
            }
            if (j.b(windowHeightSizeClass_hide_fromHeight2, WindowHeightSizeClass.Medium)) {
                return WindowTotalSizeClass.Expanded;
            }
            return (f10 <= f3 || f3 >= Breakpoints.BP_EXPANDED_WINDOW_MAXIMUM_WIDTH.getValue()) ? WindowTotalSizeClass.Expanded : WindowTotalSizeClass.ExpandedPortrait;
        }

        public final WindowTotalSizeClass fromWidthAndHeight(Dp width, Dp height) {
            j.g(width, "width");
            j.g(height, "height");
            if (WindowTotalSizeClass.f4896b) {
                Log.d("WindowHeightSizeClass", "[fromWidthAndHeight] width : " + width + ", height : " + height);
            }
            if (width.getValue() >= 0.0f && height.getValue() >= 0.0f) {
                return a(width.getValue(), height.getValue());
            }
            Log.e("WindowHeightSizeClass", "width :" + width.getValue() + " height :" + height.getValue() + " and Build.VERSION.SDK_INT:" + Build.VERSION.SDK_INT);
            return WindowTotalSizeClass.Compact;
        }

        public final WindowTotalSizeClass fromWidthAndHeight(Context context, int width, int height) {
            j.g(context, "context");
            if (WindowTotalSizeClass.f4896b) {
                Log.d("WindowHeightSizeClass", "[fromWidthAndHeight] width : " + width + " pixel, height : " + height + " pixel");
            }
            if (width >= 0 && height >= 0) {
                float f3 = context.getResources().getDisplayMetrics().density;
                return a(width / f3, height / f3);
            }
            StringBuilder sbT = e.t("width :", width, " height :", height, " and Build.VERSION.SDK_INT:");
            sbT.append(Build.VERSION.SDK_INT);
            Log.e("WindowHeightSizeClass", sbT.toString());
            return WindowTotalSizeClass.Compact;
        }
    }
}
