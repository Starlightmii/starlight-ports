package com.oplus.systemui.plugins.r8;

import com.oplus.vfxsdk.common.COEData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class S0 extends com.oplus.vfxsdk.common.a {
    public final S0 l;
    public final HashMap m;
    public final P3 n;
    public final P3 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(COEData coeData, int i) {
        super(coeData, i);
        Intrinsics.checkNotNullParameter(coeData, "coeData");
        this.l = this;
        this.m = new HashMap();
        this.n = new P3(14);
        this.o = new P3(13);
    }

    @Override // com.oplus.vfxsdk.common.a
    public final HashMap c(InterfaceC0622vc interfaceC0622vc, InterfaceC0427oc interfaceC0427oc) {
        return super.c(this.n, this.o);
    }

    @Override // com.oplus.vfxsdk.common.d
    public final com.oplus.vfxsdk.common.a getAnimator() {
        return this.l;
    }
}
