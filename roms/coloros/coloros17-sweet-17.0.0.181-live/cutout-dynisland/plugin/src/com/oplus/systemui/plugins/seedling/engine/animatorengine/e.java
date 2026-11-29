package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import android.animation.Animator;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Animator b;

    public /* synthetic */ e(Animator animator, int i) {
        this.a = i;
        this.b = animator;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Animator.AnimatorListener it = (Animator.AnimatorListener) obj;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAnimationStart(this.b);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAnimationEnd(this.b);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAnimationCancel(this.b);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAnimationCancel(this.b);
                break;
            case 4:
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAnimationEnd(this.b);
                break;
            case 5:
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAnimationStart(this.b);
                break;
            case 6:
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAnimationCancel(this.b);
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAnimationCancel(this.b);
                break;
        }
    }
}
