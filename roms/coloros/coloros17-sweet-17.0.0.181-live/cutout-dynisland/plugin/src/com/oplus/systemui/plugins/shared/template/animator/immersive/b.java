package com.oplus.systemui.plugins.shared.template.animator.immersive;

import android.content.Context;
import com.oplus.systemui.plugins.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static boolean a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (com.oplus.systemui.plugins.common.config.a.c() && b(context)) {
            return true;
        }
        if (!com.oplus.systemui.plugins.common.config.a.d()) {
            return false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getBoolean(R.bool.config_qs_large_screen);
    }
}
