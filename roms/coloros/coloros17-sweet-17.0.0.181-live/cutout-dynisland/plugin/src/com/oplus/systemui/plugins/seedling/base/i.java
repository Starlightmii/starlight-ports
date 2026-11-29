package com.oplus.systemui.plugins.seedling.base;

import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i implements com.oplus.systemui.plugins.baseservice.a {
    public final /* synthetic */ k a;

    public i(k kVar) {
        this.a = kVar;
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void a(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        k kVar = this.a;
        if (kVar.i()) {
            kVar.a();
        }
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void b() {
    }
}
