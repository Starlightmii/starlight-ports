package com.coui.appcompat.anim.ability;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;
import com.coui.appcompat.poplist.RoundFrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j1.n {
    public final j1.m A;
    public final p B;
    public final f C;
    public j1.q D;
    public volatile COUIPopupTouchMotionAnimator$AnimationType E;
    public int F;
    public int G;
    public float H;
    public float I;
    public boolean J;
    public volatile boolean K;
    public final Handler L;
    public final androidx.view.b M;

    public b(Context context) {
        super(context);
        this.E = COUIPopupTouchMotionAnimator$AnimationType.NONE;
        this.H = 0.5f;
        this.I = 0.5f;
        this.J = false;
        this.K = false;
        this.L = new Handler(Looper.getMainLooper());
        this.M = new androidx.view.b(this, 7);
        j1.m mVar = new j1.m();
        mVar.f10313a = 0.0f;
        mVar.f10314b = 0.0f;
        mVar.c = 1.0f;
        mVar.d = 1.0f;
        mVar.f10315e = 1.0f;
        mVar.f10316f = false;
        mVar.f10317g = 0;
        mVar.f10318h = 0;
        this.A = mVar;
        p pVar = new p(this);
        this.B = pVar;
        f fVar = pVar.f3219b;
        this.C = fVar;
        b(fVar);
    }

    public final void A() {
        COUIPopupTouchMotionAnimator$AnimationType cOUIPopupTouchMotionAnimator$AnimationType = this.E;
        COUIPopupTouchMotionAnimator$AnimationType cOUIPopupTouchMotionAnimator$AnimationType2 = COUIPopupTouchMotionAnimator$AnimationType.DISMISS;
        if (cOUIPopupTouchMotionAnimator$AnimationType == cOUIPopupTouchMotionAnimator$AnimationType2) {
            return;
        }
        this.E = cOUIPopupTouchMotionAnimator$AnimationType2;
        p pVar = this.B;
        pVar.f();
        pVar.f3230o = "dismiss";
        int iIncrementAndGet = pVar.f3229n.incrementAndGet();
        pVar.i();
        e1.a aVar = (e1.a) pVar.f3222g.getValue();
        pVar.f3219b.f3203h = true;
        pVar.b(null, pVar.f3223h.f3197a);
        pVar.k(false, aVar, new o(pVar, iIncrementAndGet, true));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    public final void B() {
        boolean z10;
        COUIPopupTouchMotionAnimator$AnimationType cOUIPopupTouchMotionAnimator$AnimationType = this.E;
        COUIPopupTouchMotionAnimator$AnimationType cOUIPopupTouchMotionAnimator$AnimationType2 = COUIPopupTouchMotionAnimator$AnimationType.POPUP;
        if (cOUIPopupTouchMotionAnimator$AnimationType == cOUIPopupTouchMotionAnimator$AnimationType2) {
            return;
        }
        COUIPopupTouchMotionAnimator$AnimationType cOUIPopupTouchMotionAnimator$AnimationType3 = this.E;
        COUIPopupTouchMotionAnimator$AnimationType cOUIPopupTouchMotionAnimator$AnimationType4 = COUIPopupTouchMotionAnimator$AnimationType.DISMISS;
        boolean z11 = cOUIPopupTouchMotionAnimator$AnimationType3 == cOUIPopupTouchMotionAnimator$AnimationType4;
        if (this.E == cOUIPopupTouchMotionAnimator$AnimationType4) {
            this.B.f();
            this.E = COUIPopupTouchMotionAnimator$AnimationType.NONE;
        }
        this.E = cOUIPopupTouchMotionAnimator$AnimationType2;
        if (z11) {
            float fE = this.C.e();
            float f3 = this.C.f3201f;
            if (fE < 0.6f || f3 > 0.15f) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        boolean z12 = cOUIPopupTouchMotionAnimator$AnimationType3 == COUIPopupTouchMotionAnimator$AnimationType.NONE || z10;
        p pVar = this.B;
        pVar.f();
        pVar.f3230o = "open";
        int iIncrementAndGet = pVar.f3229n.incrementAndGet();
        pVar.i();
        e1.a aVar = (e1.a) pVar.f3222g.getValue();
        pVar.f3219b.f3203h = true;
        if (z12) {
            pVar.f3223h.f3197a = 0.0f;
            pVar.f3224i.f3184a = 0.0f;
            pVar.f3225j.f3241a = 0.0f;
            p.a(pVar, 0.0f);
            pVar.e(null, 0.0f);
            pVar.b(null, 0.0f);
        } else {
            p.a(pVar, pVar.f3224i.f3184a);
            pVar.e(null, pVar.f3225j.f3241a);
            pVar.b(null, pVar.f3223h.f3197a);
        }
        pVar.k(true, aVar, new o(pVar, iIncrementAndGet, false));
    }

    @Override // j1.n, g1.d
    public final void c() {
        j1.m mVar = this.A;
        mVar.d();
        for (j1.d dVar : this.f9026a) {
            if (dVar != null && !(dVar instanceof c)) {
                dVar.d(mVar);
            }
        }
        if (!this.J) {
            float fE = this.C.e();
            float fV = v(fE);
            float fW = w(fE);
            mVar.c(COUIIComposeMotionUnit$Property.TRANSLATE_X, fV);
            mVar.c(COUIIComposeMotionUnit$Property.TRANSLATE_Y, fW);
        }
        for (g1.c cVar : this.f9027b) {
            if (cVar != null) {
                cVar.a(mVar);
            }
        }
    }

    @Override // j1.n
    public final void n() {
        this.K = true;
        this.L.removeCallbacks(this.M);
        this.B.f();
        this.E = COUIPopupTouchMotionAnimator$AnimationType.NONE;
        u();
        super.n();
    }

    public final void t() {
        for (j1.d dVar : this.f9026a) {
            if (dVar != null) {
                dVar.cancel();
            }
        }
        this.B.f();
        this.E = COUIPopupTouchMotionAnimator$AnimationType.NONE;
    }

    public final void u() {
        p pVar = this.B;
        pVar.l();
        pVar.f3220e = false;
        pVar.g();
        pVar.f3219b.f3202g = 0;
        RoundFrameLayout roundFrameLayout = pVar.c;
        if (roundFrameLayout != null) {
            hg.c.d(roundFrameLayout);
        }
        View viewJ = pVar.j();
        if (viewJ != null) {
            hg.c.d(viewJ);
        }
        hg.c.d(pVar.f3223h);
        hg.c.d(pVar.f3224i);
        hg.c.d(pVar.f3225j);
        pVar.f3219b.f3203h = false;
        this.D = null;
    }

    public final float v(float f3) {
        if (this.J) {
            return 0.0f;
        }
        return (1.0f - f3) * (0.5f - this.H) * this.F;
    }

    public final float w(float f3) {
        if (this.J) {
            return 0.0f;
        }
        return (1.0f - f3) * (0.5f - this.I) * this.G;
    }

    public final boolean x() {
        for (j1.d dVar : this.f9026a) {
            if (dVar != null && !dVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final void y() {
        if (this.K) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c();
        } else {
            this.L.removeCallbacks(this.M);
            this.L.post(this.M);
        }
    }

    public final void z(float f3, float f10, float f11, float f12) {
        this.H = f11 > 0.0f ? Math.max(0.0f, Math.min(1.0f, f3 / f11)) : 0.5f;
        this.I = f12 > 0.0f ? Math.max(0.0f, Math.min(1.0f, f10 / f12)) : 0.5f;
    }
}
