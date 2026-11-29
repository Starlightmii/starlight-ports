package com.oplus.systemui.plugins.seedling.capsule;

import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ h c;

    public /* synthetic */ d(CapsuleContainer capsuleContainer, h hVar, int i) {
        this.b = i;
        this.c = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.q();
                break;
            default:
                this.c.l().setIsAnimatorContinuity(false);
                break;
        }
    }
}
