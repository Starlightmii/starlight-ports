package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ci {
    public static final Bi a;

    static {
        C0493qm jellyPressSpring = new C0493qm(0.0f, 0.25f);
        C0493qm jellyHandupSpring = new C0493qm(0.6f, 0.5f);
        C0493qm candyPressSpring = new C0493qm(0.0f, 0.3f);
        C0493qm candyHandUpSpring = new C0493qm(0.5f, 0.5f);
        C0493qm enlargePressSpring = new C0493qm(0.0f, 0.2f);
        C0493qm enlargeHandUpSpring = new C0493qm(0.7f, 0.45f);
        C0195g3 bezier = new C0195g3(0.0f, 0.0f, 1.0f);
        Intrinsics.checkNotNullParameter(jellyPressSpring, "jellyPressSpring");
        Intrinsics.checkNotNullParameter(jellyHandupSpring, "jellyHandupSpring");
        Intrinsics.checkNotNullParameter(candyPressSpring, "candyPressSpring");
        Intrinsics.checkNotNullParameter(candyHandUpSpring, "candyHandUpSpring");
        Intrinsics.checkNotNullParameter(enlargePressSpring, "enlargePressSpring");
        Intrinsics.checkNotNullParameter(enlargeHandUpSpring, "enlargeHandUpSpring");
        Intrinsics.checkNotNullParameter(bezier, "bezier");
        Bi bi = new Bi();
        bi.a = jellyPressSpring;
        bi.b = jellyHandupSpring;
        bi.c = candyPressSpring;
        bi.d = candyHandUpSpring;
        bi.e = enlargePressSpring;
        bi.f = enlargeHandUpSpring;
        bi.g = bezier;
        a = bi;
    }
}
