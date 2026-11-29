package com.oplus.systemui.livealert.template.origin;

import android.os.Handler;
import android.util.Log;
import com.oplus.systemui.livealert.template.common.c;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e;
import com.oplus.systemui.plugins.seedling.data.interactor.m;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.statemachine.i;
import com.oplus.utrace.hlog.ULoggerImpl;
import com.oplus.utrace.lib.PackageNames;
import com.oplus.wrapper.os.Trace;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int b;

    public /* synthetic */ a(int i) {
        this.b = i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj = null;
        int i = 0;
        com.oplus.systemui.livealert.template.common.b bVar = c.a;
        switch (this.b) {
            case 0:
                try {
                    bVar.a();
                } catch (IllegalArgumentException e) {
                    com.heytap.log.a.q(8, "onShow: call error: ", e.getMessage(), "EntryData", "DefaultLiveAlertDataModel");
                    return;
                }
                break;
            case 1:
                try {
                    bVar.a();
                } catch (IllegalArgumentException e2) {
                    com.heytap.log.a.q(8, "onSizeChanged: call error: ", e2.getMessage(), "EntryData", "DefaultLiveAlertDataModel");
                    return;
                }
                break;
            case 2:
                try {
                    bVar.a();
                } catch (IllegalArgumentException e3) {
                    com.heytap.log.a.q(8, "onHide: call error: ", e3.getMessage(), "EntryData", "DefaultLiveAlertDataModel");
                    return;
                }
                break;
            case 3:
                try {
                    bVar.a();
                } catch (IllegalArgumentException e4) {
                    com.heytap.log.a.q(8, "onDestroy: call error: ", e4.getMessage(), "EntryData", "DefaultLiveAlertDataModel");
                    return;
                }
                break;
            case 4:
                Trace.traceBegin(Trace.TRACE_TAG_VIEW, "onNotifyAppTransitionState");
                e eVar = com.oplus.systemui.plugins.seedling.state.c.g;
                com.oplus.systemui.plugins.seedling.state.c cVarZ = eVar.z();
                Pair pair = new Pair(PackageNames.LAUNCHER, 0);
                Handler handler = n.a;
                com.heytap.log.brd.a runnable = cVarZ.f;
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                n.a.removeCallbacks(runnable);
                runnable.d = pair;
                n.a(new com.oplus.systemui.plugins.seedling.state.a(cVarZ, i));
                for (Object obj2 : m.o.a(EntryType.ENTRY_STATUS_BAR)) {
                    if (((com.oplus.systemui.plugins.seedling.data.interactor.n) obj2).i == 3) {
                        obj = obj2;
                        if (((com.oplus.systemui.plugins.seedling.data.interactor.n) obj) != null) {
                            com.oplus.systemui.plugins.seedling.state.c cVarZ2 = eVar.z();
                            Object obj3 = com.oplus.systemui.plugins.seedling.util.b.c;
                            com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.seedling.state.a(cVarZ2, 1));
                        }
                        Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                        break;
                    }
                }
                if (((com.oplus.systemui.plugins.seedling.data.interactor.n) obj) != null) {
                    com.oplus.systemui.plugins.seedling.state.c cVarZ3 = eVar.z();
                    Object obj4 = com.oplus.systemui.plugins.seedling.util.b.c;
                    com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.seedling.state.a(cVarZ3, 1));
                }
                Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                break;
            case 5:
                if (!Intrinsics.areEqual(i.b(), "INSTANT_CARD_STATE")) {
                    o.d("CapsuleCard", "CardContainerViewModel", "postPlaceHolderResetRunnable", null, 8);
                    ChangeListenerManager.Companion.getInstance().notifyPlaceHolderWidth(3, 0, "postPlaceHolderResetRunnable");
                }
                break;
            case 6:
                Log.wtf("ActivityTransitionAnimator", "The remote animation was neither cancelled or started within 5000");
                break;
            case 7:
                Unit unit = Unit.a;
                break;
            default:
                ULoggerImpl.Companion.quit$lambda$0();
                break;
        }
    }
}
