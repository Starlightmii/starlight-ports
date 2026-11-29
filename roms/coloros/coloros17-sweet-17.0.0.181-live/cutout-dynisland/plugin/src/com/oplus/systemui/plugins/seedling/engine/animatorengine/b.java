package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends com.oplus.systemui.plugins.seedling.engine.utils.c implements k {
    public final k d;

    public b(k decorated) {
        Intrinsics.checkNotNullParameter(decorated, "decorated");
        this.d = decorated;
    }

    public final boolean equals(Object obj) {
        k kVar = this.d;
        if (kVar instanceof b) {
            kVar = ((b) kVar).d;
        }
        return Intrinsics.areEqual(kVar, obj);
    }

    public final int hashCode() {
        k kVar = this.d;
        if (kVar instanceof b) {
            kVar = ((b) kVar).d;
        }
        return kVar.hashCode();
    }
}
