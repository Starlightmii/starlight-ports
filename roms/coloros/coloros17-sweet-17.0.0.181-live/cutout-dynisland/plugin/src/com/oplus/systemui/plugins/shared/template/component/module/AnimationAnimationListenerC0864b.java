package com.oplus.systemui.plugins.shared.template.component.module;

import android.view.animation.Animation;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.shared.template.component.model.C0857m;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.module.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationAnimationListenerC0864b implements Animation.AnimationListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ AnimationAnimationListenerC0864b(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }

    private final void e(Animation animation) {
    }

    private final void f(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        switch (this.a) {
            case 0:
                ((c) this.b).e.clearAnimation();
                break;
            case 1:
                c cVar = (c) this.b;
                cVar.e.clearAnimation();
                cVar.l = false;
                C0857m c0857m = cVar.m;
                if (c0857m != null) {
                    cVar.p(c0857m, L6.o0(c0857m.a, cVar.f));
                    cVar.m = null;
                    cVar.e.startAnimation(cVar.o);
                }
                break;
            default:
                ((com.oplus.systemui.plugins.shared.template.component.module.animator.c) this.b).c.b = null;
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i = this.a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i = this.a;
    }
}
