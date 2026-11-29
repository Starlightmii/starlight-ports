package com.coui.appcompat.anim.ability;

import androidx.appcompat.app.l0;
import com.coui.appcompat.poplist.RoundFrameLayout;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3216b;
    public final WeakReference c;
    public final AtomicInteger d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f3217e;

    public o(p controller, int i9, boolean z10) {
        kotlin.jvm.internal.j.g(controller, "controller");
        this.f3215a = i9;
        this.f3216b = z10;
        this.c = new WeakReference(controller);
        this.d = new AtomicInteger(3);
        this.f3217e = new AtomicBoolean(false);
    }

    public final void a(boolean z10) {
        p pVar = (p) this.c.get();
        if (pVar == null) {
            return;
        }
        if (pVar.f3229n.get() == this.f3215a) {
            if (z10) {
                this.f3217e.set(true);
            }
            if (this.d.decrementAndGet() == 0) {
                boolean z11 = this.f3217e.get();
                boolean z12 = this.f3216b;
                if (pVar.f3229n.get() == this.f3215a) {
                    if (pVar.f3220e) {
                        pVar.l();
                        g gVar = new g(pVar, 1);
                        h hVar = new h(z11, z12, pVar);
                        RoundFrameLayout roundFrameLayout = pVar.c;
                        if (roundFrameLayout == null || !roundFrameLayout.isAttachedToWindow()) {
                            gVar.run();
                        } else {
                            roundFrameLayout.post(new l0(7, gVar, hVar));
                        }
                        pVar.f3220e = false;
                    } else if (!z11) {
                        if (z12) {
                            pVar.f3223h.f3197a = 0.0f;
                            pVar.f3224i.f3184a = 0.0f;
                            pVar.f3225j.f3241a = 0.0f;
                            p.a(pVar, 0.0f);
                            pVar.e(null, 0.0f);
                            pVar.b(null, 0.0f);
                        } else {
                            pVar.b(null, pVar.f3223h.f3197a);
                        }
                    }
                    f fVar = pVar.f3219b;
                    fVar.f3203h = false;
                    b bVar = fVar.f3199b;
                    bVar.E = COUIPopupTouchMotionAnimator$AnimationType.NONE;
                    if (z12) {
                        bVar.y();
                    }
                    j1.q qVar = bVar.D;
                    bVar.D = null;
                    if (qVar != null) {
                        qVar.r(bVar.C, z11, 0.0f, 0.0f);
                    }
                }
            }
        }
    }
}
