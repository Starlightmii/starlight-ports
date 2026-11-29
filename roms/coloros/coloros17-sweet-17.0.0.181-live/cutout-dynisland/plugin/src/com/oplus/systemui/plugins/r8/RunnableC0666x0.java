package com.oplus.systemui.plugins.r8;

import com.oplus.channel.server.factory.AlwaysPuller;
import com.oplus.channel.server.factory.AlwaysPuller$connection$1;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC0666x0 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ AlwaysPuller c;

    public /* synthetic */ RunnableC0666x0(AlwaysPuller alwaysPuller, int i) {
        this.b = i;
        this.c = alwaysPuller;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        AlwaysPuller alwaysPuller = this.c;
        switch (i) {
            case 0:
                AlwaysPuller.m9checkRebindClient$lambda0(alwaysPuller);
                break;
            default:
                AlwaysPuller$connection$1.m10onServiceDisconnected$lambda0(alwaysPuller);
                break;
        }
    }
}
