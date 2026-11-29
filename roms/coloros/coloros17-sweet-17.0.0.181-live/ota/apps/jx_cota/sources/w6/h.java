package w6;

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
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class h extends Drawable implements x {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Paint f10064x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f10065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v[] f10066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v[] f10067c;
    public final BitSet d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f10069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f10070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f10071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f10072i;
    public final RectF j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Region f10073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f10074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m f10075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f10076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f10077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final v6.a f10078p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final n1.c f10079q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final o f10080r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PorterDuffColorFilter f10081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuffColorFilter f10082t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10083u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f10084v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f10085w;

    static {
        Paint paint = new Paint(1);
        f10064x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public h() {
        this(new m());
    }

    public final void a(RectF rectF, Path path) {
        g gVar = this.f10065a;
        this.f10080r.a(gVar.f10048a, gVar.f10055i, rectF, this.f10079q, path);
        if (this.f10065a.f10054h != 1.0f) {
            Matrix matrix = this.f10069f;
            matrix.reset();
            float f2 = this.f10065a.f10054h;
            matrix.setScale(f2, f2, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f10084v, true);
    }

    public final int b(int i7) {
        g gVar = this.f10065a;
        float f2 = gVar.f10058m + 0.0f + gVar.f10057l;
        l6.a aVar = gVar.f10049b;
        return aVar != null ? aVar.a(f2, i7) : i7;
    }

    public final void c(Canvas canvas) {
        if (this.d.cardinality() > 0) {
            Log.w("h", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i7 = this.f10065a.f10061p;
        Path path = this.f10070g;
        v6.a aVar = this.f10078p;
        if (i7 != 0) {
            canvas.drawPath(path, aVar.f9850a);
        }
        for (int i10 = 0; i10 < 4; i10++) {
            v vVar = this.f10066b[i10];
            int i11 = this.f10065a.f10060o;
            Matrix matrix = v.f10134a;
            vVar.a(matrix, aVar, i11, canvas);
            this.f10067c[i10].a(matrix, aVar, this.f10065a.f10060o, canvas);
        }
        if (this.f10085w) {
            g gVar = this.f10065a;
            int iSin = (int) (Math.sin(Math.toRadians(gVar.f10062q)) * ((double) gVar.f10061p));
            int iG = g();
            canvas.translate(-iSin, -iG);
            canvas.drawPath(path, f10064x);
            canvas.translate(iSin, iG);
        }
    }

    public final void d(Canvas canvas, Paint paint, Path path, m mVar, RectF rectF) {
        if (!mVar.e(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = mVar.f10103f.a(rectF) * this.f10065a.f10055i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f10076n;
        paint.setColorFilter(this.f10081s);
        int alpha = paint.getAlpha();
        int i7 = this.f10065a.f10056k;
        paint.setAlpha(((i7 + (i7 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f10077o;
        paint2.setColorFilter(this.f10082t);
        paint2.setStrokeWidth(this.f10065a.j);
        int alpha2 = paint2.getAlpha();
        int i10 = this.f10065a.f10056k;
        paint2.setAlpha(((i10 + (i10 >>> 7)) * alpha2) >>> 8);
        boolean z10 = this.f10068e;
        Path path = this.f10070g;
        if (z10) {
            float f2 = -(i() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            m mVar = this.f10065a.f10048a;
            l lVarF = mVar.f();
            c bVar = mVar.f10102e;
            if (!(bVar instanceof j)) {
                bVar = new b(f2, bVar);
            }
            lVarF.f10091e = bVar;
            c bVar2 = mVar.f10103f;
            if (!(bVar2 instanceof j)) {
                bVar2 = new b(f2, bVar2);
            }
            lVarF.f10092f = bVar2;
            c bVar3 = mVar.f10105h;
            if (!(bVar3 instanceof j)) {
                bVar3 = new b(f2, bVar3);
            }
            lVarF.f10094h = bVar3;
            c bVar4 = mVar.f10104g;
            if (!(bVar4 instanceof j)) {
                bVar4 = new b(f2, bVar4);
            }
            lVarF.f10093g = bVar4;
            m mVarA = lVarF.a();
            this.f10075m = mVarA;
            float f10 = this.f10065a.f10055i;
            RectF rectF = this.j;
            rectF.set(f());
            float strokeWidth = i() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f10080r.a(mVarA, f10, rectF, null, this.f10071h);
            a(f(), path);
            this.f10068e = false;
        }
        g gVar = this.f10065a;
        int i11 = gVar.f10059n;
        if (i11 != 1 && gVar.f10060o > 0) {
            if (i11 == 2) {
                canvas.save();
                g gVar2 = this.f10065a;
                canvas.translate((int) (Math.sin(Math.toRadians(gVar2.f10062q)) * ((double) gVar2.f10061p)), g());
                if (this.f10085w) {
                    RectF rectF2 = this.f10084v;
                    int iWidth = (int) (rectF2.width() - getBounds().width());
                    int iHeight = (int) (rectF2.height() - getBounds().height());
                    if (iWidth < 0 || iHeight < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f10065a.f10060o * 2) + ((int) rectF2.width()) + iWidth, (this.f10065a.f10060o * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f11 = (getBounds().left - this.f10065a.f10060o) - iWidth;
                    float f12 = (getBounds().top - this.f10065a.f10060o) - iHeight;
                    canvas2.translate(-f11, -f12);
                    c(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f11, f12, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    c(canvas);
                    canvas.restore();
                }
            } else if (!gVar.f10048a.e(f())) {
                path.isConvex();
            }
        }
        g gVar3 = this.f10065a;
        Paint.Style style = gVar3.f10063r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            d(canvas, paint, path, gVar3.f10048a, f());
        }
        if (i()) {
            e(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public void e(Canvas canvas) {
        Paint paint = this.f10077o;
        Path path = this.f10071h;
        m mVar = this.f10075m;
        RectF rectF = this.j;
        rectF.set(f());
        float strokeWidth = i() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        d(canvas, paint, path, mVar, rectF);
    }

    public final RectF f() {
        RectF rectF = this.f10072i;
        rectF.set(getBounds());
        return rectF;
    }

    public final int g() {
        g gVar = this.f10065a;
        return (int) (Math.cos(Math.toRadians(gVar.f10062q)) * ((double) gVar.f10061p));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10065a.f10056k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f10065a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        g gVar = this.f10065a;
        if (gVar.f10059n == 2) {
            return;
        }
        if (gVar.f10048a.e(f())) {
            outline.setRoundRect(getBounds(), h() * this.f10065a.f10055i);
            return;
        }
        RectF rectFF = f();
        Path path = this.f10070g;
        a(rectFF, path);
        path.isConvex();
        try {
            outline.setConvexPath(path);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f10065a.f10053g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f10073k;
        region.set(bounds);
        RectF rectFF = f();
        Path path = this.f10070g;
        a(rectFF, path);
        Region region2 = this.f10074l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final float h() {
        return this.f10065a.f10048a.f10102e.a(f());
    }

    public final boolean i() {
        Paint.Style style = this.f10065a.f10063r;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f10077o.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f10068e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f10065a.f10051e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f10065a.getClass();
        ColorStateList colorStateList2 = this.f10065a.d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f10065a.f10050c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final void j(Context context) {
        this.f10065a.f10049b = new l6.a(context);
        t();
    }

    public final void k(float f2) {
        g gVar = this.f10065a;
        if (gVar.f10058m != f2) {
            gVar.f10058m = f2;
            t();
        }
    }

    public final void l(ColorStateList colorStateList) {
        g gVar = this.f10065a;
        if (gVar.f10050c != colorStateList) {
            gVar.f10050c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void m(float f2) {
        g gVar = this.f10065a;
        if (gVar.f10055i != f2) {
            gVar.f10055i = f2;
            this.f10068e = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        g gVar = this.f10065a;
        g gVar2 = new g();
        gVar2.f10050c = null;
        gVar2.d = null;
        gVar2.f10051e = null;
        gVar2.f10052f = PorterDuff.Mode.SRC_IN;
        gVar2.f10053g = null;
        gVar2.f10054h = 1.0f;
        gVar2.f10055i = 1.0f;
        gVar2.f10056k = 255;
        gVar2.f10057l = 0.0f;
        gVar2.f10058m = 0.0f;
        gVar2.f10059n = 0;
        gVar2.f10060o = 0;
        gVar2.f10061p = 0;
        gVar2.f10062q = 0;
        gVar2.f10063r = Paint.Style.FILL_AND_STROKE;
        gVar2.f10048a = gVar.f10048a;
        gVar2.f10049b = gVar.f10049b;
        gVar2.j = gVar.j;
        gVar2.f10050c = gVar.f10050c;
        gVar2.d = gVar.d;
        gVar2.f10052f = gVar.f10052f;
        gVar2.f10051e = gVar.f10051e;
        gVar2.f10056k = gVar.f10056k;
        gVar2.f10054h = gVar.f10054h;
        gVar2.f10061p = gVar.f10061p;
        gVar2.f10059n = gVar.f10059n;
        gVar2.f10055i = gVar.f10055i;
        gVar2.f10057l = gVar.f10057l;
        gVar2.f10058m = gVar.f10058m;
        gVar2.f10060o = gVar.f10060o;
        gVar2.f10062q = gVar.f10062q;
        gVar2.f10063r = gVar.f10063r;
        if (gVar.f10053g != null) {
            gVar2.f10053g = new Rect(gVar.f10053g);
        }
        this.f10065a = gVar2;
        return this;
    }

    public final void n() {
        this.f10065a.f10063r = Paint.Style.FILL;
        super.invalidateSelf();
    }

    public final void o() {
        this.f10078p.a(-12303292);
        this.f10065a.getClass();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f10068e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        boolean z10 = r(iArr) || s();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public void onTextSizeChange() {
        invalidateSelf();
    }

    public final void p() {
        g gVar = this.f10065a;
        if (gVar.f10059n != 2) {
            gVar.f10059n = 2;
            super.invalidateSelf();
        }
    }

    public final void q(ColorStateList colorStateList) {
        g gVar = this.f10065a;
        if (gVar.d != colorStateList) {
            gVar.d = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean r(int[] iArr) {
        boolean z10;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f10065a.f10050c == null || color2 == (colorForState2 = this.f10065a.f10050c.getColorForState(iArr, (color2 = (paint2 = this.f10076n).getColor())))) {
            z10 = false;
        } else {
            paint2.setColor(colorForState2);
            z10 = true;
        }
        if (this.f10065a.d == null || color == (colorForState = this.f10065a.d.getColorForState(iArr, (color = (paint = this.f10077o).getColor())))) {
            return z10;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean s() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f10081s;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f10082t;
        g gVar = this.f10065a;
        ColorStateList colorStateList = gVar.f10051e;
        PorterDuff.Mode mode = gVar.f10052f;
        Paint paint = this.f10076n;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int iB = b(color);
            this.f10083u = iB;
            porterDuffColorFilter = iB != color ? new PorterDuffColorFilter(iB, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iB2 = b(colorStateList.getColorForState(getState(), 0));
            this.f10083u = iB2;
            porterDuffColorFilter = new PorterDuffColorFilter(iB2, mode);
        }
        this.f10081s = porterDuffColorFilter;
        this.f10065a.getClass();
        this.f10082t = null;
        this.f10065a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f10081s) && Objects.equals(porterDuffColorFilter3, this.f10082t)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        g gVar = this.f10065a;
        if (gVar.f10056k != i7) {
            gVar.f10056k = i7;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10065a.getClass();
        super.invalidateSelf();
    }

    @Override // w6.x
    public final void setShapeAppearanceModel(m mVar) {
        this.f10065a.f10048a = mVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i7) {
        setTintList(ColorStateList.valueOf(i7));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f10065a.f10051e = colorStateList;
        s();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        g gVar = this.f10065a;
        if (gVar.f10052f != mode) {
            gVar.f10052f = mode;
            s();
            super.invalidateSelf();
        }
    }

    public final void t() {
        g gVar = this.f10065a;
        float f2 = gVar.f10058m + 0.0f;
        gVar.f10060o = (int) Math.ceil(0.75f * f2);
        this.f10065a.f10061p = (int) Math.ceil(f2 * 0.25f);
        s();
        super.invalidateSelf();
    }

    public h(Context context, AttributeSet attributeSet, int i7, int i10) {
        this(m.b(context, attributeSet, i7, i10).a());
    }

    public h(m mVar) {
        g gVar = new g();
        gVar.f10050c = null;
        gVar.d = null;
        gVar.f10051e = null;
        gVar.f10052f = PorterDuff.Mode.SRC_IN;
        gVar.f10053g = null;
        gVar.f10054h = 1.0f;
        gVar.f10055i = 1.0f;
        gVar.f10056k = 255;
        gVar.f10057l = 0.0f;
        gVar.f10058m = 0.0f;
        gVar.f10059n = 0;
        gVar.f10060o = 0;
        gVar.f10061p = 0;
        gVar.f10062q = 0;
        gVar.f10063r = Paint.Style.FILL_AND_STROKE;
        gVar.f10048a = mVar;
        gVar.f10049b = null;
        this(gVar);
    }

    public h(g gVar) {
        o oVar;
        this.f10066b = new v[4];
        this.f10067c = new v[4];
        this.d = new BitSet(8);
        this.f10069f = new Matrix();
        this.f10070g = new Path();
        this.f10071h = new Path();
        this.f10072i = new RectF();
        this.j = new RectF();
        this.f10073k = new Region();
        this.f10074l = new Region();
        Paint paint = new Paint(1);
        this.f10076n = paint;
        Paint paint2 = new Paint(1);
        this.f10077o = paint2;
        this.f10078p = new v6.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            oVar = n.f10109a;
        } else {
            oVar = new o();
        }
        this.f10080r = oVar;
        this.f10084v = new RectF();
        this.f10085w = true;
        this.f10065a = gVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        s();
        r(getState());
        this.f10079q = new n1.c(13, this);
    }
}
