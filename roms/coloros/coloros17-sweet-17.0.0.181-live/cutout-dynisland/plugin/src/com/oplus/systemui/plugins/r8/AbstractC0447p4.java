package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.p4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0447p4 {
    public static final C0419o4 a;

    static {
        C0493qm initialLoadingSpring = new C0493qm(0.0f, 0.7f);
        C0493qm bufferingSpring = new C0493qm(0.0f, 0.7f);
        Intrinsics.checkNotNullParameter(initialLoadingSpring, "initialLoadingSpring");
        Intrinsics.checkNotNullParameter(bufferingSpring, "bufferingSpring");
        C0419o4 c0419o4 = new C0419o4();
        c0419o4.a = initialLoadingSpring;
        c0419o4.b = bufferingSpring;
        a = c0419o4;
    }
}
