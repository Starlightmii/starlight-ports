package com.oplus.systemui.plugins.r8;

import java.util.Collections;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.yp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0719yp extends V2 {
    public final Object i;

    public C0719yp(C0667x1 c0667x1, Object obj) {
        super(Collections.EMPTY_LIST);
        j(c0667x1);
        this.i = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final float b() {
        return 1.0f;
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final Object e() {
        C0667x1 c0667x1 = this.e;
        float f = this.d;
        Object obj = this.i;
        return c0667x1.p(0.0f, 0.0f, obj, obj, f, f, f);
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final Object f(Xd xd, float f) {
        return e();
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final void h() {
        if (this.e != null) {
            super.h();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.V2
    public final void i(float f) {
        this.d = f;
    }
}
