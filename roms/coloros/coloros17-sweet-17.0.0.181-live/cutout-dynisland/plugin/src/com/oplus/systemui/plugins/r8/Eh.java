package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class Eh implements Runnable {
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ Map f;
    public final /* synthetic */ OplusTrack g;

    public Eh(OplusTrack oplusTrack, Context context, int i, int i2, Map map, Map map2) {
        this.g = oplusTrack;
        this.b = context;
        this.c = i;
        this.d = i2;
        this.e = map;
        this.f = map2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        OnEventAgent.onDynamicEvent(this.b, this.g.a, this.c, this.d, this.e, this.f);
    }
}
