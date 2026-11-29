package com.oplus.systemui.plugins.seedling.util;

import android.content.Context;
import android.graphics.Color;
import android.util.DisplayMetrics;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final InterfaceC0206ge a = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(6));

    public static final int a(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        float f2 = context.getResources().getDisplayMetrics().density;
        int i = (int) ((f * f2) + 0.5f);
        o.d("CapsuleCard", "CapsuleCardUtil", "dp2px, scale: " + f2 + " px: " + i, null, 8);
        return i;
    }

    public static final int b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimensionPixelSize(R.dimen.offset_between_status_bar_and_card) + g(context);
    }

    public static final int c(Context context, int i, int i2) {
        CapsuleCardUtil$ScreenType capsuleCardUtil$ScreenType;
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = context.getResources().getConfiguration().orientation == 2;
        int i4 = i(context, i);
        int i5 = i(context, i2);
        int iMin = Math.min(i4, i5);
        if (iMin < 600) {
            capsuleCardUtil$ScreenType = CapsuleCardUtil$ScreenType.b;
        } else {
            capsuleCardUtil$ScreenType = iMin < 840 ? CapsuleCardUtil$ScreenType.c : CapsuleCardUtil$ScreenType.d;
        }
        int iOrdinal = capsuleCardUtil$ScreenType.ordinal();
        if (iOrdinal == 0) {
            i3 = z ? 456 : i4 - 32;
        } else {
            if (iOrdinal != 1 && iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = 476;
        }
        StringBuilder sb = new StringBuilder("getCardWidth, ");
        sb.append(i3);
        sb.append("isLandscape:  ");
        sb.append(z);
        sb.append(" screenWidthDp: ");
        com.heytap.log.a.x(sb, i4, " screenHeightDp: ", i5, " screenType: ");
        sb.append(capsuleCardUtil$ScreenType);
        sb.append(" ");
        o.d("CapsuleCard", "CapsuleCardUtil", sb.toString(), null, 8);
        return a(context, i3);
    }

    public static final int d(float f) {
        return Color.argb((int) (f * 255), Color.red(-16777216), Color.green(-16777216), Color.blue(-16777216));
    }

    public static final int e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static Triple f() {
        EntryType cornerEntrance = EntryType.ENTRY_STATUS_BAR;
        Intrinsics.checkNotNullParameter(cornerEntrance, "cornerEntrance");
        int iB = com.oplus.systemui.plugins.common.util.k.b();
        Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
        Float fValueOf = Float.valueOf(0.0f);
        if (pluginCtx == null) {
            return new Triple(0, fValueOf, fValueOf);
        }
        if (iB == 1) {
            return new Triple(Integer.valueOf(iB), Float.valueOf(pluginCtx.getResources().getDimension(R.dimen.round_corner_radius_fluid_cloud)), Float.valueOf(1.1f));
        }
        if (iB != 2) {
            return new Triple(Integer.valueOf(iB), Float.valueOf(pluginCtx.getResources().getDimension(R.dimen.round_corner_radius_fluid_cloud_lite)), fValueOf);
        }
        return new Triple(Integer.valueOf(iB), Float.valueOf(pluginCtx.getResources().getDimension(R.dimen.new_round_corner_radius_statusbar)), Float.valueOf(3.0f));
    }

    public static final int g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static final float h(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        float f = context.getResources().getDisplayMetrics().density;
        if (f == 0.0f) {
            return 0.0f;
        }
        float f2 = i / f;
        o.d("CapsuleCard", "CapsuleCardUtil", "px2dp, scale: " + f + " dp: " + f2, null, 8);
        return f2;
    }

    public static final int i(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        float f2 = context.getResources().getDisplayMetrics().density;
        int i = (int) ((f / f2) + 0.5f);
        o.d("CapsuleCard", "CapsuleCardUtil", "px2dp, scale: " + f2 + " dp: " + i, null, 8);
        return i;
    }

    public static final boolean j(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getResources().getConfiguration().orientation != 2 || context.getDisplay().getRotation() != i || com.oplus.systemui.plugins.common.config.a.d()) {
            return false;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (((Boolean) com.oplus.systemui.plugins.common.config.a.h.getValue()).booleanValue()) {
            return !com.oplus.systemui.plugins.common.config.a.c() || displayMetrics.widthPixels <= 1600 || displayMetrics.heightPixels <= 1600;
        }
        return true;
    }
}
