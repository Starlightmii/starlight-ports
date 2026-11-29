package com.oplus.systemui.livealert.classic.origin;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;

    public /* synthetic */ l(float f, int i) {
        this.b = i;
        this.c = f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.shared.data.model.h it = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it, false, false, false, null, this.c, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, 0, false, -17);
            case 1:
                com.oplus.systemui.plugins.shared.data.model.h it2 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it2, false, false, false, null, this.c, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, 0, false, -17);
            default:
                Bundle it3 = (Bundle) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                float f = this.c;
                it3.putFloat("capsuleMiddleBlankWidth", f);
                com.oplus.systemui.plugins.common.util.o.d("StatusBar", "SeedlingViewWrapper", "capsuleMiddleBlankWidth: width=" + f, null, 8);
                return Unit.a;
        }
    }
}
