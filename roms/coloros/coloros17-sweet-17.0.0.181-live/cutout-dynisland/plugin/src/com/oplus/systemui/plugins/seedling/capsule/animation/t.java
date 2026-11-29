package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.widget.ImageView;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final boolean d;
    public final com.heytap.log.collect.auto.d e;
    public final C0793b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ImageView leftCrescentMoon, ImageView rightCrescentMoon, boolean z) {
        super("CmAppearOrDisappearAnimatorFragment");
        Intrinsics.checkNotNullParameter(leftCrescentMoon, "leftCrescentMoon");
        Intrinsics.checkNotNullParameter(rightCrescentMoon, "rightCrescentMoon");
        this.d = z;
        AbstractC0594uc.E(leftCrescentMoon, rightCrescentMoon);
        this.e = new com.heytap.log.collect.auto.d(leftCrescentMoon, rightCrescentMoon);
        this.f = new C0793b(com.oplus.systemui.plugins.seedling.util.g.a, 300L, 0L);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = this.d;
        float f = z ? 0.0f : 1.0f;
        float f2 = z ? 1.0f : 0.0f;
        return this.e.B(com.heytap.log.core.bean.c.h(4, f, 0.0f, 0.0f), com.heytap.log.core.bean.c.h(4, f2, 0.0f, 0.0f), com.heytap.log.core.bean.c.h(4, f, 0.0f, 0.0f), com.heytap.log.core.bean.c.h(4, f2, 0.0f, 0.0f), this.f);
    }
}
