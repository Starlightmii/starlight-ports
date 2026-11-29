package com.oplus.systemui.plugins.shared.template.animator.page;

import android.animation.Animator;
import android.view.ViewGroup;
import com.heytap.log.log.h;
import com.oplus.systemui.plugins.common.util.o;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;

    public /* synthetic */ b(h hVar, int i) {
        this.a = i;
        this.b = hVar;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                o.d("Template", "CapsuleWidthChangedTransition", "doOnCancel", null, 8);
                h hVar = this.b;
                ((ViewGroup) hVar.c).setTranslationX(0.0f);
                ((ViewGroup) hVar.d).setTranslationX(0.0f);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                o.d("Template", "CapsuleWidthChangedTransition", "doOnEnd", null, 8);
                h hVar = this.b;
                ((ViewGroup) hVar.c).setTranslationX(0.0f);
                ((ViewGroup) hVar.d).setTranslationX(0.0f);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
    }
}
