package com.oplus.systemui.plugins.shared.template.component.module.animator;

import android.view.View;
import android.view.animation.BaseInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.shared.template.component.view.r;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static final PathInterpolator a = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator b = new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f);
    public static final PathInterpolator c = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static final C0057b4 d = new C0057b4(2);
    public static final LinearInterpolator e = new LinearInterpolator();

    public static float a(BaseInterpolator baseInterpolator, long j, long j2, long j3, float f, float f2) {
        if (j <= j2) {
            return f;
        }
        return j >= j2 + j3 ? f2 : o.v(f, f2, baseInterpolator.getInterpolation((j - j2) / j3));
    }

    public static void b(View view) {
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
        view.setClipBounds(null);
        view.setRenderEffect(null);
    }

    public static e c(int i, int i2, int i3) {
        if (i3 == 0) {
            float f = i2;
            return new e(0.0f, -f, 0.0f, f);
        }
        if (i3 == 1) {
            float f2 = i2;
            return new e(0.0f, f2, 0.0f, -f2);
        }
        if (i3 == 2) {
            float f3 = i;
            return new e(-f3, 0.0f, f3, 0.0f);
        }
        if (i3 != 3) {
            float f4 = i2;
            return new e(0.0f, -f4, 0.0f, f4);
        }
        float f5 = i;
        return new e(f5, 0.0f, -f5, 0.0f);
    }

    public static Pair d(r rVar, r rVar2, float f) {
        int width = rVar.getWidth();
        int width2 = rVar2.getWidth();
        if (width < width2) {
            width = width2;
        }
        int height = rVar.getHeight();
        int height2 = rVar2.getHeight();
        if (height < height2) {
            height = height2;
        }
        if (width <= 0 && (width = (int) f) < 1) {
            width = 1;
        }
        if (height <= 0 && (height = (int) f) < 1) {
            height = 1;
        }
        return new Pair(Integer.valueOf(width), Integer.valueOf(height));
    }
}
