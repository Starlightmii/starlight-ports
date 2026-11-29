package com.oplus.systemui.plugins.r8;

import android.graphics.Interpolator;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class O4 implements Runnable {
    public static final float[] i = {255.0f};
    public static final float[] j = {0.0f};
    public float[] d;
    public final View e;
    public long g;
    public final Interpolator f = new Interpolator(1, 2);
    public int h = 0;
    public final int b = ViewConfiguration.getScrollDefaultDelay();
    public final int c = ViewConfiguration.getScrollBarFadeDuration();

    public O4(View view) {
        this.e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j2 = this.g;
        View view = this.e;
        if (jCurrentAnimationTimeMillis < j2) {
            if (Math.abs(jCurrentAnimationTimeMillis - j2) >= 50 || view == null) {
                return;
            }
            view.post(this);
            return;
        }
        int i2 = (int) jCurrentAnimationTimeMillis;
        Interpolator interpolator = this.f;
        interpolator.setKeyFrame(0, i2, i);
        interpolator.setKeyFrame(1, i2 + this.c, j);
        this.h = 2;
        view.invalidate();
    }
}
