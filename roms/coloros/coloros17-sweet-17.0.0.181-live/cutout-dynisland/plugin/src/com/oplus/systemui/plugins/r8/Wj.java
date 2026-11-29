package com.oplus.systemui.plugins.r8;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0797f;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Wj implements InterfaceC0750a0, com.oplus.systemui.plugins.seedling.card.ui.view.touch.a {
    public boolean b;
    public final Object c;

    public Wj(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
        this.b = z;
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void b(View view) {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar;
        Intrinsics.checkNotNullParameter(view, "view");
        InstantContainer instantContainer = (InstantContainer) this.c;
        if (instantContainer.n == null || (sVar = instantContainer.e) == null) {
            return;
        }
        sVar.g(com.oplus.systemui.plugins.seedling.card.ui.model.l.m);
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void g(View view, MotionEvent mv) {
        O3 o3;
        float f;
        float fMax;
        float fMax2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mv, "mv");
        if (!this.b || (o3 = ((InstantContainer) this.c).j) == null) {
            return;
        }
        ValueAnimator valueAnimator = o3.c;
        if (valueAnimator.isRunning()) {
            valueAnimator.pause();
        }
        if (o3.j == Float.MAX_VALUE || o3.k == Float.MAX_VALUE) {
            return;
        }
        if (o3.l == Float.MAX_VALUE && o3.m == Float.MAX_VALUE) {
            float fAbs = Math.abs(mv.getRawX() - o3.j);
            float fAbs2 = Math.abs(mv.getRawY() - o3.k);
            if (fAbs == 0.0f && fAbs2 == 0.0f) {
                return;
            }
            int i = o3.e;
            if ((i & 15) == 0) {
                return;
            }
            int i2 = i & 3;
            float f2 = o3.o;
            if (i2 != 0 && (i & 12) == 0 && fAbs < fAbs2 * f2) {
                o3.c();
                return;
            } else if (i2 == 0 && (i & 12) != 0 && fAbs2 < fAbs * f2) {
                o3.c();
                return;
            }
        }
        o3.l = mv.getRawX();
        float rawY = mv.getRawY();
        o3.m = rawY;
        float f3 = o3.l;
        if (!o3.A) {
            o3.A = true;
        }
        float f4 = o3.t;
        View view2 = o3.d;
        if (f4 == Float.MAX_VALUE || o3.u == Float.MAX_VALUE) {
            o3.t = view2.getTranslationX();
            o3.u = view2.getTranslationY();
        }
        int i3 = o3.e;
        int i4 = i3 & 1;
        float f5 = o3.p;
        float f6 = i4 != 0 ? o3.t - f5 : o3.t;
        float f7 = (i3 & 2) != 0 ? o3.t + f5 : o3.t;
        int i5 = i3 & 4;
        float f8 = o3.q;
        float f9 = i5 != 0 ? o3.u - f8 : o3.u;
        float f10 = (i3 & 8) != 0 ? o3.u + f8 : o3.u;
        if ((i3 & 3) != 0) {
            f = Float.MAX_VALUE;
            fMax = Math.max(f6, Math.min(f7, view2.getTranslationX() + ((1.0f - (Math.abs(view2.getTranslationX() - o3.t) / f5)) * (f3 - o3.r) * o3.n)));
        } else {
            f = Float.MAX_VALUE;
            fMax = Float.MAX_VALUE;
        }
        if ((o3.e & 12) != 0) {
            fMax2 = Math.max(f9, Math.min(f10, view2.getTranslationY() + ((1.0f - (Math.abs(view2.getTranslationY() - o3.u) / f8)) * (rawY - o3.s) * o3.n)));
        } else {
            fMax2 = f;
        }
        if (!o3.z && o3.f == 15) {
            if (fMax != f && fMax2 != f) {
                o3.f = Math.abs(o3.t - fMax) > Math.abs(o3.u - fMax2) ? 3 : 12;
            }
            if (fMax != f && fMax2 == f) {
                o3.f = 3;
            }
            if (fMax == f && fMax2 != f) {
                o3.f = 12;
            }
        }
        if (fMax != f && (o3.f & 3) != 0) {
            view2.setTranslationX(fMax);
        }
        if (fMax2 != f && (o3.f & 12) != 0) {
            view2.setTranslationY(fMax2);
        }
        o3.r = o3.l;
        o3.s = o3.m;
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void h(View view) {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar;
        Intrinsics.checkNotNullParameter(view, "view");
        InstantContainer instantContainer = (InstantContainer) this.c;
        if (instantContainer.n == null || (sVar = instantContainer.e) == null) {
            return;
        }
        sVar.g(com.oplus.systemui.plugins.seedling.card.ui.model.l.e);
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void i(View view, MotionEvent mv) {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mv, "mv");
        InstantContainer instantContainer = (InstantContainer) this.c;
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = instantContainer.n;
        if (nVar != null && (view2 = nVar.c) != null) {
            view2.setPivotY(0.0f);
        }
        this.b = false;
        if (!instantContainer.h) {
            this.b = true;
            O3 o3 = instantContainer.j;
            if (o3 != null) {
                o3.a(mv);
            }
        }
        if (instantContainer.n == null || (sVar = instantContainer.e) == null) {
            return;
        }
        sVar.g(com.oplus.systemui.plugins.seedling.card.ui.model.l.c);
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void j(View view) {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean z = this.b;
        InstantContainer instantContainer = (InstantContainer) this.c;
        if (z) {
            O3 o3 = instantContainer.j;
            if (o3 != null) {
                o3.b();
            }
            this.b = false;
        }
        if (instantContainer.n == null || !Intrinsics.areEqual(view, instantContainer.g) || (sVar = instantContainer.e) == null) {
            return;
        }
        sVar.g(com.oplus.systemui.plugins.seedling.card.ui.model.l.d);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u((Context) this.c).i(this.b);
        View view = null;
        CapsuleContainer capsuleContainerL = hVarI != null ? hVarI.l() : null;
        CapsuleView capsuleViewF = capsuleContainerL != null ? capsuleContainerL.f(capsuleContainerL.l) : null;
        if (capsuleViewF != null && (viewItem = capsuleViewF.getViewItem()) != null) {
            view = viewItem.b;
        }
        if (capsuleContainerL != null && capsuleViewF != null && view != null) {
            com.oplus.systemui.plugins.seedling.capsule.animation.E e = new com.oplus.systemui.plugins.seedling.capsule.animation.E(capsuleContainerL, 0);
            hVar.f(new C0797f(capsuleContainerL, 4));
            hVar.t(e);
            return hVar;
        }
        com.oplus.systemui.plugins.common.util.o.B("Capsule", "MiniAppearAnimatorScene", "buildScene fail: capsuleContainer=" + capsuleContainerL + " capsuleView=" + capsuleViewF, 8);
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void s(View view) {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar;
        Intrinsics.checkNotNullParameter(view, "view");
        InstantContainer instantContainer = (InstantContainer) this.c;
        if (instantContainer.n == null || (sVar = instantContainer.e) == null) {
            return;
        }
        sVar.g(com.oplus.systemui.plugins.seedling.card.ui.model.l.k);
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void t(View view) {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar;
        Intrinsics.checkNotNullParameter(view, "view");
        InstantContainer instantContainer = (InstantContainer) this.c;
        if (instantContainer.n == null || (sVar = instantContainer.e) == null) {
            return;
        }
        sVar.g(com.oplus.systemui.plugins.seedling.card.ui.model.l.i);
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void w(View view) {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar;
        Intrinsics.checkNotNullParameter(view, "view");
        InstantContainer instantContainer = (InstantContainer) this.c;
        if (instantContainer.n == null || (sVar = instantContainer.e) == null) {
            return;
        }
        sVar.g(com.oplus.systemui.plugins.seedling.card.ui.model.l.l);
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public boolean z() {
        return ((InstantContainer) this.c).k;
    }

    public Wj(InstantContainer instantContainer) {
        this.c = instantContainer;
    }

    public Wj(String str, boolean z) {
        this.b = z;
        this.c = str;
    }
}
