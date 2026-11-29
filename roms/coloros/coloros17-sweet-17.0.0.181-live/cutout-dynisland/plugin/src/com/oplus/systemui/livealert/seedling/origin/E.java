package com.oplus.systemui.livealert.seedling.origin;

import android.os.Bundle;
import com.oplus.systemui.plugins.livealert.lib.ViewStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewStatus c;

    public /* synthetic */ E(ViewStatus viewStatus, int i) {
        this.b = i;
        this.c = viewStatus;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2;
        Bundle it = (Bundle) obj;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "SeedlingViewWrapper", "cardDisplayAnimationStart", 8);
                ViewStatus viewStatus = this.c;
                Intrinsics.checkNotNullParameter(viewStatus, "<this>");
                if (viewStatus == ViewStatus.c) {
                    i = 2;
                } else {
                    i = viewStatus == ViewStatus.b ? 1 : 0;
                }
                it.putInt("capsuleDisplayAnimationStart", i);
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "SeedlingViewWrapper", "NotifiCardDisappearAnimationStart", 8);
                ViewStatus viewStatus2 = this.c;
                Intrinsics.checkNotNullParameter(viewStatus2, "<this>");
                if (viewStatus2 == ViewStatus.c) {
                    i2 = 2;
                } else {
                    i2 = viewStatus2 == ViewStatus.b ? 1 : 0;
                }
                it.putInt("capsuleDisappearAnimationStart", i2);
                break;
        }
        return Unit.a;
    }
}
