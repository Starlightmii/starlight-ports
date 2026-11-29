package com.oplus.systemui.plugins.r8;

import android.util.Log;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.n5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0392n5 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0448p5 c;

    public /* synthetic */ RunnableC0392n5(C0448p5 c0448p5, int i) {
        this.b = i;
        this.c = c0448p5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                try {
                    this.c.performHapticFeedback(302);
                } catch (NullPointerException e) {
                    Log.e("COUISwitch", "performHapticFeedback exception:" + e.getMessage());
                    return;
                }
                break;
            default:
                this.c.performHapticFeedback(302);
                break;
        }
    }
}
