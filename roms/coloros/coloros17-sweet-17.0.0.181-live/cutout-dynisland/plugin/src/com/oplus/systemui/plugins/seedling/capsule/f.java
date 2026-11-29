package com.oplus.systemui.plugins.seedling.capsule;

import com.oplus.wrapper.view.CompositionSamplingListener;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class f extends CompositionSamplingListener {
    public final /* synthetic */ h a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, Executor executor) {
        super(executor);
        this.a = hVar;
    }

    public final void onSampleCollected(float f) {
        h hVar = this.a;
        if (((h) hVar.I.c).l().getCapsuleViewNum() <= 0 || !hVar.C) {
            com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainerViewController", "collected no need sample");
            hVar.A();
            return;
        }
        hVar.B = f;
        if (Math.abs(f - hVar.A) > 0.02f) {
            com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainerViewController", "medianLuma: " + f);
            ((h) hVar.I.c).l().b(f);
            hVar.A = f;
        }
    }
}
