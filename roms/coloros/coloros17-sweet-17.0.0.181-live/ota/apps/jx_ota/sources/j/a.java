package j;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f10250b;
    public final RectF c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10251e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f10254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f10255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f10256j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10252f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10253g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f10257k = PorterDuff.Mode.SRC_IN;

    public a(ColorStateList colorStateList, float f3) {
        this.f10249a = f3;
        Paint paint = new Paint(5);
        this.f10250b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f10254h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f10254h.getDefaultColor()));
        this.c = new RectF();
        this.d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.d;
        rect2.set(rect);
        if (this.f10252f) {
            rect2.inset((int) Math.ceil(b.a(this.f10251e, this.f10249a, this.f10253g)), (int) Math.ceil(b.b(this.f10251e, this.f10249a, this.f10253g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f10250b;
        if (this.f10255i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f10255i);
            z10 = true;
        }
        RectF rectF = this.c;
        float f3 = this.f10249a;
        canvas.drawRoundRect(rectF, f3, f3, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.d, this.f10249a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f10256j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f10254h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f10254h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f10250b;
        boolean z10 = colorForState != paint.getColor();
        if (z10) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f10256j;
        if (colorStateList2 == null || (mode = this.f10257k) == null) {
            return z10;
        }
        this.f10255i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f10250b.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f10250b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f10256j = colorStateList;
        this.f10255i = a(colorStateList, this.f10257k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f10257k = mode;
        this.f10255i = a(this.f10256j, mode);
        invalidateSelf();
    }
}
