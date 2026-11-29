package com.oplus.systemui.plugins.seedling.common.transition;

import android.os.Handler;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ d c;

    public /* synthetic */ b(d dVar, int i) {
        this.b = i;
        this.c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                d dVar = this.c;
                if (!dVar.g) {
                    Log.w("ActivityTransitionAnimator", "Remote animation timed out");
                    dVar.h.set(true);
                    dVar.f = true;
                    Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationCancelled() [animation timed out]");
                    dVar.a.a();
                    dVar.c.a();
                    break;
                }
                break;
            default:
                d dVar2 = this.c;
                if (dVar2 == null) {
                    Log.wtf("ActivityTransitionAnimator", "onAnimationCancelled called after completion");
                }
                if (dVar2 != null) {
                    Handler handler = dVar2.e;
                    if (handler != null) {
                        handler.removeCallbacks(dVar2.i);
                        handler.removeCallbacks(dVar2.j);
                    }
                    if (!dVar2.f) {
                        Log.i("ActivityTransitionAnimator", "Remote animation was cancelled");
                        dVar2.g = true;
                        dVar2.h.set(true);
                        Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationCancelled() [remote animation cancelled]");
                        dVar2.a.a();
                        dVar2.c.a();
                        break;
                    }
                }
                break;
        }
    }
}
