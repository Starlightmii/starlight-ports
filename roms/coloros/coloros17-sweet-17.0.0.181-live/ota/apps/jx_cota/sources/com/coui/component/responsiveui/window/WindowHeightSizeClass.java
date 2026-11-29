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
public final class WindowHeightSizeClass {
    public static final WindowHeightSizeClass Compact;
    public static final Companion Companion = new Companion(null);
    public static final WindowHeightSizeClass Expanded;
    public static final WindowHeightSizeClass Medium;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f4179b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4180a;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4179b = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowSizeClass", 3);
        Compact = new WindowHeightSizeClass("Compact");
        Medium = new WindowHeightSizeClass("Medium");
        Expanded = new WindowHeightSizeClass("Expanded");
    }

    public WindowHeightSizeClass(String str) {
        this.f4180a = str;
    }

    public String toString() {
        return c.q(new StringBuilder(), this.f4180a, " window base-height");
    }

    public static final class Companion {
        public Companion(f fVar) {
        }

        public final WindowHeightSizeClass _hide_fromHeight(float f2) {
            if (f2 < Breakpoints.BP_MEDIUM_WINDOW_BASE_HEIGHT.getValue()) {
                return WindowHeightSizeClass.Compact;
            }
            return f2 < Breakpoints.BP_EXPANDED_WINDOW_BASE_HEIGHT.getValue() ? WindowHeightSizeClass.Medium : WindowHeightSizeClass.Expanded;
        }

        public final WindowHeightSizeClass fromHeight(Dp dp) {
            i.e(dp, "height");
            if (WindowHeightSizeClass.f4179b) {
                Log.d("WindowHeightSizeClass", "[fromHeight] height : " + dp);
            }
            if (dp.getValue() >= 0.0f) {
                return _hide_fromHeight(dp.getValue());
            }
            Log.e("WindowHeightSizeClass", "height :" + dp.getValue() + " and Build.VERSION.SDK_INT:" + Build.VERSION.SDK_INT);
            return WindowHeightSizeClass.Compact;
        }

        public final WindowHeightSizeClass fromHeight(Context context, int i7) {
            i.e(context, "context");
            if (WindowHeightSizeClass.f4179b) {
                Log.d("WindowHeightSizeClass", "[fromHeight] height : " + i7 + " pixel");
            }
            if (i7 < 0) {
                StringBuilder sbS = c.s("height :", i7, " and Build.VERSION.SDK_INT:");
                sbS.append(Build.VERSION.SDK_INT);
                Log.e("WindowHeightSizeClass", sbS.toString());
                return WindowHeightSizeClass.Compact;
            }
            return _hide_fromHeight(i7 / context.getResources().getDisplayMetrics().density);
        }
    }
}
