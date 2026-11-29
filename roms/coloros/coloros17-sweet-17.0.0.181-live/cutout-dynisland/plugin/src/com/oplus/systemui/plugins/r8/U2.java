package com.oplus.systemui.plugins.r8;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class U2 implements S2 {
    public final Xd b;
    public float c = -1.0f;

    public U2(List list) {
        this.b = (Xd) list.get(0);
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final float d() {
        return this.b.a();
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final boolean g(float f) {
        if (this.c == f) {
            return true;
        }
        this.c = f;
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final float h() {
        return this.b.b();
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final Xd i() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final boolean isEmpty() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final boolean j(float f) {
        return !this.b.c();
    }
}
