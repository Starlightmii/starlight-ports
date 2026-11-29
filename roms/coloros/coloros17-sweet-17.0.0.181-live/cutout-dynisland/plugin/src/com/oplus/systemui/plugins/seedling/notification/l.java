package com.oplus.systemui.plugins.seedling.notification;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.C;
import com.oplus.systemui.plugins.seedling.common.transition.r;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l implements com.oplus.systemui.plugins.livealert.lib.i {
    public final /* synthetic */ m b;

    public l(m mVar) {
        this.b = mVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.i
    public final boolean f(com.oplus.systemui.plugins.livealert.lib.m model, View view, List intentList, boolean z, PendingIntent pendingIntent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        o.t("Base", "NofificationInfoConvert", "loopStartActivity ServiceId = " + model.q() + " intentList:" + intentList + " taskInfo=" + bundle + " pi = " + pendingIntent + " overrideTransition=" + z);
        int i = ((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).f;
        C.H.x(this.b.a);
        boolean zL = C.L(model.q());
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = r.j;
        if (bundle != null) {
            eVar.t().m(bundle, i, zL, model.q(), "notification");
            return true;
        }
        if (pendingIntent != null) {
            eVar.t().k(pendingIntent, i, zL, model.q(), "notification", z);
            return true;
        }
        Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
        if (pluginCtx == null) {
            return true;
        }
        j jVarY = j.w.y(pluginCtx);
        ArrayList<? extends Parcelable> intentList2 = new ArrayList<>(intentList);
        String strQ = model.q();
        Intrinsics.checkNotNullParameter(intentList2, "intentList");
        Bundle bundle2 = new Bundle();
        bundle2.putString("method", "loopStartActivity");
        bundle2.putParcelableArrayList("intentList", intentList2);
        bundle2.putString(StatisticsTrackUtil.KEY_SERVICE_ID, strQ);
        bundle2.putBoolean("overrideTransition", z);
        SeedlingPlugin.IStub iStub = jVarY.c;
        if (iStub == null) {
            return true;
        }
        iStub.call(bundle2);
        return true;
    }
}
