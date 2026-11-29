package com.oplus.systemui.plugins.livealert.lib;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface k {
    void d(Bundle bundle);

    default void e(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    void m(Bundle bundle);

    void p(Bundle bundle);

    void q(Bundle bundle);

    default void r(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    void x(Bundle bundle);

    default void y() {
    }
}
