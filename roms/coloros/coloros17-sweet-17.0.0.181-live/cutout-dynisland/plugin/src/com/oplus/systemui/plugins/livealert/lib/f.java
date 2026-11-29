package com.oplus.systemui.plugins.livealert.lib;

import android.animation.Animator;
import android.os.Bundle;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface f {
    EmptyList a(Bundle bundle);

    void e(ViewStatus viewStatus);

    void h(boolean z);

    void i();

    Animator j(String str);

    void k(ViewStatus viewStatus);

    SpringAnimWrapper n(Bundle bundle);

    default void onPreChange(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }
}
