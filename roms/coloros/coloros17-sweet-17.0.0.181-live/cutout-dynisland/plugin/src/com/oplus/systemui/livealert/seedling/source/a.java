package com.oplus.systemui.livealert.seedling.source;

import android.util.ArrayMap;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.livealert.seedling.origin.C;
import com.oplus.systemui.livealert.seedling.origin.v;
import com.oplus.systemui.plugins.livealert.lib.m;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.Entrance;
import pantanal.decision.IServiceDecision;
import pantanal.decision.StatisticsBean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ m c;

    public /* synthetic */ a(m mVar, int i) {
        this.b = i;
        this.c = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.c;
        switch (this.b) {
            case 0:
                Object obj = C.k;
                IServiceDecision iServiceDecisionF = ((C) com.heytap.log.core.bean.b.o()).a().f(Entrance.Companion.findByType(com.heytap.log.core.bean.b.O(mVar.k())));
                if (iServiceDecisionF != null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String strQ = mVar.q();
                    long jB = mVar.b();
                    ArrayMap arrayMap = new ArrayMap();
                    arrayMap.put("serviceTimeStamp", Long.valueOf(mVar.b()));
                    Intrinsics.checkNotNull(mVar, "null cannot be cast to non-null type com.oplus.systemui.livealert.seedling.origin.SeedlingDataModel");
                    v vVar = (v) mVar;
                    arrayMap.put(StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID, vVar.e.getServiceInstanceId());
                    Unit unit = Unit.a;
                    iServiceDecisionF.reportStatistics(new StatisticsBean(string, strQ, jB, 6, 100, null, -1, arrayMap, vVar.e));
                }
                break;
            default:
                Object obj2 = C.k;
                IServiceDecision iServiceDecisionF2 = ((C) com.heytap.log.core.bean.b.o()).a().f(Entrance.Companion.findByType(com.heytap.log.core.bean.b.O(mVar.k())));
                if (iServiceDecisionF2 != null) {
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    String strQ2 = mVar.q();
                    long jB2 = mVar.b();
                    ArrayMap arrayMap2 = new ArrayMap();
                    Intrinsics.checkNotNull(mVar, "null cannot be cast to non-null type com.oplus.systemui.livealert.seedling.origin.SeedlingDataModel");
                    v vVar2 = (v) mVar;
                    arrayMap2.put(StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID, vVar2.e.getServiceInstanceId());
                    Unit unit2 = Unit.a;
                    iServiceDecisionF2.reportStatistics(new StatisticsBean(string2, strQ2, jB2, 10, 100, null, -1, arrayMap2, vVar2.e));
                }
                break;
        }
    }
}
