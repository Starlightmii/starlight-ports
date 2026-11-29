package com.oplus.systemui.livealert.classic.origin;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ f(int i, int i2) {
        this.b = i2;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.shared.data.model.h it = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it, false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, this.c, false, 0, false, false, null, 0, false, 0, 0, false, -1048577);
            case 1:
                com.oplus.systemui.plugins.shared.data.model.h it2 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it2, false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, this.c, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, 0, false, -32769);
            case 2:
                com.oplus.systemui.plugins.shared.data.model.h it3 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it3, false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, this.c, false, 0, 0, false, -67108865);
            case 3:
                com.oplus.systemui.plugins.shared.data.model.h it4 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it4, false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, this.c, false, -1073741825);
            case 4:
                com.oplus.systemui.plugins.shared.data.model.h it5 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it5, false, false, false, null, 0.0f, false, false, false, false, false, false, this.c, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, 0, false, -2049);
            case 5:
                com.oplus.systemui.plugins.shared.data.model.h it6 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it6, false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, this.c, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, 0, false, -32769);
            case 6:
                com.oplus.systemui.plugins.shared.data.model.h it7 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it7, false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, this.c, false, -1073741825);
            case 7:
                com.oplus.systemui.plugins.shared.data.model.h it8 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it8, false, false, false, null, 0.0f, false, false, false, false, false, false, this.c, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, 0, false, -2049);
            default:
                Bundle it9 = (Bundle) obj;
                Intrinsics.checkNotNullParameter(it9, "it");
                StringBuilder sb = new StringBuilder("disableContentBgColor ");
                int i = this.c;
                sb.append(i);
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SeedlingViewWrapper", sb.toString(), null, 8);
                it9.putInt("disableContentBgColor", i);
                return Unit.a;
        }
    }
}
