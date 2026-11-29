package com.oplus.systemui.plugins.common.track;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.engine.taskengine.ActionStatus;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import pantanal.internal.datachannel.CardAction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ d(Context context, String str, String str2, List list, List list2) {
        this.e = list;
        this.c = str;
        this.f = list2;
        this.d = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusTrack oplusTrack;
        Object obj = this.d;
        Object obj2 = this.e;
        Serializable serializable = this.c;
        Object obj3 = this.f;
        switch (this.b) {
            case 0:
                if (Intrinsics.areEqual("capsule_card_replace", "capsule_card_replace")) {
                    List list = (List) obj2;
                    String oldCard = list.isEmpty() ? (String) serializable : L6.g0(list, ",", null, null, null, 62);
                    List list2 = (List) obj3;
                    String newCard = list2.isEmpty() ? (String) obj : L6.g0(list2, ",", null, null, null, 62);
                    SimpleDateFormat simpleDateFormat = com.oplus.systemui.plugins.common.util.i.a;
                    Intrinsics.checkNotNullParameter(oldCard, "oldCard");
                    Intrinsics.checkNotNullParameter(newCard, "newCard");
                    HashMap map = new HashMap();
                    map.put("from", oldCard);
                    map.put("to", newCard);
                    o.d("Track", "SeedlingStatisticUtil", "collectCapsuleCardReplace: " + map, null, 8);
                    Context context = com.oplus.systemui.plugins.common.util.i.b;
                    if (context != null && (oplusTrack = com.oplus.systemui.plugins.common.util.i.c) != null) {
                        oplusTrack.onCommon(context, "20082", "capsule_card_replace", map);
                    }
                }
                return Unit.a;
            case 1:
                if (Intrinsics.areEqual("seeding_create", "seeding_create")) {
                    k kVar = (k) obj2;
                    com.oplus.systemui.plugins.common.util.h costTimeInfo = (com.oplus.systemui.plugins.common.util.h) kVar.c.get((String) serializable);
                    if (costTimeInfo != null && !costTimeInfo.l) {
                        o.d("Track", "TrackManager", "costTimeInfo: " + costTimeInfo, null, 8);
                        SimpleDateFormat simpleDateFormat2 = com.oplus.systemui.plugins.common.util.i.a;
                        Intrinsics.checkNotNullParameter(costTimeInfo, "costTimeInfo");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("receive", Integer.valueOf((int) Math.max(-1L, costTimeInfo.b - costTimeInfo.a)));
                        linkedHashMap.put("startLoad", Integer.valueOf((int) Math.max(-1L, costTimeInfo.c - costTimeInfo.b)));
                        linkedHashMap.put("load", Integer.valueOf((int) Math.max(-1L, costTimeInfo.d - costTimeInfo.c)));
                        linkedHashMap.put(CardAction.LIFE_CIRCLE_VALUE_SHOW, Integer.valueOf((int) Math.max(-1L, costTimeInfo.e - costTimeInfo.d)));
                        String costTimeStr = linkedHashMap.toString();
                        costTimeInfo.l = true;
                        kVar.c.remove(((m) obj3).getKey());
                        String serviceId = (String) obj;
                        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
                        Intrinsics.checkNotNullParameter(costTimeStr, "costTimeStr");
                        HashMap map2 = new HashMap();
                        map2.put(StatisticsTrackUtil.KEY_SERVICE_ID, serviceId);
                        map2.put("cost_time", costTimeStr);
                        o.d("Track", "SeedlingStatisticUtil", "collectSeedingCreateTime: " + map2, null, 8);
                    }
                }
                return Unit.a;
            default:
                return "action '" + ((com.oplus.systemui.plugins.seedling.engine.taskengine.c) obj3).i + "'.status changed from " + ((List) obj2).get(((Ref.IntRef) serializable).element) + " to " + ((ActionStatus) obj);
        }
    }

    public /* synthetic */ d(k kVar, String str, m mVar, Context context, String str2) {
        this.e = kVar;
        this.c = str;
        this.f = mVar;
        this.d = str2;
    }

    public /* synthetic */ d(com.oplus.systemui.plugins.seedling.engine.taskengine.c cVar, List list, Ref.IntRef intRef, ActionStatus actionStatus) {
        this.f = cVar;
        this.e = list;
        this.c = intRef;
        this.d = actionStatus;
    }
}
