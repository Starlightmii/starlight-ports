package com.coui.appcompat.anim.ability;

import android.graphics.PointF;
import android.view.View;
import com.coui.appcompat.poplist.RoundFrameLayout;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public final Lazy A;
    public final g B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f3219b;
    public RoundFrameLayout c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f3220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PointF f3221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f3222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f3223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f3224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q f3225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f1.a f3226k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3227l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3228m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicInteger f3229n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f3230o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3231p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f3232q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Lazy f3233r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Lazy f3234s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Lazy f3235t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Lazy f3236u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Lazy f3237v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Lazy f3238w;
    public final Lazy x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Lazy f3239y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Lazy f3240z;

    public p(b popupAnimator) {
        kotlin.jvm.internal.j.g(popupAnimator, "popupAnimator");
        this.f3218a = popupAnimator;
        this.f3219b = new f(this, popupAnimator);
        this.f3221f = new PointF();
        this.f3222g = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$motionParams$2
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final e1.a mo43invoke() {
                return e1.b.f8628a;
            }
        });
        e eVar = new e();
        eVar.f3197a = 0.0f;
        this.f3223h = eVar;
        a aVar = new a();
        aVar.f3184a = 1.0f;
        this.f3224i = aVar;
        q qVar = new q();
        qVar.f3241a = 1.0f;
        this.f3225j = qVar;
        this.f3229n = new AtomicInteger(0);
        this.f3230o = "idle";
        int iIdentityHashCode = System.identityHashCode(this);
        this.f3231p = iIdentityHashCode;
        this.f3232q = androidx.view.e.f(iIdentityHashCode, "PopupMotion_");
        this.f3233r = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$openPathTProperty$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final k mo43invoke() {
                p pVar = this.this$0;
                return new k(pVar, androidx.view.e.f(pVar.f3231p, "popupPathT_open_"), "open");
            }
        });
        this.f3234s = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$dismissPathTProperty$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final k mo43invoke() {
                p pVar = this.this$0;
                return new k(pVar, androidx.view.e.f(pVar.f3231p, "popupPathT_dismiss_"), "dismiss");
            }
        });
        this.f3235t = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$openAlphaProperty$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final j mo43invoke() {
                p pVar = this.this$0;
                return new j(pVar, androidx.view.e.f(pVar.f3231p, "popupAlpha_open_"), "open");
            }
        });
        this.f3236u = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$dismissAlphaProperty$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final j mo43invoke() {
                p pVar = this.this$0;
                return new j(pVar, androidx.view.e.f(pVar.f3231p, "popupAlpha_dismiss_"), "dismiss");
            }
        });
        this.f3237v = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$openScaleProperty$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final n mo43invoke() {
                p pVar = this.this$0;
                return new n(pVar, androidx.view.e.f(pVar.f3231p, "popupScale_open_"), "open");
            }
        });
        this.f3238w = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$dismissScaleProperty$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final n mo43invoke() {
                p pVar = this.this$0;
                return new n(pVar, androidx.view.e.f(pVar.f3231p, "popupScale_dismiss_"), "dismiss");
            }
        });
        this.x = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$rtOpenPathTProperty$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final l mo43invoke() {
                p pVar = this.this$0;
                return new l(pVar, androidx.view.e.f(pVar.f3231p, "popupRtPathT_open_"));
            }
        });
        this.f3239y = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$rtDismissPathTProperty$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final l mo43invoke() {
                p pVar = this.this$0;
                return new l(pVar, androidx.view.e.f(pVar.f3231p, "popupRtPathT_dismiss_"));
            }
        });
        this.f3240z = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$rtOpenScaleProperty$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final m mo43invoke() {
                p pVar = this.this$0;
                return new m(pVar, androidx.view.e.f(pVar.f3231p, "popupRtScale_open_"));
            }
        });
        this.A = LazyKt.lazy(new sf.a() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$rtDismissScaleProperty$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final m mo43invoke() {
                p pVar = this.this$0;
                return new m(pVar, androidx.view.e.f(pVar.f3231p, "popupRtScale_dismiss_"));
            }
        });
        this.B = new g(this, 0);
    }

    public static void a(p pVar, float f3) {
        f fVar = pVar.f3219b;
        fVar.getClass();
        fVar.f3201f = hg.c.h(f3, 0.0f, 1.0f);
        fVar.f3199b.y();
    }

    public final void b(String str, float f3) {
        f1.a aVar;
        if ((str == null || h(str)) && (aVar = this.f3226k) != null) {
            PointF pointF = this.f3221f;
            v6.a.U(f3, aVar, pointF);
            this.f3219b.c = pointF.x;
            this.f3219b.d = pointF.y;
            this.f3218a.y();
        }
    }

    public final void c() {
        RoundFrameLayout roundFrameLayout;
        f1.a aVar;
        RoundFrameLayout roundFrameLayout2 = this.c;
        boolean z10 = false;
        if (roundFrameLayout2 != null && roundFrameLayout2.isAttachedToWindow() && this.f3220e && this.f3219b.f3202g != 0) {
            z10 = this.f3219b.f3203h;
        }
        if (!z10 || (roundFrameLayout = this.c) == null || (aVar = this.f3226k) == null) {
            return;
        }
        float f3 = this.f3223h.f3197a;
        PointF pointF = this.f3221f;
        v6.a.U(f3, aVar, pointF);
        float f10 = this.f3225j.f3241a;
        s4.a.V(roundFrameLayout, pointF.x + this.f3218a.v(f10), pointF.y + this.f3218a.w(f10), true);
        s4.a.T(roundFrameLayout, f10, f10, true);
    }

    public final void d(float f3) {
        RoundFrameLayout roundFrameLayout;
        f1.a aVar;
        RoundFrameLayout roundFrameLayout2 = this.c;
        boolean z10 = false;
        if (roundFrameLayout2 != null && roundFrameLayout2.isAttachedToWindow() && this.f3220e && this.f3219b.f3202g != 0) {
            z10 = this.f3219b.f3203h;
        }
        if (!z10 || (roundFrameLayout = this.c) == null || (aVar = this.f3226k) == null) {
            return;
        }
        PointF pointF = this.f3221f;
        v6.a.U(f3, aVar, pointF);
        float f10 = this.f3225j.f3241a;
        s4.a.V(roundFrameLayout, this.f3218a.v(f10) + pointF.x, this.f3218a.w(f10) + pointF.y, true);
    }

    public final void e(String str, float f3) {
        if (str == null || h(str)) {
            this.f3225j.f3241a = hg.c.g(f3, 0.0f);
            if (this.f3219b.i()) {
                this.f3219b.f3200e = hg.c.g(f3, 0.0f);
                this.f3218a.y();
            } else {
                f fVar = this.f3219b;
                fVar.f3200e = hg.c.g(f3, 0.0f);
                fVar.f3199b.y();
            }
        }
    }

    public final void f() {
        l();
        this.f3220e = false;
        this.f3219b.f3202g = 0;
        this.f3229n.incrementAndGet();
        this.f3230o = "idle";
        g();
        RoundFrameLayout roundFrameLayout = this.c;
        if (roundFrameLayout != null) {
            hg.c.d(roundFrameLayout);
        }
        View viewJ = j();
        if (viewJ != null) {
            hg.c.d(viewJ);
        }
        hg.c.d(this.f3223h);
        hg.c.d(this.f3224i);
        hg.c.d(this.f3225j);
        this.f3224i.f3184a = this.f3219b.f3201f;
        this.f3225j.f3241a = this.f3219b.e();
        this.f3219b.f3203h = false;
    }

    public final void g() {
        if (this.f3219b.i()) {
            q qVar = this.f3225j;
            qVar.f3241a = hg.c.g(qVar.f3241a, this.f3219b.e());
            this.f3219b.f3200e = hg.c.g(this.f3225j.f3241a, 0.0f);
        }
        this.f3219b.getClass();
    }

    public final boolean h(String str) {
        return this.f3219b.f3203h && kotlin.jvm.internal.j.b(this.f3230o, str);
    }

    public final void i() {
        float fH;
        f1.a aVar;
        e1.a aVar2 = (e1.a) this.f3222g.getValue();
        float f3 = aVar2.f8616a;
        float f10 = this.f3227l;
        float f11 = this.f3228m;
        float fH2 = hg.c.h(aVar2.d, 0.05f, 0.95f);
        float fH3 = hg.c.h(aVar2.f8618e, 0.05f, 0.95f);
        float f12 = 0.0f - f10;
        float f13 = 0.0f - f11;
        float fSqrt = (float) Math.sqrt((f13 * f13) + (f12 * f12));
        float f14 = 1.0f;
        if (fSqrt < 1.0f) {
            aVar = new f1.a(f10, f11, f10, f11, 0.0f, 0.0f);
        } else {
            float fH4 = hg.c.h(fH2, 0.05f, 0.95f);
            float fH5 = hg.c.h(fH3, 0.05f, 0.95f);
            if (fH4 <= fH5) {
                fH5 = fH4;
                fH4 = fH5;
            }
            if (fH4 - fH5 < 0.08f) {
                float fH6 = hg.c.h((fH5 + fH4) * 0.5f, 0.09f, 0.90999997f);
                float fH7 = hg.c.h(fH6 - 0.04f, 0.05f, 0.95f);
                fH4 = hg.c.h(fH6 + 0.04f, 0.05f, 0.95f);
                fH5 = fH7;
            }
            float f15 = aVar2.f8617b - f3;
            float f16 = 0.0f;
            if (f15 > 1.0E-4f) {
                fH = hg.c.h((fSqrt - f3) / f15, 0.0f, 1.0f);
            } else {
                fH = fSqrt > f3 ? 1.0f : 0.0f;
            }
            float fAbs = Math.abs(f12);
            float fAbs2 = Math.abs(f13);
            float fMin = aVar2.c * fH * (Math.min(fAbs, fAbs2) / (Math.max(fAbs, fAbs2) + 1.0E-4f));
            float f17 = 1.0f / fSqrt;
            float f18 = (-f13) * f17;
            float f19 = f17 * f12;
            if (f19 < 0.0f) {
                f18 = -f18;
                f19 = -f19;
            }
            if (Math.abs(f19) >= 0.001f) {
                f14 = f19;
                f16 = f18;
            }
            float f20 = f16 * fMin;
            float f21 = fMin * f14;
            aVar = new f1.a(f10, f11, (fH5 * f12) + f10 + f20, (fH5 * f13) + f11 + f21, (f12 * fH4) + f10 + f20, f21 + (fH4 * f13) + f11);
        }
        this.f3226k = aVar;
    }

    public final View j() {
        RoundFrameLayout roundFrameLayout = this.c;
        View view = this.d;
        return (roundFrameLayout != null && (roundFrameLayout.getUseBackgroundBlur() || view == null)) ? roundFrameLayout : view;
    }

    public final void k(boolean z10, e1.a aVar, o oVar) {
        a1.a aVar2;
        a1.a aVar3;
        a1.a aVar4;
        k kVar = z10 ? (k) this.f3233r.getValue() : (k) this.f3234s.getValue();
        float f3 = z10 ? 1.0f : 0.0f;
        e eVar = this.f3223h;
        Lazy lazy = com.coui.animatekit.core.manager.c.f3173f;
        com.coui.animatekit.core.manager.c cVarO = w.o();
        com.coui.animatekit.core.dsl.i iVar = new com.coui.animatekit.core.dsl.i(eVar);
        Float fValueOf = Float.valueOf(this.f3223h.f3197a);
        if (z10) {
            g3.b bVar = aVar.f8622i;
            aVar2 = new a1.a(bVar.f9081b, bVar.f9080a, aVar.f8620g, 0L);
        } else {
            g3.b bVar2 = aVar.f8625l;
            aVar2 = new a1.a(bVar2.f9081b, bVar2.f9080a, aVar.f8620g, 0L);
        }
        com.coui.animatekit.core.dsl.c.d(iVar, kVar, fValueOf, f3, aVar2);
        iVar.c = this.f3232q;
        iVar.d = new PopupMotionAnimateKitController$runLegacyMainThreadWaves$1$1(oVar);
        iVar.e(cVarO);
        j jVar = z10 ? (j) this.f3235t.getValue() : (j) this.f3236u.getValue();
        float f10 = z10 ? 1.0f : 0.0f;
        a aVar5 = this.f3224i;
        com.coui.animatekit.core.manager.c cVarO2 = w.o();
        com.coui.animatekit.core.dsl.i iVar2 = new com.coui.animatekit.core.dsl.i(aVar5);
        Float fValueOf2 = Float.valueOf(this.f3224i.f3184a);
        if (z10) {
            g3.b bVar3 = aVar.f8624k;
            aVar3 = new a1.a(bVar3.f9081b, bVar3.f9080a, 0.001f, 0L);
        } else {
            g3.b bVar4 = aVar.f8627n;
            aVar3 = new a1.a(bVar4.f9081b, bVar4.f9080a, 0.001f, 0L);
        }
        com.coui.animatekit.core.dsl.c.d(iVar2, jVar, fValueOf2, f10, aVar3);
        iVar2.c = this.f3232q;
        iVar2.d = new PopupMotionAnimateKitController$runLegacyMainThreadWaves$2$1(oVar);
        iVar2.e(cVarO2);
        n nVar = z10 ? (n) this.f3237v.getValue() : (n) this.f3238w.getValue();
        float f11 = z10 ? 1.0f : 0.0f;
        q qVar = this.f3225j;
        com.coui.animatekit.core.manager.c cVarO3 = w.o();
        com.coui.animatekit.core.dsl.i iVar3 = new com.coui.animatekit.core.dsl.i(qVar);
        Float fValueOf3 = Float.valueOf(this.f3225j.f3241a);
        if (z10) {
            g3.b bVar5 = aVar.f8623j;
            aVar4 = new a1.a(bVar5.f9081b, bVar5.f9080a, 0.001f, 0L);
        } else {
            g3.b bVar6 = aVar.f8626m;
            aVar4 = new a1.a(bVar6.f9081b, bVar6.f9080a, 0.001f, 0L);
        }
        com.coui.animatekit.core.dsl.c.d(iVar3, nVar, fValueOf3, f11, aVar4);
        iVar3.c = this.f3232q;
        iVar3.d = new PopupMotionAnimateKitController$runLegacyMainThreadWaves$3$1(oVar);
        iVar3.e(cVarO3);
    }

    public final void l() {
        RoundFrameLayout roundFrameLayout = this.c;
        if (roundFrameLayout != null) {
            roundFrameLayout.removeCallbacks(this.B);
        }
    }
}
