package q1;

import android.content.Context;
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
import android.view.View;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import o9.e;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f12611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f12612b;
    public float c;
    public final Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f12613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f12614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12615g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f12618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuffColorFilter f12619k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f12620l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12616h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12617i = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f12621m = PorterDuff.Mode.SRC_IN;

    public a(ColorStateList colorStateList, float f3, float f10, float f11) {
        this.f12612b = f3;
        this.c = f10;
        this.f12611a = f11;
        Paint paint = new Paint(5);
        this.d = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f12618j = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f12618j.getDefaultColor()));
        this.f12613e = new RectF();
        this.f12614f = new Rect();
        e.D();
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
        RectF rectF = this.f12613e;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f12614f;
        rect2.set(rect);
        if (this.f12616h) {
            rect2.inset((int) Math.ceil(b.a(this.f12615g, this.f12612b, this.f12617i)), (int) Math.ceil(b.b(this.f12615g, this.f12612b, this.f12617i)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.d;
        if (this.f12619k == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f12619k);
            z10 = true;
        }
        canvas.drawColor(paint.getColor());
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
        int iT = e.t();
        Rect rect = this.f12614f;
        if (iT >= 1 && this.f12611a != 0.0f) {
            OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
            if (s4.a.t() <= 37) {
                oplusOutlineAdapter.setSmoothRoundRect(rect, this.f12611a);
                return;
            }
            Drawable.Callback callback = getCallback();
            Context context = callback instanceof View ? ((View) callback).getContext() : null;
            if (context != null) {
                oplusOutlineAdapter.setSmoothRoundRect(rect, e.s(context, this.f12611a), 3.0f);
                return;
            } else {
                oplusOutlineAdapter.setSmoothRoundRect(rect, this.f12611a);
                return;
            }
        }
        if ((e.t() == 0 && this.f12612b != 0.0f && this.c != 0.0f) || (e.t() == 1 && this.f12611a == 0.0f && this.f12612b != 0.0f && this.c != 0.0f)) {
            new OplusOutline(outline).setSmoothRoundRect(rect, this.f12612b, this.c);
            return;
        }
        float f3 = this.f12611a;
        if (f3 == 0.0f) {
            f3 = this.f12612b;
        }
        outline.setRoundRect(rect, f3);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f12620l;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f12618j) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f12618j;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.d;
        boolean z10 = colorForState != paint.getColor();
        if (z10) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f12620l;
        if (colorStateList2 == null || (mode = this.f12621m) == null) {
            return z10;
        }
        this.f12619k = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.d.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f12620l = colorStateList;
        this.f12619k = a(colorStateList, this.f12621m);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f12621m = mode;
        this.f12619k = a(this.f12620l, mode);
        invalidateSelf();
    }
}
