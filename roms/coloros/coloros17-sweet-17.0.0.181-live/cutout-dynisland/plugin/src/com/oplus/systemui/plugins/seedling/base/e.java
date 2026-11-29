package com.oplus.systemui.plugins.seedling.base;

import android.animation.Animator;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.common.transition.r;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Animator.AnimatorListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ g b;

    public e(g gVar) {
        this.b = gVar;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                o.t("CapsuleCard", "BaseWindowFragment", "Window animate cancel");
                break;
            default:
                this.b.o.set(true);
                o.t("CapsuleCard", "BaseWindowFragment", "window animator canceled");
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                o.t("CapsuleCard", "BaseWindowFragment", "Window animate end");
                g gVar = this.b;
                com.oplus.systemui.plugins.seedling.common.transition.c cVar = gVar.m;
                if (cVar != null) {
                    cVar.b();
                }
                gVar.e.b();
                break;
            default:
                r rVarT = r.j.t();
                g gVar2 = this.b;
                rVarT.f(gVar2.g.getLeash(), gVar2.o.get());
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                o.t("CapsuleCard", "BaseWindowFragment", "Window animate start");
                g gVar = this.b;
                com.oplus.systemui.plugins.seedling.common.transition.c cVar = gVar.m;
                if (cVar != null) {
                    cVar.c();
                }
                gVar.e.c();
                break;
        }
    }

    public e(g gVar, boolean z, boolean z2) {
        this.b = gVar;
    }
}
