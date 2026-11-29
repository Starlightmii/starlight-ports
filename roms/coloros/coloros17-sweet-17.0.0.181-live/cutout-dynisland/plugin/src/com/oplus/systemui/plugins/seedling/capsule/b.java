package com.oplus.systemui.plugins.seedling.capsule;

import com.oplus.wrapper.view.CompositionSamplingListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ h c;

    public /* synthetic */ b(h hVar, int i) {
        this.b = i;
        this.c = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                h hVar = this.c;
                com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleContainerViewController", "stopSamplingListener " + hVar.D + ", " + hVar.E, null, 8);
                CompositionSamplingListener.unregister(hVar.J);
                break;
            default:
                this.c.C("animate_show");
                break;
        }
    }
}
