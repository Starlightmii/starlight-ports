package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.seedling.engine.utils.ListenerContainer$RepeatStrategy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j extends b implements l {
    public com.oplus.systemui.plugins.seedling.engine.utils.d e;

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.l
    public final l f(AnimatorListenerAdapter listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.e == null) {
            ListenerContainer$RepeatStrategy listenerContainer$RepeatStrategy = ListenerContainer$RepeatStrategy.b;
            this.e = new com.oplus.systemui.plugins.seedling.engine.utils.d();
        }
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.e;
        if (dVar != null) {
            dVar.a(listener);
        }
        return this;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Animator animatorG = this.d.g(context);
        if (animatorG != null) {
            animatorG.addListener(new com.oplus.systemui.plugins.seedling.capsule.data.model.b(1, this.e));
        }
        return animatorG;
    }
}
