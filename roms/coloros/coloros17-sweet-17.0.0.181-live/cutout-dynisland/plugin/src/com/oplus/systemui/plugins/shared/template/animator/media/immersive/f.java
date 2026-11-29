package com.oplus.systemui.plugins.shared.template.animator.media.immersive;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements com.oplus.systemui.plugins.shared.template.animator.immersive.c {
    public final View b;

    public f(View lyricView) {
        Intrinsics.checkNotNullParameter(lyricView, "lyricView");
        this.b = lyricView;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e b(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Rect rect = context.d;
        float fCenterX = rect.centerX();
        View view = this.b;
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(0.0f) : null, null, null, 192), com.oplus.systemui.plugins.shared.template.animator.media.common.a.s, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), Float.valueOf(fCenterX - com.heytap.log.strategy.f.s(view)), Float.valueOf(rect.centerY() - com.heytap.log.strategy.f.t(view)), Float.valueOf(0.6f), Float.valueOf(0.6f), Float.valueOf(200.0f), null, null, 192));
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e e(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Rect rect = context.d;
        float fCenterX = rect.centerX();
        View view = this.b;
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), Float.valueOf(fCenterX - com.heytap.log.strategy.f.s(view)), Float.valueOf(rect.centerY() - com.heytap.log.strategy.f.t(view)), Float.valueOf(0.1f), Float.valueOf(0.1f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(200.0f) : null, null, null, 192), com.oplus.systemui.plugins.shared.template.animator.media.common.a.w, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.0f), null, null, 192));
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e g(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Rect rect = context.c;
        float fCenterX = rect.centerX();
        View view = this.b;
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), Float.valueOf(fCenterX - com.heytap.log.strategy.f.s(view)), Float.valueOf(rect.centerY() - com.heytap.log.strategy.f.t(view)), Float.valueOf(0.1f), Float.valueOf(0.1f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(200.0f) : null, null, null, 192), com.oplus.systemui.plugins.shared.template.animator.media.common.a.n, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.0f), null, null, 192));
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
        Rect rect = context.c;
        float fCenterX = rect.centerX();
        View view = this.b;
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(0.0f) : null, null, null, 192), com.oplus.systemui.plugins.shared.template.animator.media.common.a.j, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), Float.valueOf(fCenterX - com.heytap.log.strategy.f.s(view)), Float.valueOf(rect.centerY() - com.heytap.log.strategy.f.t(view)), Float.valueOf(0.6f), Float.valueOf(0.6f), Float.valueOf(200.0f), null, null, 192));
    }
}
