package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import android.animation.Animator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Animator.AnimatorListener {
    public final boolean a;
    public final com.oplus.systemui.plugins.seedling.engine.utils.d b;
    public final /* synthetic */ h c;

    public f(h hVar, boolean z, com.oplus.systemui.plugins.seedling.engine.utils.d dVar) {
        this.c = hVar;
        this.a = z;
        this.b = dVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        animation.removeListener(this);
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.b;
        if (dVar != null) {
            dVar.c(new e(animation, 3));
        }
        if (this.a) {
            this.c.r();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        animation.removeListener(this);
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.b;
        if (dVar != null) {
            dVar.c(new e(animation, 1));
        }
        if (this.a) {
            this.c.j();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.b;
        if (dVar != null) {
            dVar.c(new e(animation, 2));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.b;
        if (dVar != null) {
            dVar.c(new e(animation, 0));
        }
    }
}
