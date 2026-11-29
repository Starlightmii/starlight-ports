package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;
import java.util.Map;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.xh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0683xh implements Runnable {
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Map h;
    public final /* synthetic */ OplusTrack i;

    public RunnableC0683xh(OplusTrack oplusTrack, Context context, int i, int i2, String str, String str2, String str3, Map map) {
        this.i = oplusTrack;
        this.b = context;
        this.c = i;
        this.d = i2;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = map;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        OnEventAgent.onStaticEvent(this.b, this.i.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}
