package com.oplus.systemui.livealert.seedling.source;

import android.util.Log;
import com.oplus.seedling.sdk.pid.PidInfo;
import com.oplus.seedling.sdk.pid.PidObserver;
import com.oplus.systemui.plugins.r8.E4;
import com.oplus.systemui.plugins.r8.InterfaceC0307k4;
import com.oplus.systemui.plugins.shared.template.wrapper.impl.u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements PidObserver, InterfaceC0307k4, com.oplus.systemui.plugins.common.util.d {
    public final /* synthetic */ Object a;

    public /* synthetic */ e(Object obj) {
        this.a = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0307k4
    public void a(Object obj, float f) {
        boolean z = E4.x;
        E4 e4 = (E4) this.a;
        if (z) {
            e4.getClass();
            Log.d("COUIPressAnimatorUnit", "setProgress: " + f);
        }
        e4.q = f;
        e4.r = f;
        e4.o(e4.p);
    }

    @Override // com.oplus.systemui.plugins.common.util.d
    public String b() {
        return com.heytap.log.a.f(((com.oplus.systemui.plugins.shared.data.model.h) ((u) this.a).e.getValue()).B, " update, is blocking");
    }

    @Override // com.oplus.seedling.sdk.pid.PidObserver
    public void onPidChanged(PidInfo pidInfo) {
        SeedlingSourceProvider.pidObserver$lambda$7((SeedlingSourceProvider) this.a, pidInfo);
    }
}
