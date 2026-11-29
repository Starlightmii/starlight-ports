package z5;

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
public final class c extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f13723b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13731l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13732m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public i6.m f13734o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f13735p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qd.f f13722a = i6.n.f9849a;
    public final Path c = new Path();
    public final Rect d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f13724e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f13725f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f13726g = new b(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13733n = true;

    public c(i6.m mVar) {
        this.f13734o = mVar;
        Paint paint = new Paint(1);
        this.f13723b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10 = this.f13733n;
        Paint paint = this.f13723b;
        Rect rect = this.d;
        if (z10) {
            copyBounds(rect);
            float fHeight = this.f13727h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{u.a.c(this.f13728i, this.f13732m), u.a.c(this.f13729j, this.f13732m), u.a.c(u.a.f(this.f13729j, 0), this.f13732m), u.a.c(u.a.f(this.f13731l, 0), this.f13732m), u.a.c(this.f13731l, this.f13732m), u.a.c(this.f13730k, this.f13732m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f13733n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f13724e;
        rectF.set(rect);
        i6.c cVar = this.f13734o.f9841e;
        RectF rectF2 = this.f13725f;
        rectF2.set(getBounds());
        float fMin = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        i6.m mVar = this.f13734o;
        rectF2.set(getBounds());
        if (mVar.e(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f13726g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f13727h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        i6.m mVar = this.f13734o;
        RectF rectF = this.f13725f;
        rectF.set(getBounds());
        if (mVar.e(rectF)) {
            i6.c cVar = this.f13734o.f9841e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.d;
        copyBounds(rect);
        RectF rectF2 = this.f13724e;
        rectF2.set(rect);
        i6.m mVar2 = this.f13734o;
        Path path = this.c;
        this.f13722a.a(mVar2, 1.0f, rectF2, null, path);
        if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        i6.m mVar = this.f13734o;
        RectF rectF = this.f13725f;
        rectF.set(getBounds());
        if (!mVar.e(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f13727h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f13735p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f13733n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f13735p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f13732m)) != this.f13732m) {
            this.f13733n = true;
            this.f13732m = colorForState;
        }
        if (this.f13733n) {
            invalidateSelf();
        }
        return this.f13733n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f13723b.setAlpha(i9);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f13723b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
