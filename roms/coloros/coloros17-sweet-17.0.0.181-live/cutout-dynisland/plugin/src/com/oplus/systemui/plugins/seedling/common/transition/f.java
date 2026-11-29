package com.oplus.systemui.plugins.seedling.common.transition;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements g {
    public final i a;
    public final Function0 b;
    public boolean c;
    public final /* synthetic */ j d;

    public f(j jVar, i iVar, Function0 onAnimationComplete) {
        Intrinsics.checkNotNullParameter(onAnimationComplete, "onAnimationComplete");
        this.d = jVar;
        this.a = iVar;
        this.b = onAnimationComplete;
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void a() {
        this.c = true;
        i iVar = this.a;
        if (iVar != null) {
            iVar.a();
        }
        ((ActivityTransitionAnimator$Runner$1) this.b).invoke();
        ((r) this.d.a.c).d(null);
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void b() {
        i iVar = this.a;
        if (iVar != null) {
            iVar.b();
        }
        if (this.c) {
            return;
        }
        ((ActivityTransitionAnimator$Runner$1) this.b).invoke();
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void c() {
        i iVar = this.a;
        if (iVar != null) {
            iVar.c();
        }
    }
}
