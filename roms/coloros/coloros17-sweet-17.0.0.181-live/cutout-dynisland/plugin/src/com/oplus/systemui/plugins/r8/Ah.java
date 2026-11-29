package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;

/* JADX INFO: loaded from: classes.dex */
public final class Ah implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ String d;
    public final /* synthetic */ OplusTrack e;

    public /* synthetic */ Ah(OplusTrack oplusTrack, Context context, String str, int i) {
        this.b = i;
        this.e = oplusTrack;
        this.c = context;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.b) {
            case 0:
                OnEventAgent.onKVEventEnd(this.c, this.e.a, this.d, "");
                break;
            case 1:
                OnEventAgent.onEventStart(this.c, this.e.a, this.d, "");
                break;
            default:
                OnEventAgent.onEventEnd(this.c, this.e.a, this.d, "");
                break;
        }
    }
}
