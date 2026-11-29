package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.drs.statistics.agent.DebugAgent;

/* JADX INFO: loaded from: classes2.dex */
public final class Bh implements Runnable {
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;

    public Bh(Context context, String str, boolean z) {
        this.b = context;
        this.c = str;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        DebugAgent.setDebug(this.b, this.c, this.d);
    }
}
