package com.oplus.systemui.plugins.baseservice;

import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    default void a(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    default void b() {
    }

    default void c() {
    }
}
