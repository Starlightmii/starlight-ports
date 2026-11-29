package i6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class h extends Drawable implements w {
    public static final Paint D;
    public int A;
    public final RectF B;
    public boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f9808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u[] f9809b;
    public final u[] c;
    public final BitSet d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f9811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f9812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f9813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f9814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f9815j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Region f9816p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Region f9817r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public m f9818s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Paint f9819t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Paint f9820u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final h6.a f9821v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ra.a f9822w;
    public final qd.f x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public PorterDuffColorFilter f9823y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public PorterDuffColorFilter f9824z;

    static {
        Paint paint = new Paint(1);
        D = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public h() {
        this(new m());
    }

    public final void a(RectF rectF, Path path) {
        g gVar = this.f9808a;
        this.x.a(gVar.f9792a, gVar.f9798i, rectF, this.f9822w, path);
        if (this.f9808a.f9797h != 1.0f) {
            Matrix matrix = this.f9811f;
            matrix.reset();
            float f3 = this.f9808a.f9797h;
            matrix.setScale(f3, f3, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.B, true);
    }

    public final int b(int i9) {
        g gVar = this.f9808a;
        float f3 = gVar.f9802m + 0.0f + gVar.f9801l;
        x5.a aVar = gVar.f9793b;
        return aVar != null ? aVar.b(f3, i9) : i9;
    }

    public final void c(Canvas canvas) {
        if (this.d.cardinality() > 0) {
            Log.w("h", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i9 = this.f9808a.f9805p;
        Path path = this.f9812g;
        h6.a aVar = this.f9821v;
        if (i9 != 0) {
            canvas.drawPath(path, aVar.f9498a);
        }
        for (int i10 = 0; i10 < 4; i10++) {
            u uVar = this.f9809b[i10];
            int i11 = this.f9808a.f9804o;
            Matrix matrix = u.f9860a;
            uVar.a(matrix, aVar, i11, canvas);
            this.c[i10].a(matrix, aVar, this.f9808a.f9804o, canvas);
        }
        if (this.C) {
            g gVar = this.f9808a;
            int iSin = (int) (Math.sin(Math.toRadians(gVar.f9806q)) * ((double) gVar.f9805p));
            int iG = g();
            canvas.translate(-iSin, -iG);
            canvas.drawPath(path, D);
            canvas.translate(iSin, iG);
        }
    }

    public final void d(Canvas canvas, Paint paint, Path path, m mVar, RectF rectF) {
        if (!mVar.e(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = mVar.f9842f.a(rectF) * this.f9808a.f9798i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f9819t;
        paint.setColorFilter(this.f9823y);
        int alpha = paint.getAlpha();
        int i9 = this.f9808a.f9800k;
        paint.setAlpha(((i9 + (i9 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f9820u;
        paint2.setColorFilter(this.f9824z);
        paint2.setStrokeWidth(this.f9808a.f9799j);
        int alpha2 = paint2.getAlpha();
        int i10 = this.f9808a.f9800k;
        paint2.setAlpha(((i10 + (i10 >>> 7)) * alpha2) >>> 8);
        boolean z10 = this.f9810e;
        Path path = this.f9812g;
        if (z10) {
            float f3 = -(i() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            m mVar = this.f9808a.f9792a;
            l lVarF = mVar.f();
            c bVar = mVar.f9841e;
            if (!(bVar instanceof j)) {
                bVar = new b(f3, bVar);
            }
            lVarF.f9830e = bVar;
            c bVar2 = mVar.f9842f;
            if (!(bVar2 instanceof j)) {
                bVar2 = new b(f3, bVar2);
            }
            lVarF.f9831f = bVar2;
            c bVar3 = mVar.f9844h;
            if (!(bVar3 instanceof j)) {
                bVar3 = new b(f3, bVar3);
            }
            lVarF.f9833h = bVar3;
            c bVar4 = mVar.f9843g;
            if (!(bVar4 instanceof j)) {
                bVar4 = new b(f3, bVar4);
            }
            lVarF.f9832g = bVar4;
            m mVarA = lVarF.a();
            this.f9818s = mVarA;
            float f10 = this.f9808a.f9798i;
            RectF rectF = this.f9815j;
            rectF.set(f());
            float strokeWidth = i() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.x.a(mVarA, f10, rectF, null, this.f9813h);
            a(f(), path);
            this.f9810e = false;
        }
        g gVar = this.f9808a;
        int i11 = gVar.f9803n;
        if (i11 != 1 && gVar.f9804o > 0) {
            if (i11 == 2) {
                canvas.save();
                g gVar2 = this.f9808a;
                canvas.translate((int) (Math.sin(Math.toRadians(gVar2.f9806q)) * ((double) gVar2.f9805p)), g());
                if (this.C) {
                    RectF rectF2 = this.B;
                    int iWidth = (int) (rectF2.width() - getBounds().width());
                    int iHeight = (int) (rectF2.height() - getBounds().height());
                    if (iWidth < 0 || iHeight < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f9808a.f9804o * 2) + ((int) rectF2.width()) + iWidth, (this.f9808a.f9804o * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f11 = (getBounds().left - this.f9808a.f9804o) - iWidth;
                    float f12 = (getBounds().top - this.f9808a.f9804o) - iHeight;
                    canvas2.translate(-f11, -f12);
                    c(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f11, f12, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    c(canvas);
                    canvas.restore();
                }
            } else if (!k()) {
                path.isConvex();
            }
        }
        g gVar3 = this.f9808a;
        Paint.Style style = gVar3.f9807r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            d(canvas, paint, path, gVar3.f9792a, f());
        }
        if (i()) {
            e(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public void e(Canvas canvas) {
        Paint paint = this.f9820u;
        Path path = this.f9813h;
        m mVar = this.f9818s;
        RectF rectF = this.f9815j;
        rectF.set(f());
        float strokeWidth = i() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        d(canvas, paint, path, mVar, rectF);
    }

    public final RectF f() {
        RectF rectF = this.f9814i;
        rectF.set(getBounds());
        return rectF;
    }

    public final int g() {
        g gVar = this.f9808a;
        return (int) (Math.cos(Math.toRadians(gVar.f9806q)) * ((double) gVar.f9805p));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9808a.f9800k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f9808a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f9808a.f9803n == 2) {
            return;
        }
        if (k()) {
            outline.setRoundRect(getBounds(), h() * this.f9808a.f9798i);
            return;
        }
        RectF rectFF = f();
        Path path = this.f9812g;
        a(rectFF, path);
        path.isConvex();
        try {
            outline.setConvexPath(path);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f9808a.f9796g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f9816p;
        region.set(bounds);
        RectF rectFF = f();
        Path path = this.f9812g;
        a(rectFF, path);
        Region region2 = this.f9817r;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final float h() {
        return this.f9808a.f9792a.f9841e.a(f());
    }

    public final boolean i() {
        Paint.Style style = this.f9808a.f9807r;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f9820u.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f9810e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        if (!super.isStateful() && ((colorStateList = this.f9808a.f9794e) == null || !colorStateList.isStateful())) {
            this.f9808a.getClass();
            ColorStateList colorStateList3 = this.f9808a.d;
            if ((colorStateList3 == null || !colorStateList3.isStateful()) && ((colorStateList2 = this.f9808a.c) == null || !colorStateList2.isStateful())) {
                return false;
            }
        }
        return true;
    }

    public final void j(Context context) {
        this.f9808a.f9793b = new x5.a(context);
        u();
    }

    public final boolean k() {
        return this.f9808a.f9792a.e(f());
    }

    public final void l(float f3) {
        g gVar = this.f9808a;
        if (gVar.f9802m != f3) {
            gVar.f9802m = f3;
            u();
        }
    }

    public final void m(ColorStateList colorStateList) {
        g gVar = this.f9808a;
        if (gVar.c != colorStateList) {
            gVar.c = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        g gVar = this.f9808a;
        g gVar2 = new g();
        gVar2.c = null;
        gVar2.d = null;
        gVar2.f9794e = null;
        gVar2.f9795f = PorterDuff.Mode.SRC_IN;
        gVar2.f9796g = null;
        gVar2.f9797h = 1.0f;
        gVar2.f9798i = 1.0f;
        gVar2.f9800k = 255;
        gVar2.f9801l = 0.0f;
        gVar2.f9802m = 0.0f;
        gVar2.f9803n = 0;
        gVar2.f9804o = 0;
        gVar2.f9805p = 0;
        gVar2.f9806q = 0;
        gVar2.f9807r = Paint.Style.FILL_AND_STROKE;
        gVar2.f9792a = gVar.f9792a;
        gVar2.f9793b = gVar.f9793b;
        gVar2.f9799j = gVar.f9799j;
        gVar2.c = gVar.c;
        gVar2.d = gVar.d;
        gVar2.f9795f = gVar.f9795f;
        gVar2.f9794e = gVar.f9794e;
        gVar2.f9800k = gVar.f9800k;
        gVar2.f9797h = gVar.f9797h;
        gVar2.f9805p = gVar.f9805p;
        gVar2.f9803n = gVar.f9803n;
        gVar2.f9798i = gVar.f9798i;
        gVar2.f9801l = gVar.f9801l;
        gVar2.f9802m = gVar.f9802m;
        gVar2.f9804o = gVar.f9804o;
        gVar2.f9806q = gVar.f9806q;
        gVar2.f9807r = gVar.f9807r;
        if (gVar.f9796g != null) {
            gVar2.f9796g = new Rect(gVar.f9796g);
        }
        this.f9808a = gVar2;
        return this;
    }

    public final void n(float f3) {
        g gVar = this.f9808a;
        if (gVar.f9798i != f3) {
            gVar.f9798i = f3;
            this.f9810e = true;
            invalidateSelf();
        }
    }

    public final void o(Paint.Style style) {
        this.f9808a.f9807r = style;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f9810e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z10 = s(iArr) || t();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public void onTextSizeChange() {
        invalidateSelf();
    }

    public final void p() {
        this.f9821v.a(-12303292);
        this.f9808a.getClass();
        super.invalidateSelf();
    }

    public final void q() {
        g gVar = this.f9808a;
        if (gVar.f9803n != 2) {
            gVar.f9803n = 2;
            super.invalidateSelf();
        }
    }

    public final void r(ColorStateList colorStateList) {
        g gVar = this.f9808a;
        if (gVar.d != colorStateList) {
            gVar.d = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean s(int[] iArr) {
        boolean z10;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f9808a.c == null || color2 == (colorForState2 = this.f9808a.c.getColorForState(iArr, (color2 = (paint2 = this.f9819t).getColor())))) {
            z10 = false;
        } else {
            paint2.setColor(colorForState2);
            z10 = true;
        }
        if (this.f9808a.d == null || color == (colorForState = this.f9808a.d.getColorForState(iArr, (color = (paint = this.f9820u).getColor())))) {
            return z10;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
        g gVar = this.f9808a;
        if (gVar.f9800k != i9) {
            gVar.f9800k = i9;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9808a.getClass();
        super.invalidateSelf();
    }

    @Override // i6.w
    public final void setShapeAppearanceModel(m mVar) {
        this.f9808a.f9792a = mVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i9) {
        setTintList(ColorStateList.valueOf(i9));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f9808a.f9794e = colorStateList;
        t();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        g gVar = this.f9808a;
        if (gVar.f9795f != mode) {
            gVar.f9795f = mode;
            t();
            super.invalidateSelf();
        }
    }

    public final boolean t() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f9823y;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f9824z;
        g gVar = this.f9808a;
        ColorStateList colorStateList = gVar.f9794e;
        PorterDuff.Mode mode = gVar.f9795f;
        Paint paint = this.f9819t;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int iB = b(color);
            this.A = iB;
            porterDuffColorFilter = iB != color ? new PorterDuffColorFilter(iB, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iB2 = b(colorStateList.getColorForState(getState(), 0));
            this.A = iB2;
            porterDuffColorFilter = new PorterDuffColorFilter(iB2, mode);
        }
        this.f9823y = porterDuffColorFilter;
        this.f9808a.getClass();
        this.f9824z = null;
        this.f9808a.getClass();
        return (androidx.core.util.b.a(porterDuffColorFilter2, this.f9823y) && androidx.core.util.b.a(porterDuffColorFilter3, this.f9824z)) ? false : true;
    }

    public final void u() {
        g gVar = this.f9808a;
        float f3 = gVar.f9802m + 0.0f;
        gVar.f9804o = (int) Math.ceil(0.75f * f3);
        this.f9808a.f9805p = (int) Math.ceil(f3 * 0.25f);
        t();
        super.invalidateSelf();
    }

    public h(Context context, AttributeSet attributeSet, int i9, int i10) {
        this(m.b(context, attributeSet, i9, i10).a());
    }

    public h(m mVar) {
        g gVar = new g();
        gVar.c = null;
        gVar.d = null;
        gVar.f9794e = null;
        gVar.f9795f = PorterDuff.Mode.SRC_IN;
        gVar.f9796g = null;
        gVar.f9797h = 1.0f;
        gVar.f9798i = 1.0f;
        gVar.f9800k = 255;
        gVar.f9801l = 0.0f;
        gVar.f9802m = 0.0f;
        gVar.f9803n = 0;
        gVar.f9804o = 0;
        gVar.f9805p = 0;
        gVar.f9806q = 0;
        gVar.f9807r = Paint.Style.FILL_AND_STROKE;
        gVar.f9792a = mVar;
        gVar.f9793b = null;
        this(gVar);
    }

    public h(g gVar) {
        qd.f fVar;
        this.f9809b = new u[4];
        this.c = new u[4];
        this.d = new BitSet(8);
        this.f9811f = new Matrix();
        this.f9812g = new Path();
        this.f9813h = new Path();
        this.f9814i = new RectF();
        this.f9815j = new RectF();
        this.f9816p = new Region();
        this.f9817r = new Region();
        Paint paint = new Paint(1);
        this.f9819t = paint;
        Paint paint2 = new Paint(1);
        this.f9820u = paint2;
        this.f9821v = new h6.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            fVar = n.f9849a;
        } else {
            fVar = new qd.f();
        }
        this.x = fVar;
        this.B = new RectF();
        this.C = true;
        this.f9808a = gVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        t();
        s(getState());
        this.f9822w = new ra.a(this);
    }
}
