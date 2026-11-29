package com.oplus.systemui.plugins.seedling.state;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ k d;

    public /* synthetic */ i(Context context, k kVar, int i) {
        this.b = i;
        this.c = context;
        this.d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.getContentResolver().unregisterContentObserver(this.d.e);
                break;
            default:
                k.h(this.c, this.d);
                break;
        }
    }
}
