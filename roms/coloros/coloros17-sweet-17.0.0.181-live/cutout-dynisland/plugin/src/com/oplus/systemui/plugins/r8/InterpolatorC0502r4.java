package com.oplus.systemui.plugins.r8;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.r4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class InterpolatorC0502r4 implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }
}
