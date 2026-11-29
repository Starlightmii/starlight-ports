package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.zh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0739zh implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ OplusTrack f;

    public /* synthetic */ RunnableC0739zh(OplusTrack oplusTrack, Context context, String str, String str2, int i) {
        this.b = i;
        this.f = oplusTrack;
        this.c = context;
        this.d = str;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.b) {
            case 0:
                OnEventAgent.onKVEventEnd(this.c, this.f.a, this.d, this.e);
                break;
            case 1:
                OnEventAgent.onEventStart(this.c, this.f.a, this.d, this.e);
                break;
            default:
                OnEventAgent.onEventEnd(this.c, this.f.a, this.d, this.e);
                break;
        }
    }
}
