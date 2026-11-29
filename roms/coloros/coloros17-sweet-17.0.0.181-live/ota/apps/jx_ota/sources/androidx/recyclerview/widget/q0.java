package androidx.recyclerview.widget;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f3) {
        float f10 = f3 - 1.0f;
        return (f10 * f10 * f10 * f10 * f10) + 1.0f;
    }
}
