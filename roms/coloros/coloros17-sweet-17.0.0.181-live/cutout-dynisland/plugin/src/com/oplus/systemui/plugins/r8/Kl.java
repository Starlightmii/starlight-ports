package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Kl extends X2 {
    public final L7 C;
    public final Z6 D;

    public Kl(com.airbnb.lottie.b bVar, C0150ee c0150ee, Z6 z6, C0346lf c0346lf) {
        super(bVar, c0150ee);
        this.D = z6;
        L7 l7 = new L7(bVar, this, new Hl("__container", c0150ee.a, false), c0346lf);
        this.C = l7;
        List list = Collections.EMPTY_LIST;
        l7.c(list, list);
    }

    @Override // com.oplus.systemui.plugins.r8.X2, com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        this.C.a(rectF, this.n, z);
    }

    @Override // com.oplus.systemui.plugins.r8.X2
    public final void j(Canvas canvas, Matrix matrix, int i) {
        this.C.g(canvas, matrix, i);
    }

    @Override // com.oplus.systemui.plugins.r8.X2
    public final Vg k() {
        Vg vg = this.p.w;
        return vg != null ? vg : this.D.p.w;
    }

    @Override // com.oplus.systemui.plugins.r8.X2
    public final N6 l() {
        N6 n6 = this.p.x;
        return n6 != null ? n6 : this.D.p.x;
    }

    @Override // com.oplus.systemui.plugins.r8.X2
    public final void p(Ud ud, int i, ArrayList arrayList, Ud ud2) {
        this.C.f(ud, i, arrayList, ud2);
    }
}
