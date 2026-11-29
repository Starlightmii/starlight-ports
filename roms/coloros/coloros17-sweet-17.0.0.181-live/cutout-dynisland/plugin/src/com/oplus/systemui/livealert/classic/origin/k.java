package com.oplus.systemui.livealert.classic.origin;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ k(int i, Bundle bundle) {
        this.b = i;
        this.c = bundle;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.shared.data.model.h old = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(old, "old");
                int i = old.E;
                Bundle bundle = this.c;
                return com.oplus.systemui.plugins.shared.data.model.h.a(old, false, false, false, null, 0.0f, false, false, false, bundle.getBoolean("isAlwaysOnDisplayMode", old.i), false, false, 0, false, false, 0, 0, false, false, false, false, 0, bundle.getBoolean("keyguardShowing", old.v), bundle.getInt("keyguardState", old.w), false, false, null, 0, false, 0, bundle.getInt("enableLight", i), false, -1080033537);
            default:
                com.oplus.systemui.plugins.shared.data.model.h old2 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(old2, "old");
                int i2 = old2.E;
                Bundle bundle2 = this.c;
                return com.oplus.systemui.plugins.shared.data.model.h.a(old2, false, false, false, null, 0.0f, false, false, false, bundle2.getBoolean("isAlwaysOnDisplayMode", old2.i), false, false, 0, false, false, 0, 0, false, false, false, false, 0, bundle2.getBoolean("keyguardShowing", old2.v), bundle2.getInt("keyguardState", old2.w), false, false, null, 0, false, 0, bundle2.getInt("enableLight", i2), false, -1080033537);
        }
    }
}
