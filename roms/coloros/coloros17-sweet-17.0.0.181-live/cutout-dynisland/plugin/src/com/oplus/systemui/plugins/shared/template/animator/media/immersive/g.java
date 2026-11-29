package com.oplus.systemui.plugins.shared.template.animator.media.immersive;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements com.oplus.systemui.plugins.shared.template.animator.immersive.c {
    public final View b;

    public g(View lyricView) {
        Intrinsics.checkNotNullParameter(lyricView, "lyricView");
        this.b = lyricView;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e b(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(0.0f) : null, null, null, 194), com.oplus.systemui.plugins.shared.template.animator.media.common.a.t, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, Float.valueOf(context.d.centerY() - com.heytap.log.strategy.f.t(this.b)), Float.valueOf(0.6f), Float.valueOf(0.6f), Float.valueOf(100.0f), null, null, 194));
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e e(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, Float.valueOf(context.d.centerY() - com.heytap.log.strategy.f.t(this.b)), Float.valueOf(0.2f), Float.valueOf(0.2f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(100.0f) : null, null, null, 194), com.oplus.systemui.plugins.shared.template.animator.media.common.a.x, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.0f), null, null, 194));
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e g(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, Float.valueOf(context.c.centerY() - com.heytap.log.strategy.f.t(this.b)), Float.valueOf(0.2f), Float.valueOf(0.2f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(100.0f) : null, null, null, 194), com.oplus.systemui.plugins.shared.template.animator.media.common.a.p, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.0f), null, null, 194));
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e h(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(null, null, null, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255));
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e i(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(null, null, null, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255));
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e k(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(0.0f) : null, null, null, 194), com.oplus.systemui.plugins.shared.template.animator.media.common.a.l, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, Float.valueOf(context.c.centerY() - com.heytap.log.strategy.f.t(this.b)), Float.valueOf(0.6f), Float.valueOf(0.6f), Float.valueOf(100.0f), null, null, 194));
    }
}
