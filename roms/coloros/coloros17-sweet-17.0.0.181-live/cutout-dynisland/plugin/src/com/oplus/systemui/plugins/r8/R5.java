package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.os.Handler;
import android.util.ArrayMap;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.utrace.lib.SdkConfigData;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class R5 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ R5(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.b = i;
        this.f = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zHasMessages;
        switch (this.b) {
            case 0:
                S5 s5 = (S5) this.c;
                if (s5 != null) {
                    C0248i0 c0248i0 = (C0248i0) this.f;
                    ((T5) c0248i0.c).A = true;
                    s5.b.c(false);
                    ((T5) c0248i0.c).A = false;
                }
                C0180fg c0180fg = (C0180fg) this.d;
                if (c0180fg.isEnabled() && c0180fg.hasSubMenu()) {
                    ((MenuC0069bg) this.e).q(c0180fg, null, 4);
                    return;
                }
                return;
            case 1:
                C0052b c0052b = (C0052b) this.f;
                Context context = (Context) this.c;
                String str = (String) this.d;
                String logTag = ((CommonBean) this.e).getLogTag();
                String eventID = ((CommonBean) this.e).getEventID();
                c0052b.getClass();
                String str2 = str + '|' + logTag + '|' + eventID;
                C0393n6 c0393n6 = (C0393n6) ((ArrayMap) c0052b.c).get(str2);
                if (c0393n6 == null) {
                    C0393n6 c0393n7 = new C0393n6(str, logTag, eventID);
                    c0393n7.d++;
                    ((ArrayMap) c0052b.c).put(str2, c0393n7);
                } else {
                    c0393n6.d++;
                }
                int i = c0052b.a + 1;
                c0052b.a = i;
                if (i >= 100) {
                    c0052b.d(context);
                    return;
                }
                if (i == 1) {
                    int i2 = ar.e;
                    ar arVar = Zq.a;
                    synchronized (arVar) {
                        Handler handler = arVar.d;
                        if (handler != null) {
                            zHasMessages = handler.hasMessages(1);
                        } else {
                            zHasMessages = arVar.c.get(1) != null;
                        }
                    }
                    if (zHasMessages) {
                        return;
                    }
                    RunnableC0192g0 runnableC0192g0 = new RunnableC0192g0(2, c0052b, context);
                    synchronized (arVar) {
                        Handler handler2 = arVar.d;
                        if (handler2 != null) {
                            handler2.postDelayed(runnableC0192g0, SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND);
                        } else {
                            arVar.c.put(1, new Yq(runnableC0192g0));
                        }
                    }
                    return;
                }
                return;
            default:
                OnEventAgent.onKVEventStart((Context) this.c, ((OplusTrack) this.f).a, (String) this.d, (Map) this.e, "");
                return;
        }
    }
}
