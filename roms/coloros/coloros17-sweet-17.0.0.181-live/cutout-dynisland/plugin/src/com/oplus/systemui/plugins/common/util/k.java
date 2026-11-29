package com.oplus.systemui.plugins.common.util;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.view.OplusSmoothRoundedManager;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final void a(Path dest, int i, int i2, int i3, int i4, Triple cornerConfig) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Intrinsics.checkNotNullParameter(cornerConfig, "cornerConfig");
        dest.rewind();
        if (i3 <= i || i4 <= i2) {
            return;
        }
        if (((Number) cornerConfig.d()).intValue() == 2) {
            new OplusPathAdapter(dest, 1).addSmoothRoundRect(i, i2, i3, i4, ((Number) cornerConfig.e()).floatValue(), ((Number) cornerConfig.e()).floatValue(), ((Number) cornerConfig.f()).floatValue(), Path.Direction.CCW);
        } else {
            dest.addRoundRect(new RectF(i, i2, i3, i4), ((Number) cornerConfig.e()).floatValue(), ((Number) cornerConfig.e()).floatValue(), Path.Direction.CW);
        }
    }

    public static final int b() {
        if (OplusSmoothRoundedManager.isSmoothRadiusOn() && a.b()) {
            return 2;
        }
        return a.b() ? 1 : 0;
    }

    public static void c(View view, Rect rect, float f, Triple cornerConfig, int i) {
        if ((i & 8) != 0) {
            f = 1.0f;
        }
        Intrinsics.checkNotNullParameter(cornerConfig, "cornerConfig");
        float f2 = f > 0.0f ? f : 1.0f;
        if (view != null) {
            view.setOutlineProvider(new j(rect, new Triple(cornerConfig.d(), Float.valueOf(((Number) cornerConfig.e()).floatValue() / f2), cornerConfig.f())));
            view.setClipToOutline(true);
            view.invalidateOutline();
        }
    }
}
