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
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.r8.AbstractC0068bf;
import com.oplus.systemui.plugins.r8.AbstractC0178fe;
import com.oplus.systemui.plugins.r8.C0123de;
import com.oplus.systemui.plugins.r8.C0150ee;
import com.oplus.systemui.plugins.r8.C0222h2;
import com.oplus.systemui.plugins.r8.C0346lf;
import com.oplus.systemui.plugins.r8.C0541sf;
import com.oplus.systemui.plugins.r8.C0569tf;
import com.oplus.systemui.plugins.r8.C0625vf;
import com.oplus.systemui.plugins.r8.C0653wf;
import com.oplus.systemui.plugins.r8.C0667x1;
import com.oplus.systemui.plugins.r8.C0681xf;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.r8.Ef;
import com.oplus.systemui.plugins.r8.Fg;
import com.oplus.systemui.plugins.r8.If;
import com.oplus.systemui.plugins.r8.InterfaceC0737zf;
import com.oplus.systemui.plugins.r8.Jf;
import com.oplus.systemui.plugins.r8.K0;
import com.oplus.systemui.plugins.r8.N6;
import com.oplus.systemui.plugins.r8.Ud;
import com.oplus.systemui.plugins.r8.Vd;
import com.oplus.systemui.plugins.r8.Vf;
import com.oplus.systemui.plugins.r8.Z6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable implements Drawable.Callback, Animatable {
    public static final List P = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
    public static final ThreadPoolExecutor Q = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new If());
    public Canvas A;
    public Rect B;
    public RectF C;
    public C0123de D;
    public Rect E;
    public Rect F;
    public RectF G;
    public RectF H;
    public Matrix I;
    public Matrix J;
    public boolean K;
    public AsyncUpdates L;
    public final Semaphore M;
    public final x N;
    public float O;
    public C0346lf b;
    public final Jf c;
    public boolean d;
    public boolean e;
    public boolean f;
    public LottieDrawable$OnVisibleAction g;
    public final ArrayList h;
    public C0222h2 i;
    public String j;
    public N6 k;
    public Map l;
    public String m;
    public boolean n;
    public boolean o;
    public boolean p;
    public Z6 q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public RenderMode w;
    public boolean x;
    public final Matrix y;
    public Bitmap z;

    public b() {
        Jf jf = new Jf();
        this.c = jf;
        this.d = true;
        this.e = false;
        this.f = false;
        this.g = LottieDrawable$OnVisibleAction.b;
        this.h = new ArrayList();
        this.o = false;
        this.p = true;
        this.r = 255;
        this.v = false;
        this.w = RenderMode.b;
        this.x = false;
        this.y = new Matrix();
        this.K = false;
        C0709yf c0709yf = new C0709yf(0, this);
        this.M = new Semaphore(1);
        this.N = new x(10, this);
        this.O = -3.4028235E38f;
        jf.addUpdateListener(c0709yf);
    }

    public static void f(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final void a(final Ud ud, final ColorFilter colorFilter, final C0667x1 c0667x1) {
        Z6 z6 = this.q;
        if (z6 == null) {
            this.h.add(new InterfaceC0737zf() { // from class: com.oplus.systemui.plugins.r8.uf
                @Override // com.oplus.systemui.plugins.r8.InterfaceC0737zf
                public final void run() {
                    this.a.a(ud, colorFilter, c0667x1);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (ud == Ud.c) {
            z6.d(colorFilter, c0667x1);
        } else {
            Vd vd = ud.b;
            if (vd != null) {
                vd.d(colorFilter, c0667x1);
            } else {
                ArrayList arrayList = new ArrayList();
                this.q.f(ud, 0, arrayList, new Ud(new String[0]));
                for (int i = 0; i < arrayList.size(); i++) {
                    ((Ud) arrayList.get(i)).b.d(colorFilter, c0667x1);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (colorFilter == Ef.z) {
                t(this.c.a());
            }
        }
    }

    public final boolean b() {
        return this.d || this.e;
    }

    public final void c() {
        C0346lf c0346lf = this.b;
        if (c0346lf == null) {
            return;
        }
        C0667x1 c0667x1 = AbstractC0178fe.a;
        Rect rect = c0346lf.k;
        List list = Collections.EMPTY_LIST;
        Z6 z6 = new Z6(this, new C0150ee(list, c0346lf, "__container", -1L, Layer$LayerType.b, -1L, null, list, new K0(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, Layer$MatteType.b, null, false, null, null, LBlendMode.b), c0346lf.j, c0346lf);
        this.q = z6;
        if (this.t) {
            z6.q(true);
        }
        this.q.I = this.p;
    }

    public final void d() {
        Jf jf = this.c;
        if (jf.n) {
            jf.cancel();
            if (!isVisible()) {
                this.g = LottieDrawable$OnVisibleAction.b;
            }
        }
        this.b = null;
        this.q = null;
        this.i = null;
        this.O = -3.4028235E38f;
        jf.m = null;
        jf.k = -2.14748365E9f;
        jf.l = 2.14748365E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f;
        float fA;
        C0346lf c0346lf;
        Z6 z6 = this.q;
        if (z6 == null) {
            return;
        }
        AsyncUpdates asyncUpdates = this.L;
        if (asyncUpdates == null) {
            asyncUpdates = AsyncUpdates.b;
        }
        boolean z = asyncUpdates == AsyncUpdates.c;
        ThreadPoolExecutor threadPoolExecutor = Q;
        Semaphore semaphore = this.M;
        x xVar = this.N;
        Jf jf = this.c;
        if (z) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                if (!z) {
                    return;
                } else {
                    if ((f > fA ? 1 : (f == fA ? 0 : -1)) == 0) {
                        return;
                    }
                }
            } finally {
                if (z) {
                    semaphore.release();
                    if (z6.H != jf.a()) {
                        threadPoolExecutor.execute(xVar);
                    }
                }
            }
        }
        if (z && (c0346lf = this.b) != null) {
            float f2 = this.O;
            float fA2 = jf.a();
            this.O = fA2;
            if (Math.abs(fA2 - f2) * c0346lf.b() >= 50.0f) {
                t(jf.a());
            }
        }
        if (this.f) {
            try {
                if (this.x) {
                    l(canvas, z6);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused2) {
                AbstractC0068bf.a.getClass();
            }
        } else if (this.x) {
            l(canvas, z6);
        } else {
            g(canvas);
        }
        this.K = false;
    }

    public final void e() {
        C0346lf c0346lf = this.b;
        if (c0346lf == null) {
            return;
        }
        RenderMode renderMode = this.w;
        int i = c0346lf.o;
        int iOrdinal = renderMode.ordinal();
        boolean z = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || i > 4)) {
            z = true;
        }
        this.x = z;
    }

    public final void g(Canvas canvas) {
        Z6 z6 = this.q;
        C0346lf c0346lf = this.b;
        if (z6 == null || c0346lf == null) {
            return;
        }
        Matrix matrix = this.y;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            matrix.preScale(bounds.width() / c0346lf.k.width(), bounds.height() / c0346lf.k.height());
            matrix.preTranslate(bounds.left, bounds.top);
        }
        z6.g(canvas, matrix, this.r);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.r;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        C0346lf c0346lf = this.b;
        if (c0346lf == null) {
            return -1;
        }
        return c0346lf.k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        C0346lf c0346lf = this.b;
        if (c0346lf == null) {
            return -1;
        }
        return c0346lf.k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final N6 h() {
        if (getCallback() == null) {
            return null;
        }
        if (this.k == null) {
            N6 n6 = new N6(getCallback());
            this.k = n6;
            String str = this.m;
            if (str != null) {
                n6.f = str;
            }
        }
        return this.k;
    }

    public final boolean i() {
        Jf jf = this.c;
        if (jf == null) {
            return false;
        }
        return jf.n;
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
        if (this.K) {
            return;
        }
        this.K = true;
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
        this.h.clear();
        Jf jf = this.c;
        jf.g(true);
        Iterator it = jf.d.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(jf);
        }
        if (isVisible()) {
            return;
        }
        this.g = LottieDrawable$OnVisibleAction.b;
    }

    public final void k() {
        if (this.q == null) {
            this.h.add(new C0681xf(this, 1));
            return;
        }
        e();
        boolean zB = b();
        LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = LottieDrawable$OnVisibleAction.b;
        Jf jf = this.c;
        if (zB || jf.getRepeatCount() == 0) {
            if (isVisible()) {
                jf.n = true;
                boolean zD = jf.d();
                Iterator it = jf.c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(jf, zD);
                }
                jf.h((int) (jf.d() ? jf.b() : jf.c()));
                jf.g = 0L;
                jf.j = 0;
                if (jf.n) {
                    jf.g(false);
                    Choreographer.getInstance().postFrameCallback(jf);
                }
                this.g = lottieDrawable$OnVisibleAction;
            } else {
                this.g = LottieDrawable$OnVisibleAction.c;
            }
        }
        if (b()) {
            return;
        }
        Iterator it2 = P.iterator();
        Vf vfD = null;
        while (it2.hasNext()) {
            vfD = this.b.d((String) it2.next());
            if (vfD != null) {
                break;
            }
        }
        if (vfD != null) {
            n((int) vfD.b);
        } else {
            n((int) (jf.e < 0.0f ? jf.c() : jf.b()));
        }
        jf.g(true);
        jf.e(jf.d());
        if (isVisible()) {
            return;
        }
        this.g = lottieDrawable$OnVisibleAction;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d5  */
    public final void l(Canvas canvas, Z6 z6) {
        boolean z;
        if (this.b == null || z6 == null) {
            return;
        }
        if (this.A == null) {
            this.A = new Canvas();
            this.H = new RectF();
            this.I = new Matrix();
            this.J = new Matrix();
            this.B = new Rect();
            this.C = new RectF();
            this.D = new C0123de();
            this.E = new Rect();
            this.F = new Rect();
            this.G = new RectF();
        }
        canvas.getMatrix(this.I);
        canvas.getClipBounds(this.B);
        Rect rect = this.B;
        this.C.set(rect.left, rect.top, rect.right, rect.bottom);
        this.I.mapRect(this.C);
        f(this.C, this.B);
        if (this.p) {
            this.H.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            z6.a(this.H, null, false);
        }
        this.I.mapRect(this.H);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF = this.H;
        rectF.set(rectF.left * fWidth, rectF.top * fHeight, rectF.right * fWidth, rectF.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z = !((ViewGroup) parent).getClipChildren();
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            RectF rectF2 = this.H;
            Rect rect2 = this.B;
            rectF2.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        int iCeil = (int) Math.ceil(this.H.width());
        int iCeil2 = (int) Math.ceil(this.H.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        Bitmap bitmap = this.z;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.z.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.z = bitmapCreateBitmap;
            this.A.setBitmap(bitmapCreateBitmap);
            this.K = true;
        } else if (this.z.getWidth() > iCeil || this.z.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.z, 0, 0, iCeil, iCeil2);
            this.z = bitmapCreateBitmap2;
            this.A.setBitmap(bitmapCreateBitmap2);
            this.K = true;
        }
        if (this.K) {
            Matrix matrix = this.y;
            matrix.set(this.I);
            matrix.preScale(fWidth, fHeight);
            RectF rectF3 = this.H;
            matrix.postTranslate(-rectF3.left, -rectF3.top);
            this.z.eraseColor(0);
            z6.g(this.A, matrix, this.r);
            this.I.invert(this.J);
            this.J.mapRect(this.G, this.H);
            f(this.G, this.F);
        }
        this.E.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.z, this.E, this.F, this.D);
    }

    public final void m() {
        if (this.q == null) {
            this.h.add(new C0681xf(this, 0));
            return;
        }
        e();
        boolean zB = b();
        LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = LottieDrawable$OnVisibleAction.b;
        Jf jf = this.c;
        if (zB || jf.getRepeatCount() == 0) {
            if (isVisible()) {
                jf.n = true;
                jf.g(false);
                Choreographer.getInstance().postFrameCallback(jf);
                jf.g = 0L;
                if (jf.d() && jf.i == jf.c()) {
                    jf.h(jf.b());
                } else if (!jf.d() && jf.i == jf.b()) {
                    jf.h(jf.c());
                }
                Iterator it = jf.d.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(jf);
                }
                this.g = lottieDrawable$OnVisibleAction;
            } else {
                this.g = LottieDrawable$OnVisibleAction.d;
            }
        }
        if (b()) {
            return;
        }
        n((int) (jf.e < 0.0f ? jf.c() : jf.b()));
        jf.g(true);
        jf.e(jf.d());
        if (isVisible()) {
            return;
        }
        this.g = lottieDrawable$OnVisibleAction;
    }

    public final void n(int i) {
        if (this.b == null) {
            this.h.add(new C0569tf(this, i, 2));
        } else {
            this.c.h(i);
        }
    }

    public final void o(int i) {
        if (this.b == null) {
            this.h.add(new C0569tf(this, i, 0));
            return;
        }
        Jf jf = this.c;
        jf.i(jf.k, i + 0.99f);
    }

    public final void p(String str) {
        C0346lf c0346lf = this.b;
        if (c0346lf == null) {
            this.h.add(new C0541sf(this, str, 1));
            return;
        }
        Vf vfD = c0346lf.d(str);
        if (vfD == null) {
            throw new IllegalArgumentException(com.heytap.log.a.C("Cannot find marker with name ", str, "."));
        }
        o((int) (vfD.b + vfD.c));
    }

    public final void q(String str) {
        C0346lf c0346lf = this.b;
        ArrayList arrayList = this.h;
        if (c0346lf == null) {
            arrayList.add(new C0541sf(this, str, 0));
            return;
        }
        Vf vfD = c0346lf.d(str);
        if (vfD == null) {
            throw new IllegalArgumentException(com.heytap.log.a.C("Cannot find marker with name ", str, "."));
        }
        int i = (int) vfD.b;
        int i2 = ((int) vfD.c) + i;
        if (this.b == null) {
            arrayList.add(new C0653wf(this, i, i2));
        } else {
            this.c.i(i, i2 + 0.99f);
        }
    }

    public final void r(int i) {
        if (this.b == null) {
            this.h.add(new C0569tf(this, i, 1));
        } else {
            Jf jf = this.c;
            jf.i(i, (int) jf.l);
        }
    }

    public final void s(String str) {
        C0346lf c0346lf = this.b;
        if (c0346lf == null) {
            this.h.add(new C0541sf(this, str, 2));
            return;
        }
        Vf vfD = c0346lf.d(str);
        if (vfD == null) {
            throw new IllegalArgumentException(com.heytap.log.a.C("Cannot find marker with name ", str, "."));
        }
        r((int) vfD.b);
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
    public final void setAlpha(int i) {
        this.r = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        AbstractC0068bf.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = LottieDrawable$OnVisibleAction.d;
        if (z) {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction2 = this.g;
            if (lottieDrawable$OnVisibleAction2 == LottieDrawable$OnVisibleAction.c) {
                k();
                return visible;
            }
            if (lottieDrawable$OnVisibleAction2 == lottieDrawable$OnVisibleAction) {
                m();
                return visible;
            }
        } else {
            if (this.c.n) {
                j();
                this.g = lottieDrawable$OnVisibleAction;
                return visible;
            }
            if (zIsVisible) {
                this.g = LottieDrawable$OnVisibleAction.b;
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
        this.h.clear();
        Jf jf = this.c;
        jf.g(true);
        jf.e(jf.d());
        if (isVisible()) {
            return;
        }
        this.g = LottieDrawable$OnVisibleAction.b;
    }

    public final void t(float f) {
        C0346lf c0346lf = this.b;
        if (c0346lf == null) {
            this.h.add(new C0625vf(this, f, 2));
        } else {
            this.c.h(Fg.e(c0346lf.l, c0346lf.m, f));
        }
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
