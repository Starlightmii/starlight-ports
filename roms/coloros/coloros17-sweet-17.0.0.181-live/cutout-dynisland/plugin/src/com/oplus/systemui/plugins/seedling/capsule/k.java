package com.oplus.systemui.plugins.seedling.capsule;

import android.os.Bundle;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final /* synthetic */ l a;

    public k(l lVar) {
        this.a = lVar;
    }

    public final void a(Bundle bundle) {
        this.a.getClass();
        int i = bundle != null ? bundle.getInt(StatisticsTrackUtil.KEY_STATE, -1) : -1;
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleLauncherTransitionController", "onNotifyAppTransitionState: state=" + i);
        if (i == 1) {
            CallHandler.Companion.getInstance().schedForEventTriggered("CapsuleAppear", true);
            com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.livealert.template.origin.a(4));
        }
    }
}
