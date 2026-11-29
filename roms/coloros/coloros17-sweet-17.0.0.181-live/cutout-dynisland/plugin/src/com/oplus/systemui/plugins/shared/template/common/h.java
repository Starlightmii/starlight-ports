package com.oplus.systemui.plugins.shared.template.common;

import com.oplus.systemui.plugins.r8.C0448p5;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Runnable {
    public Function0 b;
    public final /* synthetic */ C0448p5 c;
    public final /* synthetic */ com.oplus.systemui.livealert.classic.origin.d d;

    public h(Ref.BooleanRef booleanRef, com.oplus.systemui.plugins.shared.template.component.module.f fVar, com.oplus.systemui.plugins.shared.template.component.module.f fVar2, C0448p5 c0448p5, com.oplus.systemui.livealert.classic.origin.d dVar) {
        this.c = c0448p5;
        this.d = dVar;
        this.b = booleanRef.element ? fVar : fVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.invoke();
        this.c.postDelayed(this.d, 500L);
    }
}
