package com.coui.component.responsiveui.window;

import a0.c;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.breakpoints.Breakpoints;
import com.coui.component.responsiveui.unit.Dp;
import ka.f;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class WindowTotalSizeClass {
    public static final WindowTotalSizeClass Compact;
    public static final Companion Companion = new Companion(null);
    public static final WindowTotalSizeClass Expanded;
    public static final WindowTotalSizeClass ExpandedLandPortrait;
    public static final WindowTotalSizeClass ExpandedPortrait;
    public static final WindowTotalSizeClass MediumLandScape;
    public static final WindowTotalSizeClass MediumPortrait;
    public static final WindowTotalSizeClass MediumSquare;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f4184b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4185a;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4184b = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowSizeClass", 3);
        Compact = new WindowTotalSizeClass("Compact");
        MediumLandScape = new WindowTotalSizeClass("MediumLandScape");
        MediumSquare = new WindowTotalSizeClass("MediumSquare");
        MediumPortrait = new WindowTotalSizeClass("MediumPortrait");
        Expanded = new WindowTotalSizeClass("Expanded");
        ExpandedLandPortrait = new WindowTotalSizeClass("ExpandedLandPortrait");
        ExpandedPortrait = new WindowTotalSizeClass("ExpandedPortrait");
    }

    public WindowTotalSizeClass(String str) {
        this.f4185a = str;
    }

    public String toString() {
        return c.q(new StringBuilder(), this.f4185a, " window base-total");
    }

    public static final class Companion {
        public Companion(f fVar) {
        }

        public static WindowTotalSizeClass a(float f2, float f10) {
            WindowWidthSizeClass windowWidthSizeClass_hide_fromWidth = WindowWidthSizeClass.Companion._hide_fromWidth(f2);
            if (i.a(windowWidthSizeClass_hide_fromWidth, WindowWidthSizeClass.Compact)) {
                return WindowTotalSizeClass.Compact;
            }
            if (i.a(windowWidthSizeClass_hide_fromWidth, WindowWidthSizeClass.Medium)) {
                WindowHeightSizeClass windowHeightSizeClass_hide_fromHeight = WindowHeightSizeClass.Companion._hide_fromHeight(f10);
                if (i.a(windowHeightSizeClass_hide_fromHeight, WindowHeightSizeClass.Compact)) {
                    return WindowTotalSizeClass.MediumLandScape;
                }
                return i.a(windowHeightSizeClass_hide_fromHeight, WindowHeightSizeClass.Medium) ? WindowTotalSizeClass.MediumSquare : WindowTotalSizeClass.MediumPortrait;
            }
            WindowHeightSizeClass windowHeightSizeClass_hide_fromHeight2 = WindowHeightSizeClass.Companion._hide_fromHeight(f10);
            if (i.a(windowHeightSizeClass_hide_fromHeight2, WindowHeightSizeClass.Compact)) {
                return WindowTotalSizeClass.ExpandedLandPortrait;
            }
            if (i.a(windowHeightSizeClass_hide_fromHeight2, WindowHeightSizeClass.Medium)) {
                return WindowTotalSizeClass.Expanded;
            }
            return (f10 <= f2 || f2 >= Breakpoints.BP_EXPANDED_WINDOW_MAXIMUM_WIDTH.getValue()) ? WindowTotalSizeClass.Expanded : WindowTotalSizeClass.ExpandedPortrait;
        }

        public final WindowTotalSizeClass fromWidthAndHeight(Dp dp, Dp dp2) {
            i.e(dp, "width");
            i.e(dp2, "height");
            if (WindowTotalSizeClass.f4184b) {
                Log.d("WindowHeightSizeClass", "[fromWidthAndHeight] width : " + dp + ", height : " + dp2);
            }
            if (dp.getValue() >= 0.0f && dp2.getValue() >= 0.0f) {
                return a(dp.getValue(), dp2.getValue());
            }
            Log.e("WindowHeightSizeClass", "width :" + dp.getValue() + " height :" + dp2.getValue() + " and Build.VERSION.SDK_INT:" + Build.VERSION.SDK_INT);
            return WindowTotalSizeClass.Compact;
        }

        public final WindowTotalSizeClass fromWidthAndHeight(Context context, int i7, int i10) {
            i.e(context, "context");
            if (WindowTotalSizeClass.f4184b) {
                Log.d("WindowHeightSizeClass", "[fromWidthAndHeight] width : " + i7 + " pixel, height : " + i10 + " pixel");
            }
            if (i7 >= 0 && i10 >= 0) {
                float f2 = context.getResources().getDisplayMetrics().density;
                return a(i7 / f2, i10 / f2);
            }
            StringBuilder sbR = c.r("width :", i7, i10, " height :", " and Build.VERSION.SDK_INT:");
            sbR.append(Build.VERSION.SDK_INT);
            Log.e("WindowHeightSizeClass", sbR.toString());
            return WindowTotalSizeClass.Compact;
        }
    }
}
