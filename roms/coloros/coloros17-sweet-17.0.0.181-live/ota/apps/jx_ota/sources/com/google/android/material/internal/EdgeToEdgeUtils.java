package com.google.android.material.internal;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.core.view.b1;
import com.oplus.drs.core.rt.c;
import e9.a;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class EdgeToEdgeUtils {
    private static final int EDGE_TO_EDGE_BAR_ALPHA = 128;

    private EdgeToEdgeUtils() {
    }

    public static void applyEdgeToEdge(Window window, boolean z10) {
        applyEdgeToEdge(window, z10, null, null);
    }

    @TargetApi(21)
    private static int getNavigationBarColor(Context context, boolean z10) {
        if (z10) {
            return 0;
        }
        return a.x(context, R.attr.navigationBarColor, -16777216);
    }

    @TargetApi(21)
    private static int getStatusBarColor(Context context, boolean z10) {
        if (z10) {
            return 0;
        }
        return a.x(context, R.attr.statusBarColor, -16777216);
    }

    private static boolean isUsingLightSystemBar(int i9, boolean z10) {
        return a.I(i9) || (i9 == 0 && z10);
    }

    public static void applyEdgeToEdge(Window window, boolean z10, Integer num, Integer num2) {
        boolean z11 = true;
        boolean z12 = num == null || num.intValue() == 0;
        if (num2 != null && num2.intValue() != 0) {
            z11 = false;
        }
        if (z12 || z11) {
            int iX = a.x(window.getContext(), R.attr.colorBackground, -16777216);
            if (z12) {
                num = Integer.valueOf(iX);
            }
            if (z11) {
                num2 = Integer.valueOf(iX);
            }
        }
        b1.a(window, !z10);
        int statusBarColor = getStatusBarColor(window.getContext(), z10);
        int navigationBarColor = getNavigationBarColor(window.getContext(), z10);
        window.setStatusBarColor(statusBarColor);
        window.setNavigationBarColor(navigationBarColor);
        boolean zIsUsingLightSystemBar = isUsingLightSystemBar(statusBarColor, a.I(num.intValue()));
        boolean zIsUsingLightSystemBar2 = isUsingLightSystemBar(navigationBarColor, a.I(num2.intValue()));
        window.getDecorView();
        c cVar = new c(window.getInsetsController());
        cVar.c = window;
        Window window2 = (Window) cVar.c;
        WindowInsetsController windowInsetsController = (WindowInsetsController) cVar.f7520b;
        if (zIsUsingLightSystemBar) {
            if (window2 != null) {
                View decorView = window2.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | Segment.SIZE);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            if (window2 != null) {
                View decorView2 = window2.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
            }
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
        Window window3 = (Window) cVar.c;
        if (zIsUsingLightSystemBar2) {
            if (window3 != null) {
                View decorView3 = window3.getDecorView();
                decorView3.setSystemUiVisibility(decorView3.getSystemUiVisibility() | 16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window3 != null) {
            View decorView4 = window3.getDecorView();
            decorView4.setSystemUiVisibility(decorView4.getSystemUiVisibility() & (-17));
        }
        windowInsetsController.setSystemBarsAppearance(0, 16);
    }
}
