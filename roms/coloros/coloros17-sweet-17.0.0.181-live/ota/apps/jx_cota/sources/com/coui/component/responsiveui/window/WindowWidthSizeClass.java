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
public final class WindowWidthSizeClass {
    public static final WindowWidthSizeClass Compact;
    public static final Companion Companion = new Companion(null);
    public static final WindowWidthSizeClass Expanded;
    public static final WindowWidthSizeClass Medium;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f4186b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4187a;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4186b = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowSizeClass", 3);
        Compact = new WindowWidthSizeClass("Compact");
        Medium = new WindowWidthSizeClass("Medium");
        Expanded = new WindowWidthSizeClass("Expanded");
    }

    public WindowWidthSizeClass(String str) {
        this.f4187a = str;
    }

    public String toString() {
        return c.q(new StringBuilder(), this.f4187a, " window base-width");
    }

    public static final class Companion {
        public Companion(f fVar) {
        }

        public final WindowWidthSizeClass _hide_fromWidth(float f2) {
            if (f2 < Breakpoints.BP_MEDIUM_WINDOW_BASE_WIDTH.getValue()) {
                return WindowWidthSizeClass.Compact;
            }
            return f2 < Breakpoints.BP_EXPANDED_WINDOW_BASE_WIDTH.getValue() ? WindowWidthSizeClass.Medium : WindowWidthSizeClass.Expanded;
        }

        public final WindowWidthSizeClass fromWidth(Dp dp) {
            i.e(dp, "width");
            if (WindowWidthSizeClass.f4186b) {
                Log.d("WindowWidthSizeClass", "[fromWidth] width : " + dp);
            }
            if (dp.getValue() >= 0.0f) {
                return _hide_fromWidth(dp.getValue());
            }
            Log.e("WindowWidthSizeClass", "width :" + dp.getValue() + " and Build.VERSION.SDK_INT:" + Build.VERSION.SDK_INT);
            return WindowWidthSizeClass.Compact;
        }

        public final WindowWidthSizeClass fromWidth(Context context, int i7) {
            i.e(context, "context");
            if (WindowWidthSizeClass.f4186b) {
                Log.d("WindowWidthSizeClass", "[fromWidth] width : " + i7 + " pixel");
            }
            if (i7 < 0) {
                StringBuilder sbS = c.s("width :", i7, " and Build.VERSION.SDK_INT:");
                sbS.append(Build.VERSION.SDK_INT);
                Log.e("WindowWidthSizeClass", sbS.toString());
                return WindowWidthSizeClass.Compact;
            }
            return _hide_fromWidth(i7 / context.getResources().getDisplayMetrics().density);
        }
    }
}
