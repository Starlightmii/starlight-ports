package com.oplus.anim;

import android.animation.Animator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Drawable implements Drawable.Callback, Animatable {
    public f1.a A;
    public Rect B;
    public Rect C;
    public RectF D;
    public RectF E;
    public Matrix F;
    public Matrix G;
    public boolean H;
    public int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f5161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u7.a f5162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5163c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f5165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m7.a f5166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f0.c f5168i;
    public Map j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f5169k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5172n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public q7.c f5173o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5174p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5175q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5176r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5177s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public z f5178t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5179u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Matrix f5180v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Bitmap f5181w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Canvas f5182x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Rect f5183y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public RectF f5184z;

    public i() {
        u7.a aVar = new u7.a();
        this.f5162b = aVar;
        this.f5163c = true;
        this.d = false;
        this.f5164e = false;
        this.I = 1;
        this.f5165f = new ArrayList();
        c7.c cVar = new c7.c(5, this);
        this.f5171m = false;
        this.f5172n = true;
        this.f5174p = 255;
        this.f5178t = z.f5240a;
        this.f5179u = false;
        this.f5180v = new Matrix();
        this.H = false;
        aVar.addUpdateListener(cVar);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final void a(final n7.f fVar, final ColorFilter colorFilter, final q8.b bVar) {
        q7.c cVar = this.f5173o;
        if (cVar == null) {
            this.f5165f.add(new h() { // from class: com.oplus.anim.f
                @Override // com.oplus.anim.h
                public final void run() {
                    this.f5156a.a(fVar, colorFilter, bVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (fVar == n7.f.f7336c) {
            cVar.h(colorFilter, bVar);
        } else {
            n7.g gVar = fVar.f7338b;
            if (gVar != null) {
                gVar.h(colorFilter, bVar);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f5173o.g(fVar, 0, arrayList, new n7.f(new String[0]));
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ((n7.f) arrayList.get(i7)).f7338b.h(colorFilter, bVar);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (colorFilter == k.f5208z) {
                t(this.f5162b.a());
            }
        }
    }

    public final boolean b() {
        return this.f5163c || this.d;
    }

    public final void c() {
        a aVar = this.f5161a;
        if (aVar == null) {
            return;
        }
        x1.i iVar = s7.r.f9087a;
        Rect rect = aVar.j;
        List list = Collections.EMPTY_LIST;
        q7.c cVar = new q7.c(this, new q7.e(list, aVar, "__container", -1L, 1, -1L, null, list, new o7.d(null, null, null, null, null, null, null, null, null), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, 1, null, false, null, null), aVar.f5139i, aVar);
        this.f5173o = cVar;
        if (this.f5176r) {
            cVar.r(true);
        }
        this.f5173o.H = this.f5172n;
    }

    public final void d() {
        u7.a aVar = this.f5162b;
        if (aVar.f9677n) {
            aVar.cancel();
            if (!isVisible()) {
                this.I = 1;
            }
        }
        this.f5161a = null;
        this.f5173o = null;
        this.f5166g = null;
        aVar.f9676m = null;
        aVar.f9674k = -2.14748365E9f;
        aVar.f9675l = 2.14748365E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f5164e) {
            try {
                if (this.f5179u) {
                    l(canvas, this.f5173o);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused) {
                u7.c.f9680a.getClass();
            }
        } else if (this.f5179u) {
            l(canvas, this.f5173o);
        } else {
            g(canvas);
        }
        this.H = false;
        pa.d.e();
    }

    public final void e() {
        a aVar = this.f5161a;
        if (aVar == null) {
            return;
        }
        z zVar = this.f5178t;
        int i7 = aVar.f5143n;
        int iOrdinal = zVar.ordinal();
        boolean z10 = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || i7 > 4)) {
            z10 = true;
        }
        this.f5179u = z10;
    }

    public final void g(Canvas canvas) {
        q7.c cVar = this.f5173o;
        a aVar = this.f5161a;
        if (cVar == null || aVar == null) {
            return;
        }
        Matrix matrix = this.f5180v;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            matrix.preScale(bounds.width() / aVar.j.width(), bounds.height() / aVar.j.height());
            matrix.preTranslate(bounds.left, bounds.top);
        }
        cVar.e(canvas, matrix, this.f5174p);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f5174p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        a aVar = this.f5161a;
        if (aVar == null) {
            return -1;
        }
        return aVar.j.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        a aVar = this.f5161a;
        if (aVar == null) {
            return -1;
        }
        return aVar.j.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final f0.c h() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f5168i == null) {
            f0.c cVar = new f0.c(getCallback(), 3);
            this.f5168i = cVar;
            String str = this.f5169k;
            if (str != null) {
                cVar.f5638b = str;
            }
        }
        return this.f5168i;
    }

    public final boolean i() {
        u7.a aVar = this.f5162b;
        if (aVar == null) {
            return false;
        }
        return aVar.f9677n;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.H) {
            return;
        }
        this.H = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return i();
    }

    public final void j() {
        this.f5165f.clear();
        u7.a aVar = this.f5162b;
        aVar.i(true);
        aVar.e();
        Iterator it = aVar.f9668c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(aVar);
        }
        if (isVisible()) {
            return;
        }
        this.I = 1;
    }

    public final void k() {
        if (this.f5173o == null) {
            this.f5165f.add(new g(this, 0));
            return;
        }
        e();
        boolean zB = b();
        u7.a aVar = this.f5162b;
        if (zB || aVar.getRepeatCount() == 0) {
            if (isVisible()) {
                aVar.f9677n = true;
                aVar.f();
                boolean zD = aVar.d();
                Iterator it = aVar.f9667b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(aVar, zD);
                }
                aVar.j((int) (aVar.d() ? aVar.b() : aVar.c()));
                aVar.f9671g = 0L;
                aVar.j = 0;
                if (aVar.f9677n) {
                    aVar.i(false);
                    Choreographer.getInstance().postFrameCallback(aVar);
                }
                this.I = 1;
            } else {
                this.I = 2;
            }
        }
        if (b()) {
            return;
        }
        n((int) (aVar.f9669e < 0.0f ? aVar.c() : aVar.b()));
        aVar.i(true);
        aVar.e();
        aVar.g(aVar.d());
        if (isVisible()) {
            return;
        }
        this.I = 1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d6  */
    public final void l(Canvas canvas, q7.c cVar) {
        boolean z10;
        if (this.f5161a == null || cVar == null) {
            return;
        }
        if (this.f5182x == null) {
            this.f5182x = new Canvas();
            this.E = new RectF();
            this.F = new Matrix();
            this.G = new Matrix();
            this.f5183y = new Rect();
            this.f5184z = new RectF();
            this.A = new f1.a(1);
            this.B = new Rect();
            this.C = new Rect();
            this.D = new RectF();
        }
        canvas.getMatrix(this.F);
        canvas.getClipBounds(this.f5183y);
        Rect rect = this.f5183y;
        this.f5184z.set(rect.left, rect.top, rect.right, rect.bottom);
        this.F.mapRect(this.f5184z);
        f(this.f5183y, this.f5184z);
        if (this.f5172n) {
            this.E.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            cVar.a(this.E, null, false);
        }
        this.F.mapRect(this.E);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF = this.E;
        rectF.set(rectF.left * fWidth, rectF.top * fHeight, rectF.right * fWidth, rectF.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z10 = !((ViewGroup) parent).getClipChildren();
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (!z10) {
            RectF rectF2 = this.E;
            Rect rect2 = this.f5183y;
            rectF2.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        int iCeil = (int) Math.ceil(this.E.width());
        int iCeil2 = (int) Math.ceil(this.E.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        Bitmap bitmap = this.f5181w;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.f5181w.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.f5181w = bitmapCreateBitmap;
            this.f5182x.setBitmap(bitmapCreateBitmap);
            this.H = true;
        } else if (this.f5181w.getWidth() > iCeil || this.f5181w.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f5181w, 0, 0, iCeil, iCeil2);
            this.f5181w = bitmapCreateBitmap2;
            this.f5182x.setBitmap(bitmapCreateBitmap2);
            this.H = true;
        }
        if (this.H) {
            Matrix matrix = this.f5180v;
            matrix.set(this.F);
            matrix.preScale(fWidth, fHeight);
            RectF rectF3 = this.E;
            matrix.postTranslate(-rectF3.left, -rectF3.top);
            this.f5181w.eraseColor(0);
            cVar.e(this.f5182x, matrix, this.f5174p);
            this.F.invert(this.G);
            this.G.mapRect(this.D, this.E);
            f(this.C, this.D);
        }
        this.B.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f5181w, this.B, this.C, this.A);
    }

    public final void m() {
        if (this.f5173o == null) {
            this.f5165f.add(new g(this, 1));
            return;
        }
        e();
        boolean zB = b();
        u7.a aVar = this.f5162b;
        if (zB || aVar.getRepeatCount() == 0) {
            if (isVisible()) {
                aVar.f9677n = true;
                aVar.i(false);
                Choreographer.getInstance().postFrameCallback(aVar);
                aVar.f9671g = 0L;
                if (aVar.d() && aVar.f9673i == aVar.c()) {
                    aVar.j(aVar.b());
                } else if (!aVar.d() && aVar.f9673i == aVar.b()) {
                    aVar.j(aVar.c());
                }
                aVar.f();
                Iterator it = aVar.f9668c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(aVar);
                }
                this.I = 1;
            } else {
                this.I = 3;
            }
        }
        if (b()) {
            return;
        }
        n((int) (aVar.f9669e < 0.0f ? aVar.c() : aVar.b()));
        aVar.i(true);
        aVar.e();
        aVar.g(aVar.d());
        if (isVisible()) {
            return;
        }
        this.I = 1;
    }

    public final void n(int i7) {
        if (this.f5161a == null) {
            this.f5165f.add(new d(this, i7, 1));
        } else {
            this.f5162b.j(i7);
        }
    }

    public final void o(int i7) {
        if (this.f5161a == null) {
            this.f5165f.add(new d(this, i7, 0));
            return;
        }
        u7.a aVar = this.f5162b;
        aVar.k(aVar.f9674k, i7 + 0.99f);
    }

    public final void p(String str) {
        a aVar = this.f5161a;
        if (aVar == null) {
            this.f5165f.add(new b(this, str, 0));
            return;
        }
        n7.h hVarC = aVar.c(str);
        if (hVarC == null) {
            throw new IllegalArgumentException(a0.c.o("Cannot find marker with name ", str, "."));
        }
        o((int) (hVarC.f7340b + hVarC.f7341c));
    }

    public final void q(String str) {
        a aVar = this.f5161a;
        ArrayList arrayList = this.f5165f;
        if (aVar == null) {
            arrayList.add(new b(this, str, 1));
            return;
        }
        n7.h hVarC = aVar.c(str);
        if (hVarC == null) {
            throw new IllegalArgumentException(a0.c.o("Cannot find marker with name ", str, "."));
        }
        int i7 = (int) hVarC.f7340b;
        int i10 = ((int) hVarC.f7341c) + i7;
        if (this.f5161a == null) {
            arrayList.add(new e(this, i7, i10));
        } else {
            this.f5162b.k(i7, i10 + 0.99f);
        }
    }

    public final void r(int i7) {
        if (this.f5161a == null) {
            this.f5165f.add(new d(this, i7, 2));
        } else {
            u7.a aVar = this.f5162b;
            aVar.k(i7, (int) aVar.f9675l);
        }
    }

    public final void s(String str) {
        a aVar = this.f5161a;
        if (aVar == null) {
            this.f5165f.add(new b(this, str, 2));
            return;
        }
        n7.h hVarC = aVar.c(str);
        if (hVarC == null) {
            throw new IllegalArgumentException(a0.c.o("Cannot find marker with name ", str, "."));
        }
        r((int) hVarC.f7340b);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.f5174p = i7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        u7.c.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            int i7 = this.I;
            if (i7 == 2) {
                k();
                return visible;
            }
            if (i7 == 3) {
                m();
                return visible;
            }
        } else {
            if (this.f5162b.f9677n) {
                j();
                this.I = 3;
                return visible;
            }
            if (zIsVisible) {
                this.I = 1;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        k();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f5165f.clear();
        u7.a aVar = this.f5162b;
        aVar.i(true);
        aVar.e();
        aVar.g(aVar.d());
        if (isVisible()) {
            return;
        }
        this.I = 1;
    }

    public final void t(float f2) {
        a aVar = this.f5161a;
        if (aVar == null) {
            this.f5165f.add(new c(this, f2, 1));
            return;
        }
        this.f5162b.j(u7.e.d(aVar.f5140k, aVar.f5141l, f2));
        pa.d.e();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
