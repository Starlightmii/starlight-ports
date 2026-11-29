package com.pantanal.server.content.decision;

import com.oplus.channel.server.factory.AlwaysPuller;
import com.oplus.systemui.plugins.r8.A8;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0302k;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0234he;
import com.oplus.systemui.plugins.r8.C0369ma;
import com.oplus.systemui.plugins.r8.C0642w4;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.InterfaceC0518rk;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Uo;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.server.content.recommendlist.SceneInfo;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import com.pantanal.server.content.utils.UTraceUtils$ErrorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.EmptyList;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.g;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b a = new b();
    public static final C0369ma b = AbstractC0510rc.u("#query_scene_data");
    public static Cm c;
    public static final InterfaceC0206ge d;
    public static final InterfaceC0206ge e;
    public static final InterfaceC0206ge f;
    public static final InterfaceC0206ge g;
    public static final C0642w4 h;

    static {
        kotlin.a.b(new Function0<ConcurrentHashMap<Integer, Object>>() { // from class: com.pantanal.server.content.decision.SceneDecisionCenter$mSceneSupportObserverMap$2
            @Override // kotlin.jvm.functions.Function0
            public final ConcurrentHashMap<Integer, Object> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        d = kotlin.a.b(new Function0<ConcurrentHashMap<Integer, InterfaceC0518rk>>() { // from class: com.pantanal.server.content.decision.SceneDecisionCenter$mSceneListObserverMap$2
            @Override // kotlin.jvm.functions.Function0
            public final ConcurrentHashMap<Integer, InterfaceC0518rk> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        e = kotlin.a.b(new Function0<ConcurrentHashMap<Integer, InterfaceC0518rk>>() { // from class: com.pantanal.server.content.decision.SceneDecisionCenter$mSceneMultiInstanceListObserverMap$2
            @Override // kotlin.jvm.functions.Function0
            public final ConcurrentHashMap<Integer, InterfaceC0518rk> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        f = kotlin.a.b(new Function0<CopyOnWriteArrayList<ServiceInfo>>() { // from class: com.pantanal.server.content.decision.SceneDecisionCenter$mSceneRecommendList$2
            @Override // kotlin.jvm.functions.Function0
            public final CopyOnWriteArrayList<ServiceInfo> invoke() {
                return new CopyOnWriteArrayList<>();
            }
        });
        g = kotlin.a.b(new Function0<c>() { // from class: com.pantanal.server.content.decision.SceneDecisionCenter$sceneDecisionDao$2
            @Override // kotlin.jvm.functions.Function0
            public final c invoke() {
                return new c();
            }
        });
        h = new C0642w4(null, 4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(b bVar, ContinuationImpl continuationImpl) throws Throwable {
        SceneDecisionCenter$fetchPresetCardWithTimeout$1 sceneDecisionCenter$fetchPresetCardWithTimeout$1;
        bVar.getClass();
        if (continuationImpl instanceof SceneDecisionCenter$fetchPresetCardWithTimeout$1) {
            sceneDecisionCenter$fetchPresetCardWithTimeout$1 = (SceneDecisionCenter$fetchPresetCardWithTimeout$1) continuationImpl;
            int i = sceneDecisionCenter$fetchPresetCardWithTimeout$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sceneDecisionCenter$fetchPresetCardWithTimeout$1.label = i - Integer.MIN_VALUE;
            } else {
                sceneDecisionCenter$fetchPresetCardWithTimeout$1 = new SceneDecisionCenter$fetchPresetCardWithTimeout$1(bVar, continuationImpl);
            }
        } else {
            sceneDecisionCenter$fetchPresetCardWithTimeout$1 = new SceneDecisionCenter$fetchPresetCardWithTimeout$1(bVar, continuationImpl);
        }
        Object objB = sceneDecisionCenter$fetchPresetCardWithTimeout$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sceneDecisionCenter$fetchPresetCardWithTimeout$1.label;
        if (i2 == 0) {
            kotlin.b.b(objB);
            SceneDecisionCenter$fetchPresetCardWithTimeout$2 sceneDecisionCenter$fetchPresetCardWithTimeout$2 = new SceneDecisionCenter$fetchPresetCardWithTimeout$2(2, null);
            sceneDecisionCenter$fetchPresetCardWithTimeout$1.L$0 = bVar;
            sceneDecisionCenter$fetchPresetCardWithTimeout$1.label = 1;
            objB = g.b(AlwaysPuller.INTERVAL_REBIND, sceneDecisionCenter$fetchPresetCardWithTimeout$2, sceneDecisionCenter$fetchPresetCardWithTimeout$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(objB);
        }
        List list = (List) objB;
        if (list != null) {
            return list;
        }
        Ze.c("SceneDecisionCenter", "query: Timeout while obtaining preset new phone scene service list");
        return EmptyList.b;
    }

    public static ArrayList b(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Long lValueOf = Long.valueOf(((ServiceInfo) obj).getSceneId());
            Object arrayList3 = linkedHashMap.get(lValueOf);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(lValueOf, arrayList3);
            }
            ((List) arrayList3).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            List list = (List) entry.getValue();
            if (list == null || list.isEmpty()) {
                Ze.g("SceneDecisionCenter", "sceneId(" + jLongValue + "), service list is null or empty!");
            } else {
                ServiceInfo serviceInfo = (ServiceInfo) L6.b0(list);
                arrayList2.add(new SceneInfo(jLongValue, serviceInfo.getCardSleeveType(), list, serviceInfo.getSceneCreateTime(), serviceInfo.getSceneUpdateTime(), serviceInfo.getSceneWeight(), serviceInfo.getSceneStatus(), serviceInfo.getSceneScore(), serviceInfo.getSceneShouldFocus(), serviceInfo.getFocusTime(), serviceInfo.getExpectSceneCnt(), serviceInfo.getCombinationStrategy(), serviceInfo.getHomeFlag(), serviceInfo.getSceneLevel(), serviceInfo.getForceGuaranteed()));
            }
        }
        return arrayList2;
    }

    public static ConcurrentHashMap c() {
        return (ConcurrentHashMap) d.getValue();
    }

    public static ConcurrentHashMap d() {
        return (ConcurrentHashMap) e.getValue();
    }

    public static CopyOnWriteArrayList e() {
        return (CopyOnWriteArrayList) f.getValue();
    }

    public static c f() {
        return (c) g.getValue();
    }

    public static ArrayList g(int i, List list, boolean z, UTraceContext uTraceContext) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        if (list == null || list.isEmpty()) {
            Ze.g("SceneDecisionCenter", "getSceneListByEntrance(" + i + ") service list is null or empty!");
            return new ArrayList();
        }
        StringBuilder sbL = AbstractC0517rj.l(i, "entranceType(", "), filter before:");
        ArrayList arrayList2 = new ArrayList(I6.W(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = (ServiceInfo) it.next();
            arrayList2.add(serviceInfo.getSceneId() + '|' + serviceInfo.getServiceId() + '|' + serviceInfo.getSupportEntrance() + '|' + serviceInfo.getSupportCardSizes() + '|' + serviceInfo.getServiceInstanceId());
        }
        sbL.append(arrayList2);
        Ze.e("SceneDecisionCenter", sbL.toString());
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (((ServiceInfo) obj2).isSupportEntrance(i)) {
                arrayList3.add(obj2);
            }
        }
        if (z) {
            arrayList.addAll(arrayList3);
        } else {
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                ServiceInfo serviceInfo2 = (ServiceInfo) obj3;
                int size2 = arrayList.size();
                int i3 = 0;
                do {
                    if (i3 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i3);
                    i3++;
                } while (!Intrinsics.areEqual(((ServiceInfo) obj).getServiceId(), serviceInfo2.getServiceId()));
                ServiceInfo serviceInfo3 = (ServiceInfo) obj;
                if (serviceInfo3 == null) {
                    serviceInfo2.setServiceInstanceId("");
                    arrayList.add(serviceInfo2);
                } else if (serviceInfo2.getTimeStamp() > serviceInfo3.getTimeStamp()) {
                    arrayList.remove(serviceInfo3);
                    serviceInfo2.setServiceInstanceId("");
                    arrayList.add(serviceInfo2);
                    Ze.b("SceneDecisionCenter", "[getSceneListByEntrance] serviceId: " + serviceInfo2.getServiceId() + " has multi records, remain time:" + serviceInfo2.getTimeStamp() + ", abandon time:" + serviceInfo3.getTimeStamp());
                } else {
                    Ze.b("SceneDecisionCenter", "[getSceneListByEntrance] serviceId: " + serviceInfo2.getServiceId() + " has multi records, remain time:" + serviceInfo3.getTimeStamp() + ", abandon time:" + serviceInfo2.getTimeStamp());
                }
            }
        }
        if (uTraceContext != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : list) {
                if (!((ServiceInfo) obj4).isSupportEntrance(i)) {
                    arrayList4.add(obj4);
                }
            }
            if (!arrayList4.isEmpty()) {
                UTraceUtils$ErrorType uTraceUtils$ErrorType = UTraceUtils$ErrorType.d;
                ArrayList arrayList5 = new ArrayList(I6.W(arrayList4));
                int size3 = arrayList4.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj5 = arrayList4.get(i4);
                    i4++;
                    arrayList5.add(((ServiceInfo) obj5).getServiceId());
                }
                Uo.f(uTraceContext, uTraceUtils$ErrorType, Intrinsics.stringPlus("service notSupportEntrance:", arrayList5), 9310023);
                StringBuilder sb = new StringBuilder("[getSceneListByEntrance] notSupportServices:");
                ArrayList arrayList6 = new ArrayList(I6.W(arrayList4));
                int size4 = arrayList4.size();
                int i5 = 0;
                while (i5 < size4) {
                    Object obj6 = arrayList4.get(i5);
                    i5++;
                    ServiceInfo serviceInfo4 = (ServiceInfo) obj6;
                    arrayList6.add("sceneId:" + serviceInfo4.getSceneId() + " serviceId:" + serviceInfo4.getServiceId() + " supportEntrance:" + serviceInfo4.getSupportEntrance());
                }
                sb.append(arrayList6);
                sb.append(' ');
                Ze.b("SceneDecisionCenter", sb.toString());
            }
        }
        StringBuilder sbL2 = AbstractC0517rj.l(i, "entranceType(", "), filter after:");
        ArrayList arrayList7 = new ArrayList(I6.W(arrayList));
        int size5 = arrayList.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj7 = arrayList.get(i6);
            i6++;
            ServiceInfo serviceInfo5 = (ServiceInfo) obj7;
            arrayList7.add(serviceInfo5.getSceneId() + '|' + serviceInfo5.getServiceId() + '|' + serviceInfo5.getSupportEntrance() + '|' + serviceInfo5.getSupportCardSizes() + '|' + serviceInfo5.getServiceInstanceId() + '|' + serviceInfo5.getTimeStamp());
        }
        sbL2.append(arrayList7);
        Ze.e("SceneDecisionCenter", sbL2.toString());
        return b(arrayList);
    }

    public static /* synthetic */ ArrayList h(int i, List list, boolean z, int i2) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return g(i, list, z, null);
    }

    public static void i(b bVar, Integer num, UTraceContext uTraceContext, int i) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            uTraceContext = null;
        }
        bVar.getClass();
        Function2 sceneDecisionCenter$query$1 = new SceneDecisionCenter$query$1(uTraceContext, num, null);
        CoroutineStart coroutineStart = CoroutineStart.e;
        CoroutineContext coroutineContext = (2 & 1) != 0 ? EmptyCoroutineContext.INSTANCE : b;
        if ((2 & 2) != 0) {
            coroutineStart = CoroutineStart.b;
        }
        CoroutineContext coroutineContextA = kotlinx.coroutines.b.a(EmptyCoroutineContext.INSTANCE, coroutineContext, true);
        A8 a8 = R8.b;
        if (coroutineContextA != a8 && coroutineContextA.get(ContinuationInterceptor.Key) == null) {
            coroutineContextA = coroutineContextA.plus(a8);
        }
        Cm c0234he = coroutineStart == CoroutineStart.c ? new C0234he(coroutineContextA, sceneDecisionCenter$query$1) : new Cm(coroutineContextA, true);
        c0234he.R(coroutineStart, c0234he, sceneDecisionCenter$query$1);
        c = c0234he;
    }

    public static void k(int i, boolean z) {
        Ze.e("SceneDecisionCenter", "unRegisterScene entranceType:" + i + " isSupportMultiInstance:" + z);
        if (z) {
            d().remove(Integer.valueOf(i));
        } else {
            c().remove(Integer.valueOf(i));
        }
        if (c().isEmpty() && d().isEmpty()) {
            Ze.e("SceneDecisionCenter", "unRegisterScene mSceneListObserverMap and mSceneMultiInstanceListObserverMap is empty unregisterContentObserver");
            c cVarF = f();
            cVarF.getClass();
            C0642w4 observer = h;
            Intrinsics.checkNotNullParameter(observer, "observer");
            c.e = kotlinx.coroutines.a.d(AbstractC0200g8.a(cVarF.a), null, new SceneDecisionDao$unregisterContentObserver$1(observer, cVarF, null), 3);
        }
        Ze.e("SceneDecisionCenter", "unRegisterScene isSupportMultiInstance:" + z + " putInt group_card_registration_status: 0");
        SceneDecisionCenter$saveGroupCardRegistrationStatus$1 sceneDecisionCenter$saveGroupCardRegistrationStatus$1 = new SceneDecisionCenter$saveGroupCardRegistrationStatus$1(0, null);
        CoroutineStart coroutineStart = CoroutineStart.b;
        CoroutineContext coroutineContextA = kotlinx.coroutines.b.a(EmptyCoroutineContext.INSTANCE, b, true);
        A8 a8 = R8.b;
        if (coroutineContextA != a8 && coroutineContextA.get(ContinuationInterceptor.Key) == null) {
            coroutineContextA = coroutineContextA.plus(a8);
        }
        AbstractC0302k cm = new Cm(coroutineContextA, true);
        cm.R(coroutineStart, cm, sceneDecisionCenter$saveGroupCardRegistrationStatus$1);
    }

    public final void j(int i, boolean z, InterfaceC0518rk observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Ze.e("SceneDecisionCenter", "registerScene entranceType:" + i + " isSupportMultiInstance:" + z);
        if (z) {
            d().put(Integer.valueOf(i), observer);
        } else {
            c().put(Integer.valueOf(i), observer);
        }
        c cVarF = f();
        cVarF.getClass();
        C0642w4 observer2 = h;
        Intrinsics.checkNotNullParameter(observer2, "observer");
        c.e = kotlinx.coroutines.a.d(AbstractC0200g8.a(cVarF.a), null, new SceneDecisionDao$registerContentObserver$1(observer2, cVarF, null), 3);
        Ze.e("SceneDecisionCenter", "registerScene isSupportMultiInstance:" + z + " putInt group_card_registration_status: 1");
        i(this, Integer.valueOf(i), null, 2);
        SceneDecisionCenter$saveGroupCardRegistrationStatus$1 sceneDecisionCenter$saveGroupCardRegistrationStatus$1 = new SceneDecisionCenter$saveGroupCardRegistrationStatus$1(1, null);
        CoroutineStart coroutineStart = CoroutineStart.b;
        CoroutineContext coroutineContextA = kotlinx.coroutines.b.a(EmptyCoroutineContext.INSTANCE, b, true);
        A8 a8 = R8.b;
        if (coroutineContextA != a8 && coroutineContextA.get(ContinuationInterceptor.Key) == null) {
            coroutineContextA = coroutineContextA.plus(a8);
        }
        AbstractC0302k cm = new Cm(coroutineContextA, true);
        cm.R(coroutineStart, cm, sceneDecisionCenter$saveGroupCardRegistrationStatus$1);
    }
}
