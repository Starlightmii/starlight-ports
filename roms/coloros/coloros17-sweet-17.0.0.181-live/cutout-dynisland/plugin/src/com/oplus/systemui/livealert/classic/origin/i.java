package com.oplus.systemui.livealert.classic.origin;

import android.graphics.RectF;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ i(RectF rectF, int i) {
        this.b = i;
        this.c = rectF;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.shared.data.model.h it = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it, false, false, false, this.c, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, 0, false, -9);
            case 1:
                com.oplus.systemui.plugins.shared.data.model.h it2 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it2, false, false, false, this.c, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, 0, false, -9);
            default:
                Bundle it3 = (Bundle) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                RectF rectF = this.c;
                it3.putFloat("cameraWidth", rectF.width());
                it3.putFloat("cameraHeight", rectF.height());
                it3.putFloat("cameraTopMargin", rectF.top);
                return Unit.a;
        }
    }
}
