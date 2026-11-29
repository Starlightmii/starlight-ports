package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable {
    public final Drawable a;
    public final BitmapDrawable b;
    public int c;
    public int d;
    public int e;

    public b(Drawable startDrawable, BitmapDrawable endDrawable) {
        Intrinsics.checkNotNullParameter(startDrawable, "startDrawable");
        Intrinsics.checkNotNullParameter(endDrawable, "endDrawable");
        this.a = startDrawable;
        this.b = endDrawable;
        this.d = -1;
        this.e = 1;
    }

    public static void a(Drawable drawable, Rect rect) {
        float f;
        float f2;
        float fWidth = rect.width();
        float fHeight = rect.height();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float f3 = 0.0f;
        if (intrinsicWidth <= 0.0f || intrinsicHeight <= 0.0f) {
            drawable.setBounds(rect);
            return;
        }
        if (intrinsicWidth * fHeight > fWidth * intrinsicHeight) {
            f2 = fHeight / intrinsicHeight;
            f = 0.0f;
            f3 = (fWidth - (intrinsicWidth * f2)) / 2;
        } else {
            float f4 = fWidth / intrinsicWidth;
            f = (fHeight - (intrinsicHeight * f4)) / 2;
            f2 = f4;
        }
        float f5 = f;
        int i = (int) (rect.left + f3);
        int i2 = (int) (rect.top + f5);
        drawable.setBounds(i, i2, (int) ((intrinsicWidth * f2) + i), (int) ((intrinsicHeight * f2) + i2));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        BitmapDrawable bitmapDrawable = this.b;
        Drawable drawable = this.a;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (bounds.isEmpty()) {
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(bounds);
        try {
            drawable.setAlpha(255);
            drawable.draw(canvas);
            int i = this.c;
            if (i > 0) {
                bitmapDrawable.setAlpha(i);
                bitmapDrawable.draw(canvas);
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.c;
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
            return;
        }
        a(this.a, bounds);
        a(this.b, bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        int iE = AbstractC0594uc.e(i, 0, 255);
        if (Math.abs(iE - this.d) >= this.e || iE == 255 || iE == 0) {
            this.c = iE;
            this.d = iE;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
        this.b.setColorFilter(colorFilter);
    }
}
