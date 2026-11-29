package com.coui.appcompat.toolbar;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class GradientBackgroundDrawable extends Drawable {
    private final float[] alphas;
    private final int baseColor;
    private LinearGradient mGradient;
    private final Paint mPaint;
    private final float[] positions;

    public GradientBackgroundDrawable(int i7, float[] fArr, float[] fArr2) {
        ka.i.e(fArr, "positions");
        ka.i.e(fArr2, "alphas");
        this.baseColor = i7;
        this.positions = fArr;
        this.alphas = fArr2;
        this.mPaint = new Paint(1);
    }

    private final int applyAlphaToColor(int i7, float f2) {
        return (z7.d.d((int) (f2 * 255), 255) << 24) | (i7 & 16777215);
    }

    private final void updateGradient(float f2, float f10) {
        int length = this.positions.length;
        int[] iArr = new int[length];
        for (int i7 = 0; i7 < length; i7++) {
            iArr[i7] = applyAlphaToColor(this.baseColor, this.alphas[i7]);
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, f10, 0.0f, 0.0f, iArr, this.positions, Shader.TileMode.CLAMP);
        this.mGradient = linearGradient;
        this.mPaint.setShader(linearGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ka.i.e(canvas, "canvas");
        Rect bounds = getBounds();
        ka.i.d(bounds, "getBounds(...)");
        if (bounds.isEmpty()) {
            return;
        }
        if (this.mGradient == null) {
            updateGradient(bounds.width(), bounds.height());
        }
        canvas.drawRect(bounds, this.mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        ka.i.e(rect, "bounds");
        super.onBoundsChange(rect);
        if (rect.isEmpty()) {
            return;
        }
        updateGradient(rect.width(), rect.height());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        int iD = z7.d.d(i7, 255);
        if (this.mPaint.getAlpha() == iD) {
            return;
        }
        this.mPaint.setAlpha(iD);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }
}
