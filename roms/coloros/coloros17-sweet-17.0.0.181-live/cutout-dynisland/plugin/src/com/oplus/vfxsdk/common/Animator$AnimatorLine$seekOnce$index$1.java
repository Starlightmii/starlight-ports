package com.oplus.vfxsdk.common;

import com.oplus.systemui.plugins.r8.InterfaceC0232hc;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
final class Animator$AnimatorLine$seekOnce$index$1 extends Lambda implements Function1<InterfaceC0232hc, Float> {
    public static final Animator$AnimatorLine$seekOnce$index$1 b = new Animator$AnimatorLine$seekOnce$index$1();

    public Animator$AnimatorLine$seekOnce$index$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Float invoke(InterfaceC0232hc interfaceC0232hc) {
        InterfaceC0232hc it = interfaceC0232hc;
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(it.getTime());
    }
}
