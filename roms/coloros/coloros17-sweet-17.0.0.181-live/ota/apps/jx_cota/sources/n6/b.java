package n6;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f7247b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7253i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7254k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7255l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7256m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public w6.m f7258o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f7259p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w6.o f7246a = w6.n.f10109a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f7248c = new Path();
    public final Rect d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f7249e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f7250f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k3.b f7251g = new k3.b(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7257n = true;

    public b(w6.m mVar) {
        this.f7258o = mVar;
        Paint paint = new Paint(1);
        this.f7247b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10 = this.f7257n;
        Paint paint = this.f7247b;
        Rect rect = this.d;
        if (z10) {
            copyBounds(rect);
            float fHeight = this.f7252h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{a0.d.c(this.f7253i, this.f7256m), a0.d.c(this.j, this.f7256m), a0.d.c(a0.d.f(this.j, 0), this.f7256m), a0.d.c(a0.d.f(this.f7255l, 0), this.f7256m), a0.d.c(this.f7255l, this.f7256m), a0.d.c(this.f7254k, this.f7256m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f7257n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f7249e;
        rectF.set(rect);
        w6.c cVar = this.f7258o.f10102e;
        RectF rectF2 = this.f7250f;
        rectF2.set(getBounds());
        float fMin = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        w6.m mVar = this.f7258o;
        rectF2.set(getBounds());
        if (mVar.e(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f7251g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f7252h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        w6.m mVar = this.f7258o;
        RectF rectF = this.f7250f;
        rectF.set(getBounds());
        if (mVar.e(rectF)) {
            w6.c cVar = this.f7258o.f10102e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.d;
        copyBounds(rect);
        RectF rectF2 = this.f7249e;
        rectF2.set(rect);
        w6.m mVar2 = this.f7258o;
        Path path = this.f7248c;
        this.f7246a.a(mVar2, 1.0f, rectF2, null, path);
        if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        w6.m mVar = this.f7258o;
        RectF rectF = this.f7250f;
        rectF.set(getBounds());
        if (!mVar.e(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f7252h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f7259p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f7257n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f7259p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f7256m)) != this.f7256m) {
            this.f7257n = true;
            this.f7256m = colorForState;
        }
        if (this.f7257n) {
            invalidateSelf();
        }
        return this.f7257n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.f7247b.setAlpha(i7);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f7247b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
