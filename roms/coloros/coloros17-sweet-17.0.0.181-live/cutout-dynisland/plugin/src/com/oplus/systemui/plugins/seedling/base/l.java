package com.oplus.systemui.plugins.seedling.base;

import android.graphics.RectF;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l extends com.oplus.systemui.plugins.seedling.common.share.a {
    public static final InterfaceC0206ge b = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(21));
    public RectF a;

    @Override // com.oplus.systemui.plugins.seedling.common.share.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void addCallback(j callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.addCallback(callback);
        callback.a(this.a);
    }
}
