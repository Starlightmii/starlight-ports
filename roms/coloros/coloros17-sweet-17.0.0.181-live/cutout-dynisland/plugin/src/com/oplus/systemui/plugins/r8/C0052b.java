package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.appcompat.widget.ActionBarContextView;
import com.oplus.drs.statistics.OTrackContext;
import com.oplus.drs.statistics.agent.CommonAgent;
import com.oplus.drs.statistics.data.CommonBean;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0052b implements InterfaceC0580tq {
    public int a;
    public boolean b;
    public final Object c;

    public C0052b() {
        this.c = new ArrayMap();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public void a() {
        if (this.b) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.g = null;
        super/*android.view.View*/.setVisibility(this.a);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public void b() {
        this.b = true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0580tq
    public void c() {
        super/*android.view.View*/.setVisibility(0);
        this.b = false;
    }

    public void d(Context context) {
        if (!this.b) {
            OTrackContext.createIfNeed("21000", context, null);
            this.b = true;
        }
        for (C0393n6 c0393n6 : ((ArrayMap) this.c).values()) {
            CommonBean commonBean = new CommonBean(context, "21000", "001", "chatty_event");
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("app_id", String.valueOf(c0393n6.a));
            arrayMap.put("log_tag", c0393n6.b);
            arrayMap.put("event_id", c0393n6.c);
            arrayMap.put("times", String.valueOf(c0393n6.d));
            commonBean.setLogMap(arrayMap);
            CommonAgent.recordCommon(context, "21000", commonBean);
        }
        this.a = 0;
        ((ArrayMap) this.c).clear();
        int i = ar.e;
        ar arVar = Zq.a;
        synchronized (arVar) {
            try {
                Handler handler = arVar.d;
                if (handler != null) {
                    handler.removeMessages(1);
                } else {
                    arVar.c.remove(1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0052b(ActionBarContextView actionBarContextView) {
        this.c = actionBarContextView;
        this.b = false;
    }
}
