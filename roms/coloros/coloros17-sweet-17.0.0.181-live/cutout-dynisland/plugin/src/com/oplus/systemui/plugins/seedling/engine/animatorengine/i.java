package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import android.animation.Animator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {
    public final long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k fragment, long j) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = j;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Animator animatorG = this.d.g(context);
        if (animatorG != null) {
            animatorG.setStartDelay(animatorG.getStartDelay() + this.e);
        }
        return animatorG;
    }
}
