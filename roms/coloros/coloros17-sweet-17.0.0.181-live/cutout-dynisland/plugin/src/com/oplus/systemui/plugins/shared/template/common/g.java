package com.oplus.systemui.plugins.shared.template.common;

import com.oplus.systemui.plugins.r8.C0448p5;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements c {
    public final /* synthetic */ Ref.BooleanRef b;
    public final /* synthetic */ C0448p5 c;
    public final /* synthetic */ h d;
    public final /* synthetic */ com.oplus.systemui.livealert.classic.origin.d e;
    public final /* synthetic */ Ref.BooleanRef f;
    public final /* synthetic */ Ref.BooleanRef g;

    public g(Ref.BooleanRef booleanRef, C0448p5 c0448p5, h hVar, com.oplus.systemui.livealert.classic.origin.d dVar, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3) {
        this.b = booleanRef;
        this.c = c0448p5;
        this.d = hVar;
        this.e = dVar;
        this.f = booleanRef2;
        this.g = booleanRef3;
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public final void c(boolean z) {
        this.f.element = z;
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public final boolean d() {
        return this.b.element;
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public final void dispose() {
        C0448p5 c0448p5 = this.c;
        c0448p5.setOnCheckedChangeListener(null);
        c0448p5.removeCallbacks(this.d);
        c0448p5.removeCallbacks(this.e);
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public final void f(boolean z) {
        Ref.BooleanRef booleanRef = this.g;
        booleanRef.element = true;
        this.c.setChecked(z);
        booleanRef.element = false;
    }
}
