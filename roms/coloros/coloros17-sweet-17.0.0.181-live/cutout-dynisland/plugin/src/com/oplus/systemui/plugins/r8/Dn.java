package com.oplus.systemui.plugins.r8;

import pantanal.app.TimeOutLoadCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Dn implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ TimeOutLoadCallback c;

    public /* synthetic */ Dn(TimeOutLoadCallback timeOutLoadCallback, int i) {
        this.b = i;
        this.c = timeOutLoadCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        TimeOutLoadCallback timeOutLoadCallback = this.c;
        switch (i) {
            case 0:
                TimeOutLoadCallback.timeOutAction$lambda$1$lambda$0(timeOutLoadCallback);
                break;
            default:
                TimeOutLoadCallback.timeOutAction$lambda$1(timeOutLoadCallback);
                break;
        }
    }
}
