package com.oplus.systemui.plugins.seedling.util;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Drawable {
    public final int a;
    public final int b;
    public final int c;
    public final Triple d;
    public final Paint e;
    public final Path f;
    public LinearGradient g;

    public d(int i, int i2, int i3, Triple cornerConfig) {
        Intrinsics.checkNotNullParameter(cornerConfig, "cornerConfig");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = cornerConfig;
        this.e = new Paint(1);
        this.f = new Path();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LinearGradient linearGradient = this.g;
        if (linearGradient == null || getBounds().isEmpty()) {
            return;
        }
        Path path = this.f;
        com.oplus.systemui.plugins.common.util.k.a(path, getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, this.d);
        if (path.isEmpty()) {
            return;
        }
        Paint paint = this.e;
        paint.setShader(linearGradient);
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            canvas.drawRect(getBounds(), paint);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        if (bounds.isEmpty()) {
            this.g = null;
            return;
        }
        float f = bounds.left;
        this.g = new LinearGradient(f, bounds.top, f, bounds.bottom, new int[]{this.a, this.b, this.c}, new float[]{0.0f, 0.0f, 1.0f}, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.e.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.e.setColorFilter(colorFilter);
    }
}
