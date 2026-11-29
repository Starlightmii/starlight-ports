package com.oplus.systemui.plugins.seedling.util;

import android.graphics.RectF;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final boolean a = SystemProperties.getBoolean("ro.oplus.display.notch_support", false);

    static {
        new RectF(337.0f, 0.0f, 383.0f, 64.0f);
    }
}
