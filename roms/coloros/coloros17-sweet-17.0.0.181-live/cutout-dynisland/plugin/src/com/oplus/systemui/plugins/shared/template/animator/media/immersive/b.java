package com.oplus.systemui.plugins.shared.template.animator.media.immersive;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.oplus.systemui.plugins.shared.template.animator.immersive.a {
    public final i d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View targetView, i bgStrategy) {
        super(targetView, bgStrategy);
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(bgStrategy, "bgStrategy");
        this.d = bgStrategy;
    }
}
