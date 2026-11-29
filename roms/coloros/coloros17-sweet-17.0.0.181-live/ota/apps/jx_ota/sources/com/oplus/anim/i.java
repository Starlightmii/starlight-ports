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
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.anim.model.layer.Layer$LayerType;
import com.oplus.anim.model.layer.Layer$MatteType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Drawable implements Drawable.Callback, Animatable {
    public RenderMode A;
    public boolean B;
    public final Matrix C;
    public Bitmap D;
    public Canvas E;
    public Rect F;
    public RectF G;
    public b8.a H;
    public Rect I;
    public Rect J;
    public RectF K;
    public RectF L;
    public Matrix M;
    public Matrix N;
    public boolean O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f7265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l8.a f7266b;
    public boolean c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EffectiveAnimationDrawable$OnVisibleAction f7268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f7269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e8.a f7270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f7271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.oplus.ota.enterprise.download.b f7272j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map f7273p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f7274r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7275s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7276t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f7277u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i8.e f7278v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7279w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7280y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7281z;

    public i() {
        l8.a aVar = new l8.a();
        this.f7266b = aVar;
        this.c = true;
        this.d = false;
        this.f7267e = false;
        this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.NONE;
        this.f7269g = new ArrayList();
        a2.d dVar = new a2.d(this, 5);
        this.f7276t = false;
        this.f7277u = true;
        this.f7279w = 255;
        this.A = RenderMode.AUTOMATIC;
        this.B = false;
        this.C = new Matrix();
        this.O = false;
        aVar.addUpdateListener(dVar);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final void a(final f8.f fVar, final ColorFilter colorFilter, final com.oplus.drs.core.rt.c cVar) {
        i8.e eVar = this.f7278v;
        if (eVar == null) {
            this.f7269g.add(new h() { // from class: com.oplus.anim.f
                @Override // com.oplus.anim.h
                public final void run() {
                    this.f7261a.a(fVar, colorFilter, cVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (fVar == f8.f.c) {
            eVar.g(colorFilter, cVar);
        } else {
            f8.g gVar = fVar.f8883b;
            if (gVar != null) {
                gVar.g(colorFilter, cVar);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f7278v.h(fVar, 0, arrayList, new f8.f(new String[0]));
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    ((f8.f) arrayList.get(i9)).f8883b.g(colorFilter, cVar);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (colorFilter == k.f7304z) {
                t(this.f7266b.b());
            }
        }
    }

    public final boolean b() {
        return this.c || this.d;
    }

    public final void c() {
        a aVar = this.f7265a;
        if (aVar == null) {
            return;
        }
        a8.d dVar = k8.t.f10740a;
        Rect rect = aVar.f7244j;
        i8.e eVar = new i8.e(this, new i8.g(Collections.emptyList(), aVar, "__container", -1L, Layer$LayerType.PRE_COMP, -1L, null, Collections.emptyList(), new g8.d(null, null, null, null, null, null, null, null, null), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, Collections.emptyList(), Layer$MatteType.NONE, null, false, null, null), aVar.f7243i, aVar);
        this.f7278v = eVar;
        if (this.f7280y) {
            eVar.r(true);
        }
        this.f7278v.H = this.f7277u;
    }

    public final void d() {
        l8.a aVar = this.f7266b;
        if (aVar.f11404t) {
            aVar.cancel();
            if (!isVisible()) {
                this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.NONE;
            }
        }
        this.f7265a = null;
        this.f7278v = null;
        this.f7270h = null;
        aVar.f11403s = null;
        aVar.f11401p = -2.14748365E9f;
        aVar.f11402r = 2.14748365E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f7267e) {
            try {
                if (this.B) {
                    l(canvas, this.f7278v);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused) {
                l8.c.f11407a.getClass();
            }
        } else if (this.B) {
            l(canvas, this.f7278v);
        } else {
            g(canvas);
        }
        this.O = false;
        re.c.x();
    }

    public final void e() {
        a aVar = this.f7265a;
        if (aVar == null) {
            return;
        }
        this.B = this.A.useSoftwareRendering(Build.VERSION.SDK_INT, aVar.f7248n, aVar.f7249o);
    }

    public final void g(Canvas canvas) {
        i8.e eVar = this.f7278v;
        a aVar = this.f7265a;
        if (eVar == null || aVar == null) {
            return;
        }
        Matrix matrix = this.C;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            matrix.preScale(bounds.width() / aVar.f7244j.width(), bounds.height() / aVar.f7244j.height());
            matrix.preTranslate(bounds.left, bounds.top);
        }
        eVar.e(canvas, matrix, this.f7279w);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f7279w;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        a aVar = this.f7265a;
        if (aVar == null) {
            return -1;
        }
        return aVar.f7244j.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        a aVar = this.f7265a;
        if (aVar == null) {
            return -1;
        }
        return aVar.f7244j.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final com.oplus.ota.enterprise.download.b h() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f7272j == null) {
            com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b(getCallback());
            this.f7272j = bVar;
            String str = this.f7274r;
            if (str != null) {
                bVar.f8020f = str;
            }
        }
        return this.f7272j;
    }

    public final boolean i() {
        l8.a aVar = this.f7266b;
        if (aVar == null) {
            return false;
        }
        return aVar.f11404t;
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
        if (this.O) {
            return;
        }
        this.O = true;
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
        this.f7269g.clear();
        l8.a aVar = this.f7266b;
        aVar.j(true);
        aVar.f();
        Iterator it = aVar.c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(aVar);
        }
        if (isVisible()) {
            return;
        }
        this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.NONE;
    }

    public final void k() {
        if (this.f7278v == null) {
            this.f7269g.add(new g(this, 0));
            return;
        }
        e();
        boolean zB = b();
        l8.a aVar = this.f7266b;
        if (zB || aVar.getRepeatCount() == 0) {
            if (isVisible()) {
                aVar.f11404t = true;
                aVar.g();
                boolean zE = aVar.e();
                Iterator it = aVar.f11394b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(aVar, zE);
                }
                aVar.l((int) (aVar.e() ? aVar.c() : aVar.d()));
                aVar.f11397g = 0L;
                aVar.f11400j = 0;
                if (aVar.f11404t) {
                    aVar.j(false);
                    Choreographer.getInstance().postFrameCallback(aVar);
                }
                this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.NONE;
            } else {
                this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.PLAY;
            }
        }
        if (b()) {
            return;
        }
        n((int) (aVar.f11395e < 0.0f ? aVar.d() : aVar.c()));
        aVar.j(true);
        aVar.f();
        aVar.h(aVar.e());
        if (isVisible()) {
            return;
        }
        this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.NONE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d5  */
    public final void l(Canvas canvas, i8.e eVar) {
        boolean z10;
        if (this.f7265a == null || eVar == null) {
            return;
        }
        if (this.E == null) {
            this.E = new Canvas();
            this.L = new RectF();
            this.M = new Matrix();
            this.N = new Matrix();
            this.F = new Rect();
            this.G = new RectF();
            this.H = new b8.a();
            this.I = new Rect();
            this.J = new Rect();
            this.K = new RectF();
        }
        canvas.getMatrix(this.M);
        canvas.getClipBounds(this.F);
        Rect rect = this.F;
        this.G.set(rect.left, rect.top, rect.right, rect.bottom);
        this.M.mapRect(this.G);
        f(this.F, this.G);
        if (this.f7277u) {
            this.L.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            eVar.a(this.L, null, false);
        }
        this.M.mapRect(this.L);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF = this.L;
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
            RectF rectF2 = this.L;
            Rect rect2 = this.F;
            rectF2.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        int iCeil = (int) Math.ceil(this.L.width());
        int iCeil2 = (int) Math.ceil(this.L.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        Bitmap bitmap = this.D;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.D.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.D = bitmapCreateBitmap;
            this.E.setBitmap(bitmapCreateBitmap);
            this.O = true;
        } else if (this.D.getWidth() > iCeil || this.D.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.D, 0, 0, iCeil, iCeil2);
            this.D = bitmapCreateBitmap2;
            this.E.setBitmap(bitmapCreateBitmap2);
            this.O = true;
        }
        if (this.O) {
            Matrix matrix = this.C;
            matrix.set(this.M);
            matrix.preScale(fWidth, fHeight);
            RectF rectF3 = this.L;
            matrix.postTranslate(-rectF3.left, -rectF3.top);
            this.D.eraseColor(0);
            eVar.e(this.E, matrix, this.f7279w);
            this.M.invert(this.N);
            this.N.mapRect(this.K, this.L);
            f(this.J, this.K);
        }
        this.I.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.D, this.I, this.J, this.H);
    }

    public final void m() {
        if (this.f7278v == null) {
            this.f7269g.add(new g(this, 1));
            return;
        }
        e();
        boolean zB = b();
        l8.a aVar = this.f7266b;
        if (zB || aVar.getRepeatCount() == 0) {
            if (isVisible()) {
                aVar.f11404t = true;
                aVar.j(false);
                Choreographer.getInstance().postFrameCallback(aVar);
                aVar.f11397g = 0L;
                if (aVar.e() && aVar.f11399i == aVar.d()) {
                    aVar.l(aVar.c());
                } else if (!aVar.e() && aVar.f11399i == aVar.c()) {
                    aVar.l(aVar.d());
                }
                aVar.g();
                Iterator it = aVar.c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(aVar);
                }
                this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.NONE;
            } else {
                this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.RESUME;
            }
        }
        if (b()) {
            return;
        }
        n((int) (aVar.f11395e < 0.0f ? aVar.d() : aVar.c()));
        aVar.j(true);
        aVar.f();
        aVar.h(aVar.e());
        if (isVisible()) {
            return;
        }
        this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.NONE;
    }

    public final void n(int i9) {
        if (this.f7265a == null) {
            this.f7269g.add(new d(this, i9, 1));
        } else {
            this.f7266b.l(i9);
        }
    }

    public final void o(int i9) {
        if (this.f7265a == null) {
            this.f7269g.add(new d(this, i9, 0));
            return;
        }
        l8.a aVar = this.f7266b;
        aVar.n(aVar.f11401p, i9 + 0.99f);
    }

    public final void p(String str) {
        a aVar = this.f7265a;
        if (aVar == null) {
            this.f7269g.add(new b(this, str, 0));
            return;
        }
        f8.h hVarC = aVar.c(str);
        if (hVarC == null) {
            throw new IllegalArgumentException(dc.a.u("Cannot find marker with name ", str, "."));
        }
        o((int) (hVarC.f8885b + hVarC.c));
    }

    public final void q(String str) {
        a aVar = this.f7265a;
        ArrayList arrayList = this.f7269g;
        if (aVar == null) {
            arrayList.add(new b(this, str, 1));
            return;
        }
        f8.h hVarC = aVar.c(str);
        if (hVarC == null) {
            throw new IllegalArgumentException(dc.a.u("Cannot find marker with name ", str, "."));
        }
        int i9 = (int) hVarC.f8885b;
        int i10 = ((int) hVarC.c) + i9;
        if (this.f7265a == null) {
            arrayList.add(new e(this, i9, i10));
        } else {
            this.f7266b.n(i9, i10 + 0.99f);
        }
    }

    public final void r(int i9) {
        if (this.f7265a == null) {
            this.f7269g.add(new d(this, i9, 2));
        } else {
            l8.a aVar = this.f7266b;
            aVar.n(i9, (int) aVar.f11402r);
        }
    }

    public final void s(String str) {
        a aVar = this.f7265a;
        if (aVar == null) {
            this.f7269g.add(new b(this, str, 2));
            return;
        }
        f8.h hVarC = aVar.c(str);
        if (hVarC == null) {
            throw new IllegalArgumentException(dc.a.u("Cannot find marker with name ", str, "."));
        }
        r((int) hVarC.f8885b);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f7279w = i9;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        l8.c.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            EffectiveAnimationDrawable$OnVisibleAction effectiveAnimationDrawable$OnVisibleAction = this.f7268f;
            if (effectiveAnimationDrawable$OnVisibleAction == EffectiveAnimationDrawable$OnVisibleAction.PLAY) {
                k();
            } else if (effectiveAnimationDrawable$OnVisibleAction == EffectiveAnimationDrawable$OnVisibleAction.RESUME) {
                m();
            }
        } else if (this.f7266b.f11404t) {
            j();
            this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.RESUME;
        } else if (zIsVisible) {
            this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.NONE;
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
        this.f7269g.clear();
        l8.a aVar = this.f7266b;
        aVar.j(true);
        aVar.f();
        aVar.h(aVar.e());
        if (isVisible()) {
            return;
        }
        this.f7268f = EffectiveAnimationDrawable$OnVisibleAction.NONE;
    }

    public final void t(float f3) {
        a aVar = this.f7265a;
        if (aVar == null) {
            this.f7269g.add(new c(this, f3, 1));
            return;
        }
        this.f7266b.l(l8.e.d(aVar.f7245k, aVar.f7246l, f3));
        re.c.x();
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
