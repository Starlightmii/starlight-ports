package com.airbnb.lottie;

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
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class x extends Drawable implements Drawable.Callback, Animatable {
    public static final ThreadPoolExecutor O = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new q1.c());
    public RectF A;
    public f1.a B;
    public Rect C;
    public Rect D;
    public RectF E;
    public RectF F;
    public Matrix G;
    public Matrix H;
    public boolean I;
    public a J;
    public final Semaphore K;
    public final androidx.activity.b L;
    public float M;
    public int N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f2861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q1.d f2862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2863c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f2865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i1.a f2866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f0.c f2868i;
    public Map j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f2869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2871m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2872n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public m1.c f2873o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2874p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2875q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2876r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2877s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2878t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f0 f2879u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2880v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Matrix f2881w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Bitmap f2882x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Canvas f2883y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Rect f2884z;

    public x() {
        q1.d dVar = new q1.d();
        this.f2862b = dVar;
        this.f2863c = true;
        this.d = false;
        this.f2864e = false;
        this.N = 1;
        this.f2865f = new ArrayList();
        this.f2871m = false;
        this.f2872n = true;
        this.f2874p = 255;
        this.f2878t = false;
        this.f2879u = f0.f2803a;
        this.f2880v = false;
        this.f2881w = new Matrix();
        this.I = false;
        v vVar = new v(this);
        this.K = new Semaphore(1);
        this.L = new androidx.activity.b(8, this);
        this.M = -3.4028235E38f;
        dVar.addUpdateListener(vVar);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final void a(final j1.e eVar, final ColorFilter colorFilter, final q8.b bVar) {
        m1.c cVar = this.f2873o;
        if (cVar == null) {
            this.f2865f.add(new w() { // from class: com.airbnb.lottie.r
                @Override // com.airbnb.lottie.w
                public final void run() {
                    this.f2848a.a(eVar, colorFilter, bVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == j1.e.f6432c) {
            cVar.g(colorFilter, bVar);
        } else {
            j1.f fVar = eVar.f6434b;
            if (fVar != null) {
                fVar.g(colorFilter, bVar);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f2873o.h(eVar, 0, arrayList, new j1.e(new String[0]));
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ((j1.e) arrayList.get(i7)).f6434b.g(colorFilter, bVar);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (colorFilter == a0.f2785z) {
                s(this.f2862b.a());
            }
        }
    }

    public final boolean b() {
        return this.f2863c || this.d;
    }

    public final void c() {
        j jVar = this.f2861a;
        if (jVar == null) {
            return;
        }
        q8.b bVar = o1.q.f7514a;
        Rect rect = jVar.f2822k;
        List list = Collections.EMPTY_LIST;
        m1.c cVar = new m1.c(this, new m1.e(list, jVar, "__container", -1L, 1, -1L, null, list, new k1.d(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, 1, null, false, null, null, 1), jVar.j, jVar);
        this.f2873o = cVar;
        if (this.f2876r) {
            cVar.q(true);
        }
        this.f2873o.I = this.f2872n;
    }

    public final void d() {
        q1.d dVar = this.f2862b;
        if (dVar.f8406m) {
            dVar.cancel();
            if (!isVisible()) {
                this.N = 1;
            }
        }
        this.f2861a = null;
        this.f2873o = null;
        this.f2866g = null;
        this.M = -3.4028235E38f;
        dVar.f8405l = null;
        dVar.j = -2.14748365E9f;
        dVar.f8404k = 2.14748365E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f2;
        float fA;
        j jVar;
        m1.c cVar = this.f2873o;
        if (cVar == null) {
            return;
        }
        a aVar = this.J;
        if (aVar == null) {
            aVar = a.f2759a;
        }
        boolean z10 = aVar == a.f2760b;
        ThreadPoolExecutor threadPoolExecutor = O;
        Semaphore semaphore = this.K;
        androidx.activity.b bVar = this.L;
        q1.d dVar = this.f2862b;
        if (z10) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                if (!z10) {
                    return;
                } else {
                    if ((f2 > fA ? 1 : (f2 == fA ? 0 : -1)) == 0) {
                        return;
                    }
                }
            } finally {
                if (z10) {
                    semaphore.release();
                    if (cVar.H != dVar.a()) {
                        threadPoolExecutor.execute(bVar);
                    }
                }
            }
        }
        if (z10 && (jVar = this.f2861a) != null) {
            float f10 = this.M;
            float fA2 = dVar.a();
            this.M = fA2;
            if (Math.abs(fA2 - f10) * jVar.b() >= 50.0f) {
                s(dVar.a());
            }
        }
        if (this.f2864e) {
            try {
                if (this.f2880v) {
                    k(canvas, cVar);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused2) {
                q1.b.f8392a.getClass();
            }
        } else if (this.f2880v) {
            k(canvas, cVar);
        } else {
            g(canvas);
        }
        this.I = false;
    }

    public final void e() {
        j jVar = this.f2861a;
        if (jVar == null) {
            return;
        }
        f0 f0Var = this.f2879u;
        int i7 = jVar.f2826o;
        int iOrdinal = f0Var.ordinal();
        boolean z10 = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || i7 > 4)) {
            z10 = true;
        }
        this.f2880v = z10;
    }

    public final void g(Canvas canvas) {
        m1.c cVar = this.f2873o;
        j jVar = this.f2861a;
        if (cVar == null || jVar == null) {
            return;
        }
        Matrix matrix = this.f2881w;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            matrix.preScale(bounds.width() / jVar.f2822k.width(), bounds.height() / jVar.f2822k.height());
            matrix.preTranslate(bounds.left, bounds.top);
        }
        cVar.e(canvas, matrix, this.f2874p);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f2874p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        j jVar = this.f2861a;
        if (jVar == null) {
            return -1;
        }
        return jVar.f2822k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        j jVar = this.f2861a;
        if (jVar == null) {
            return -1;
        }
        return jVar.f2822k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final f0.c h() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f2868i == null) {
            f0.c cVar = new f0.c(getCallback(), 1);
            this.f2868i = cVar;
            String str = this.f2869k;
            if (str != null) {
                cVar.f5638b = str;
            }
        }
        return this.f2868i;
    }

    public final void i() {
        this.f2865f.clear();
        q1.d dVar = this.f2862b;
        dVar.g(true);
        Iterator it = dVar.f8398c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(dVar);
        }
        if (isVisible()) {
            return;
        }
        this.N = 1;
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
        if (this.I) {
            return;
        }
        this.I = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        q1.d dVar = this.f2862b;
        if (dVar == null) {
            return false;
        }
        return dVar.f8406m;
    }

    public final void j() {
        if (this.f2873o == null) {
            this.f2865f.add(new u(this, 1));
            return;
        }
        e();
        boolean zB = b();
        q1.d dVar = this.f2862b;
        if (zB || dVar.getRepeatCount() == 0) {
            if (isVisible()) {
                dVar.f8406m = true;
                boolean zD = dVar.d();
                Iterator it = dVar.f8397b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(dVar, zD);
                }
                dVar.h((int) (dVar.d() ? dVar.b() : dVar.c()));
                dVar.f8400f = 0L;
                dVar.f8403i = 0;
                if (dVar.f8406m) {
                    dVar.g(false);
                    Choreographer.getInstance().postFrameCallback(dVar);
                }
                this.N = 1;
            } else {
                this.N = 2;
            }
        }
        if (b()) {
            return;
        }
        m((int) (dVar.d < 0.0f ? dVar.c() : dVar.b()));
        dVar.g(true);
        dVar.e(dVar.d());
        if (isVisible()) {
            return;
        }
        this.N = 1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d6  */
    public final void k(Canvas canvas, m1.c cVar) {
        boolean z10;
        if (this.f2861a == null || cVar == null) {
            return;
        }
        if (this.f2883y == null) {
            this.f2883y = new Canvas();
            this.F = new RectF();
            this.G = new Matrix();
            this.H = new Matrix();
            this.f2884z = new Rect();
            this.A = new RectF();
            this.B = new f1.a(0);
            this.C = new Rect();
            this.D = new Rect();
            this.E = new RectF();
        }
        canvas.getMatrix(this.G);
        canvas.getClipBounds(this.f2884z);
        Rect rect = this.f2884z;
        this.A.set(rect.left, rect.top, rect.right, rect.bottom);
        this.G.mapRect(this.A);
        f(this.f2884z, this.A);
        if (this.f2872n) {
            this.F.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            cVar.a(this.F, null, false);
        }
        this.G.mapRect(this.F);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF = this.F;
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
            RectF rectF2 = this.F;
            Rect rect2 = this.f2884z;
            rectF2.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        int iCeil = (int) Math.ceil(this.F.width());
        int iCeil2 = (int) Math.ceil(this.F.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        Bitmap bitmap = this.f2882x;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.f2882x.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.f2882x = bitmapCreateBitmap;
            this.f2883y.setBitmap(bitmapCreateBitmap);
            this.I = true;
        } else if (this.f2882x.getWidth() > iCeil || this.f2882x.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f2882x, 0, 0, iCeil, iCeil2);
            this.f2882x = bitmapCreateBitmap2;
            this.f2883y.setBitmap(bitmapCreateBitmap2);
            this.I = true;
        }
        if (this.I) {
            Matrix matrix = this.f2881w;
            matrix.set(this.G);
            matrix.preScale(fWidth, fHeight);
            RectF rectF3 = this.F;
            matrix.postTranslate(-rectF3.left, -rectF3.top);
            this.f2882x.eraseColor(0);
            cVar.e(this.f2883y, matrix, this.f2874p);
            this.G.invert(this.H);
            this.H.mapRect(this.E, this.F);
            f(this.D, this.E);
        }
        this.C.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f2882x, this.C, this.D, this.B);
    }

    public final void l() {
        if (this.f2873o == null) {
            this.f2865f.add(new u(this, 0));
            return;
        }
        e();
        boolean zB = b();
        q1.d dVar = this.f2862b;
        if (zB || dVar.getRepeatCount() == 0) {
            if (isVisible()) {
                dVar.f8406m = true;
                dVar.g(false);
                Choreographer.getInstance().postFrameCallback(dVar);
                dVar.f8400f = 0L;
                if (dVar.d() && dVar.f8402h == dVar.c()) {
                    dVar.h(dVar.b());
                } else if (!dVar.d() && dVar.f8402h == dVar.b()) {
                    dVar.h(dVar.c());
                }
                Iterator it = dVar.f8398c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(dVar);
                }
                this.N = 1;
            } else {
                this.N = 3;
            }
        }
        if (b()) {
            return;
        }
        m((int) (dVar.d < 0.0f ? dVar.c() : dVar.b()));
        dVar.g(true);
        dVar.e(dVar.d());
        if (isVisible()) {
            return;
        }
        this.N = 1;
    }

    public final void m(int i7) {
        if (this.f2861a == null) {
            this.f2865f.add(new q(this, i7, 2));
        } else {
            this.f2862b.h(i7);
        }
    }

    public final void n(int i7) {
        if (this.f2861a == null) {
            this.f2865f.add(new q(this, i7, 0));
            return;
        }
        q1.d dVar = this.f2862b;
        dVar.i(dVar.j, i7 + 0.99f);
    }

    public final void o(String str) {
        j jVar = this.f2861a;
        if (jVar == null) {
            this.f2865f.add(new p(this, str, 1));
            return;
        }
        j1.h hVarD = jVar.d(str);
        if (hVarD == null) {
            throw new IllegalArgumentException(a0.c.o("Cannot find marker with name ", str, "."));
        }
        n((int) (hVarD.f6438b + hVarD.f6439c));
    }

    public final void p(String str) {
        j jVar = this.f2861a;
        ArrayList arrayList = this.f2865f;
        if (jVar == null) {
            arrayList.add(new p(this, str, 0));
            return;
        }
        j1.h hVarD = jVar.d(str);
        if (hVarD == null) {
            throw new IllegalArgumentException(a0.c.o("Cannot find marker with name ", str, "."));
        }
        int i7 = (int) hVarD.f6438b;
        int i10 = ((int) hVarD.f6439c) + i7;
        if (this.f2861a == null) {
            arrayList.add(new t(this, i7, i10));
        } else {
            this.f2862b.i(i7, i10 + 0.99f);
        }
    }

    public final void q(int i7) {
        if (this.f2861a == null) {
            this.f2865f.add(new q(this, i7, 1));
        } else {
            q1.d dVar = this.f2862b;
            dVar.i(i7, (int) dVar.f8404k);
        }
    }

    public final void r(String str) {
        j jVar = this.f2861a;
        if (jVar == null) {
            this.f2865f.add(new p(this, str, 2));
            return;
        }
        j1.h hVarD = jVar.d(str);
        if (hVarD == null) {
            throw new IllegalArgumentException(a0.c.o("Cannot find marker with name ", str, "."));
        }
        q((int) hVarD.f6438b);
    }

    public final void s(float f2) {
        j jVar = this.f2861a;
        if (jVar == null) {
            this.f2865f.add(new s(this, f2, 2));
        } else {
            this.f2862b.h(q1.f.e(jVar.f2823l, jVar.f2824m, f2));
        }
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
        this.f2874p = i7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        q1.b.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            int i7 = this.N;
            if (i7 == 2) {
                j();
                return visible;
            }
            if (i7 == 3) {
                l();
                return visible;
            }
        } else {
            if (this.f2862b.f8406m) {
                i();
                this.N = 3;
                return visible;
            }
            if (zIsVisible) {
                this.N = 1;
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
        j();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f2865f.clear();
        q1.d dVar = this.f2862b;
        dVar.g(true);
        dVar.e(dVar.d());
        if (isVisible()) {
            return;
        }
        this.N = 1;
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
