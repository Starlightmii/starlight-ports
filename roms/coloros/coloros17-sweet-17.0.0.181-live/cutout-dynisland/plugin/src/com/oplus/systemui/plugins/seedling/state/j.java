package com.oplus.systemui.plugins.seedling.state;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ k c;

    public /* synthetic */ j(k kVar, int i) {
        this.b = i;
        this.c = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                k.g(this.c);
                break;
            default:
                this.c.f(new Bundle());
                break;
        }
    }
}
