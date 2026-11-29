package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.r5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0503r5 {
    public static final C0476q5 a;

    static {
        C0493qm toggleSpring = new C0493qm(0.3f, 0.4f);
        Intrinsics.checkNotNullParameter(toggleSpring, "toggleSpring");
        C0476q5 c0476q5 = new C0476q5();
        c0476q5.a = toggleSpring;
        a = c0476q5;
    }
}
