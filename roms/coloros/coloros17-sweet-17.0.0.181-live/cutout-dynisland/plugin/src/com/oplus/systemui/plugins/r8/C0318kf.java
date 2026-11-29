package com.oplus.systemui.plugins.r8;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.kf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0318kf implements Cf {
    public final /* synthetic */ int b;
    public final WeakReference c;

    public C0318kf(com.airbnb.lottie.a aVar, int i) {
        this.b = i;
        switch (i) {
            case 1:
                this.c = new WeakReference(aVar);
                break;
            default:
                this.c = new WeakReference(aVar);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Cf
    public final void onResult(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                com.airbnb.lottie.a aVar = (com.airbnb.lottie.a) this.c.get();
                if (aVar != null) {
                    int i = aVar.h;
                    if (i != 0) {
                        aVar.setImageResource(i);
                    }
                    Cf cf = aVar.g;
                    if (cf == null) {
                        cf = com.airbnb.lottie.a.r;
                    }
                    cf.onResult(th);
                    break;
                }
                break;
            default:
                C0346lf c0346lf = (C0346lf) obj;
                com.airbnb.lottie.a aVar2 = (com.airbnb.lottie.a) this.c.get();
                if (aVar2 != null) {
                    aVar2.setComposition(c0346lf);
                    break;
                }
                break;
        }
    }
}
