package com.oplus.systemui.plugins.r8;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class I0 implements M0 {
    public final F0 a;
    public final F0 b;

    public I0(F0 f0, F0 f1) {
        this.a = f0;
        this.b = f1;
    }

    @Override // com.oplus.systemui.plugins.r8.M0
    public final V2 a() {
        return new C0297jm((Ma) this.a.a(), (Ma) this.b.a());
    }

    @Override // com.oplus.systemui.plugins.r8.M0
    public final List b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.oplus.systemui.plugins.r8.M0
    public final boolean c() {
        return this.a.c() && this.b.c();
    }
}
