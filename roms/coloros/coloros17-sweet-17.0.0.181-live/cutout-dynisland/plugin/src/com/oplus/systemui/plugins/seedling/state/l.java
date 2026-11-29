package com.oplus.systemui.plugins.seedling.state;

import android.os.Bundle;
import android.os.Handler;
import com.oplus.osense.eventinfo.OsenseEventCallback;
import com.oplus.osense.eventinfo.OsenseEventResult;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l extends OsenseEventCallback {
    public final /* synthetic */ m a;

    public l(m mVar) {
        this.a = mVar;
    }

    public final void onEventSceneChanged(OsenseEventResult eventResult) {
        Bundle extraData;
        Intrinsics.checkNotNullParameter(eventResult, "eventResult");
        m mVar = this.a;
        mVar.getClass();
        if (eventResult != null) {
            int eventType = eventResult.getEventType();
            if (eventType == 101) {
                Bundle extraData2 = eventResult.getExtraData();
                if (Intrinsics.areEqual(extraData2 != null ? extraData2.getString("scene") : null, "QuickBoot")) {
                    com.oplus.systemui.plugins.common.util.o.t("Origin", "OSenseManager", "quick boot sense");
                    return;
                }
                boolean zH = m.h();
                int eventStateType = eventResult.getEventStateType();
                if (eventStateType == 0) {
                    m.h = true;
                } else if (eventStateType == 1) {
                    m.h = false;
                }
                boolean zH2 = m.h();
                boolean z = m.h;
                StringBuilder sbN = AbstractC0517rj.n("isScenePressure old:", zH, " newStatus:", zH2, " isSenseState:");
                sbN.append(z);
                com.oplus.systemui.plugins.common.util.o.t("Origin", "OSenseManager", sbN.toString());
                if (zH != m.h()) {
                    mVar.g(eventResult.getEventType());
                    return;
                } else {
                    com.oplus.systemui.plugins.common.util.o.d("Origin", "OSenseManager", "scene state not change", null, 8);
                    return;
                }
            }
            if (eventType == 103) {
                if (eventResult.getEventStateType() == 2 && (extraData = eventResult.getExtraData()) != null) {
                    boolean zH3 = m.h();
                    int i = extraData.getInt("level", -1);
                    m.k = i > 2;
                    StringBuilder sbN2 = AbstractC0517rj.n("isCpuPressure old:", zH3, " newStatus:", m.h(), " isSenseState:");
                    sbN2.append(i);
                    com.oplus.systemui.plugins.common.util.o.t("Origin", "OSenseManager", sbN2.toString());
                    if (zH3 != m.h()) {
                        mVar.g(eventResult.getEventType());
                        return;
                    }
                }
                com.oplus.systemui.plugins.common.util.o.d("Origin", "OSenseManager", "cpu state not change", null, 8);
                return;
            }
            if (eventType != 110) {
                if (eventType != 111) {
                    com.oplus.systemui.plugins.common.util.o.d("Origin", "OSenseManager", AbstractC0517rj.h(eventResult.getEventType(), "can't recognize this type:"), null, 8);
                    return;
                }
                Bundle extraData3 = eventResult.getExtraData();
                Integer numValueOf = extraData3 != null ? Integer.valueOf(extraData3.getInt("memLevel", -1)) : null;
                if (numValueOf != null) {
                    Handler handler = m.l;
                    com.heytap.log.brd.a aVar = m.m;
                    handler.removeCallbacks(aVar);
                    ((AtomicInteger) aVar.d).set(numValueOf.intValue());
                    ((AtomicBoolean) aVar.c).set(m.h());
                    handler.postDelayed(aVar, 3000L);
                    return;
                }
                return;
            }
            Bundle extraData4 = eventResult.getExtraData();
            Integer numValueOf2 = extraData4 != null ? Integer.valueOf(extraData4.getInt("curOsenseThermalLevel", 0)) : null;
            boolean zH4 = m.h();
            if (numValueOf2 != null) {
                q qVarD = q.i.D();
                int iIntValue = numValueOf2.intValue();
                com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.h(iIntValue, "updateThermalState thermalState: "), null, 8);
                n nVar = qVarD.b;
                if (iIntValue != nVar.j) {
                    nVar.j = iIntValue;
                    Iterator it = qVarD.e.iterator();
                    while (it.hasNext()) {
                        ((f) it.next()).a();
                    }
                }
                m.i = numValueOf2.intValue() >= 4;
            }
            StringBuilder sbN3 = AbstractC0517rj.n("isThermalPressure old:", zH4, " newStatus:", m.h(), " currentThermalLevel:");
            sbN3.append(numValueOf2);
            com.oplus.systemui.plugins.common.util.o.t("Origin", "OSenseManager", sbN3.toString());
            if (zH4 != m.h()) {
                mVar.g(eventResult.getEventType());
            } else {
                com.oplus.systemui.plugins.common.util.o.d("Origin", "OSenseManager", "thermal state not change", null, 8);
            }
        }
    }

    public final void onProcessTerminate(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public final void onRequestTerminate(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public final void onTerminateStateChanged(int i, int i2, boolean z) {
    }
}
