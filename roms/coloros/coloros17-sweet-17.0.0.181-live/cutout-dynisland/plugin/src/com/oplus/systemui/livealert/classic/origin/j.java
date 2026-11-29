package com.oplus.systemui.livealert.classic.origin;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ j(boolean z, int i, int i2) {
        this.b = i2;
        this.c = z;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.shared.data.model.h it = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it, false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, this.c, this.d, false, false, null, 0, false, 0, 0, false, -6291457);
            default:
                com.oplus.systemui.plugins.shared.data.model.h it2 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it2, false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, this.c, this.d, false, false, null, 0, false, 0, 0, false, -6291457);
        }
    }
}
