package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;
import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.yh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0711yh implements Runnable {
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Map d;
    public final /* synthetic */ String e;
    public final /* synthetic */ OplusTrack f;

    public RunnableC0711yh(OplusTrack oplusTrack, Context context, String str, Map map, String str2) {
        this.f = oplusTrack;
        this.b = context;
        this.c = str;
        this.d = map;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OnEventAgent.onKVEventStart(this.b, this.f.a, this.c, this.d, this.e);
    }
}
