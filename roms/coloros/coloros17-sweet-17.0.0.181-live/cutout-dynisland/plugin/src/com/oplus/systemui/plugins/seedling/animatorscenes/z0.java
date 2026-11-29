package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements com.oplus.systemui.plugins.baseservice.a {
    public final /* synthetic */ C0 a;

    public z0(C0 c0) {
        this.a = c0;
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void a(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.a.d();
    }
}
