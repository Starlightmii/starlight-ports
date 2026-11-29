package com.oplus.systemui.plugins.shared.template.component.module;

import com.oplus.systemui.plugins.r8.C0346lf;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ p c;

    public /* synthetic */ o(p pVar, int i) {
        this.b = i;
        this.c = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                p pVar = this.c;
                pVar.d.a();
                pVar.h.getClass();
                break;
            default:
                com.oplus.systemui.plugins.shared.template.component.module.animator.c cVar = this.c.h;
                CustomLottieView customLottieView = cVar.a;
                com.oplus.systemui.plugins.shared.template.component.module.animator.b bVar = cVar.f;
                customLottieView.setFailureListener(bVar);
                C0346lf composition = customLottieView.getComposition();
                if (composition != null) {
                    bVar.onCompositionLoaded(composition);
                }
                customLottieView.p.add(bVar);
                customLottieView.addOnAttachStateChangeListener(cVar.g);
                cVar.e = customLottieView.isAttachedToWindow();
                break;
        }
    }
}
