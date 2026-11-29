package com.pantanal.server.content.decision;

import com.oplus.systemui.plugins.r8.A8;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.C0234he;
import com.oplus.systemui.plugins.r8.C0369ma;
import com.oplus.systemui.plugins.r8.C0451p8;
import com.oplus.systemui.plugins.r8.C0642w4;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Uo;
import com.oplus.systemui.plugins.r8.W7;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.server.content.recommendlist.ListObserver;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import com.pantanal.server.content.utils.UTraceUtils$ErrorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0172f8 {
    public static Cm e;
    public static final C0642w4 k;
    public static final InterfaceC0206ge l;
    public final /* synthetic */ W7 b = AbstractC0200g8.b();
    public static final a c = new a();
    public static final C0369ma d = AbstractC0510rc.u("#query_data");
    public static final InterfaceC0206ge f = kotlin.a.b(new Function0<ConcurrentHashMap<Integer, ListObserver>>() { // from class: com.pantanal.server.content.decision.DecisionCenter$mObserversMap$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, ListObserver> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public static final InterfaceC0206ge g = kotlin.a.b(new Function0<ConcurrentHashMap<Integer, ListObserver>>() { // from class: com.pantanal.server.content.decision.DecisionCenter$mMultiInstanceObserversMap$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, ListObserver> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public static final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public static final InterfaceC0206ge i = kotlin.a.b(new Function0<ConcurrentHashMap<Integer, Boolean>>() { // from class: com.pantanal.server.content.decision.DecisionCenter$mEntranceMultiSupportMap$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, Boolean> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public static final InterfaceC0206ge j = kotlin.a.b(new Function0<C0451p8>() { // from class: com.pantanal.server.content.decision.DecisionCenter$decisionDao$2
        @Override // kotlin.jvm.functions.Function0
        public final C0451p8 invoke() {
            return new C0451p8();
        }
    });

    static {
        kotlin.a.b(new Function0<ConcurrentHashMap<Integer, Object>>() { // from class: com.pantanal.server.content.decision.DecisionCenter$mMultiInstanceSupportObserverMap$2
            @Override // kotlin.jvm.functions.Function0
            public final ConcurrentHashMap<Integer, Object> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        k = new C0642w4(null, 2);
        l = kotlin.a.b(new Function0<CopyOnWriteArrayList<ServiceInfo>>() { // from class: com.pantanal.server.content.decision.DecisionCenter$mRecommendList$2
            @Override // kotlin.jvm.functions.Function0
            public final CopyOnWriteArrayList<ServiceInfo> invoke() {
                return new CopyOnWriteArrayList<>();
            }
        });
    }

    public static final void a(a aVar, List list, UTraceContext uTraceContext, Integer num) {
        aVar.getClass();
        h().clear();
        h().addAll(list);
        ArrayList arrayList = new ArrayList(I6.W(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = (ServiceInfo) it.next();
            arrayList.add(serviceInfo.getServiceId() + Typography.amp + serviceInfo.getServiceInstanceId() + Typography.amp + serviceInfo.isSupportMultiInstance());
        }
        Ze.b("DecisionCenter", Intrinsics.stringPlus("[updateRecommendList] all list:", arrayList));
        if (num == null) {
            Ze.f("DecisionCenter", "receive changed from ums, notifyAllObservers");
            boolean zIsEmpty = g().isEmpty();
            CopyOnWriteArrayList<Integer> copyOnWriteArrayList = h;
            a aVar2 = c;
            if (zIsEmpty) {
                Ze.c("DecisionCenter", "register error,please check register...");
            } else if (copyOnWriteArrayList.isEmpty()) {
                Iterator it2 = g().keySet().iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    aVar2.getClass();
                    ListObserver listObserver = (ListObserver) g().get(Integer.valueOf(iIntValue));
                    if (listObserver != null) {
                        listObserver.onListChanged(e(iIntValue, uTraceContext), uTraceContext);
                    }
                    Ze.a("DecisionCenter", Intrinsics.stringPlus("notifyAllObservers key = ", Integer.valueOf(iIntValue)));
                }
            } else {
                for (Integer key : copyOnWriteArrayList) {
                    aVar2.getClass();
                    ListObserver listObserver2 = (ListObserver) g().get(key);
                    if (listObserver2 != null) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        listObserver2.onListChanged(e(key.intValue(), uTraceContext), uTraceContext);
                    }
                    Ze.a("DecisionCenter", Intrinsics.stringPlus("notifyAllObservers key = ", key));
                }
            }
            if (f().isEmpty()) {
                Ze.g("DecisionCenter", "mMultiInstanceObserversMap is empty...");
            } else if (copyOnWriteArrayList.isEmpty()) {
                Iterator it3 = f().keySet().iterator();
                while (it3.hasNext()) {
                    int iIntValue2 = ((Number) it3.next()).intValue();
                    aVar2.getClass();
                    ListObserver listObserver3 = (ListObserver) f().get(Integer.valueOf(iIntValue2));
                    if (listObserver3 != null) {
                        listObserver3.onListChanged(e(iIntValue2, uTraceContext), uTraceContext);
                    }
                    Ze.a("DecisionCenter", Intrinsics.stringPlus("notifyAllMultiInstanceObservers key = ", Integer.valueOf(iIntValue2)));
                }
            } else {
                for (Integer key2 : copyOnWriteArrayList) {
                    aVar2.getClass();
                    ListObserver listObserver4 = (ListObserver) f().get(key2);
                    if (listObserver4 != null) {
                        Intrinsics.checkNotNullExpressionValue(key2, "key");
                        listObserver4.onListChanged(e(key2.intValue(), uTraceContext), uTraceContext);
                    }
                    Ze.a("DecisionCenter", Intrinsics.stringPlus("notifyAllMultiInstanceObservers key = ", key2));
                }
            }
        } else {
            int iIntValue3 = num.intValue();
            ListObserver listObserver5 = (ListObserver) g().get(num);
            if (listObserver5 != null) {
                listObserver5.onListChanged(e(iIntValue3, uTraceContext), uTraceContext);
            }
            ListObserver listObserver6 = (ListObserver) f().get(num);
            if (listObserver6 != null) {
                listObserver6.onListChanged(e(iIntValue3, uTraceContext), uTraceContext);
            }
        }
        Uo.e(uTraceContext);
    }

    public static List b(List list) {
        Object next;
        Ze.e("DecisionCenter", "[filterMultiInstance] start");
        if (list == null || list.isEmpty()) {
            Ze.g("DecisionCenter", "[filterMultiInstance] filter list is null or empty.");
            return EmptyList.b;
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String serviceId = ((ServiceInfo) obj).getServiceId();
            Object arrayList2 = linkedHashMap.get(serviceId);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(serviceId, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            if (list2 != null && !list2.isEmpty()) {
                if (list2.size() == 1) {
                    ((ServiceInfo) list2.get(0)).setServiceInstanceId("");
                    arrayList.addAll(list2);
                } else {
                    Iterator it = list2.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            long timeStamp = ((ServiceInfo) next).getTimeStamp();
                            do {
                                Object next2 = it.next();
                                long timeStamp2 = ((ServiceInfo) next2).getTimeStamp();
                                if (timeStamp < timeStamp2) {
                                    next = next2;
                                    timeStamp = timeStamp2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    ServiceInfo serviceInfo = (ServiceInfo) next;
                    if (serviceInfo != null) {
                        serviceInfo.setServiceInstanceId("");
                        arrayList.add(serviceInfo);
                    }
                    StringBuilder sbO = com.heytap.log.a.o("[filterMultiInstance] serviceId: ", str, " has ");
                    sbO.append(list2.size());
                    sbO.append(" records, remain last time:");
                    sbO.append(serviceInfo != null ? Long.valueOf(serviceInfo.getTimeStamp()) : null);
                    Ze.b("DecisionCenter", sbO.toString());
                }
            }
        }
        Ze.e("DecisionCenter", "[filterMultiInstance] end");
        return arrayList;
    }

    public static C0451p8 c() {
        return (C0451p8) j.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0190  */
    public static ArrayList e(int i2, UTraceContext uTraceContext) {
        boolean z;
        Object next;
        int i3 = 0;
        if (i2 == Integer.MIN_VALUE) {
            Ze.e("DecisionCenter", "[getAllServiceWithoutMulti] start");
            ArrayList arrayList = new ArrayList();
            CopyOnWriteArrayList copyOnWriteArrayListH = h();
            if (copyOnWriteArrayListH == null || copyOnWriteArrayListH.isEmpty()) {
                Ze.e("DecisionCenter", "[getAllServiceWithoutMulti] mRecommendList is null or empty.");
                return arrayList;
            }
            arrayList.addAll(b(h()));
            ArrayList arrayList2 = new ArrayList(I6.W(arrayList));
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ServiceInfo serviceInfo = (ServiceInfo) obj;
                arrayList2.add(serviceInfo.getServiceId() + Typography.amp + serviceInfo.getServiceInstanceId() + Typography.amp + serviceInfo.getTimeStamp() + serviceInfo.isSupportMultiInstance());
            }
            Ze.b("DecisionCenter", Intrinsics.stringPlus("[getListByEntranceType] serviceList:", arrayList2));
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        boolean zAreEqual = Intrinsics.areEqual(((Map) i.getValue()).get(Integer.valueOf(i2)), Boolean.TRUE);
        Ze.b("DecisionCenter", "[getListByEntranceType] entranceType:" + i2 + ", isSupportMultiInstance:" + zAreEqual);
        List listR0 = L6.r0(h());
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listR0) {
            if (((ServiceInfo) obj2).isSupportEntrance(i2)) {
                arrayList4.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size2 = arrayList4.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayList4.get(i4);
            i4++;
            String serviceId = ((ServiceInfo) obj3).getServiceId();
            Object arrayList5 = linkedHashMap.get(serviceId);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
                linkedHashMap.put(serviceId, arrayList5);
            }
            ((List) arrayList5).add(obj3);
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            List list = (List) ((Map.Entry) it.next()).getValue();
            if (list != null && !list.isEmpty()) {
                if (list.size() == 1 || zAreEqual) {
                    if (!zAreEqual) {
                        ((ServiceInfo) list.get(0)).setServiceInstanceId("");
                    }
                    arrayList3.addAll(list);
                } else {
                    Iterator it2 = list.iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            long timeStamp = ((ServiceInfo) next).getTimeStamp();
                            do {
                                Object next2 = it2.next();
                                long timeStamp2 = ((ServiceInfo) next2).getTimeStamp();
                                if (timeStamp < timeStamp2) {
                                    next = next2;
                                    timeStamp = timeStamp2;
                                }
                            } while (it2.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    ServiceInfo serviceInfo2 = (ServiceInfo) next;
                    if (serviceInfo2 != null) {
                        serviceInfo2.setServiceInstanceId("");
                        arrayList3.add(serviceInfo2);
                    }
                }
            }
        }
        if (uTraceContext == null) {
            z = zAreEqual;
        } else {
            c.getClass();
            CopyOnWriteArrayList copyOnWriteArrayListH2 = h();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : copyOnWriteArrayListH2) {
                if (!((ServiceInfo) obj4).isSupportEntrance(i2)) {
                    arrayList6.add(obj4);
                }
            }
            if (arrayList6.isEmpty()) {
                z = zAreEqual;
            } else {
                UTraceUtils$ErrorType uTraceUtils$ErrorType = UTraceUtils$ErrorType.d;
                ArrayList arrayList7 = new ArrayList(I6.W(arrayList6));
                int size3 = arrayList6.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = arrayList6.get(i5);
                    i5++;
                    arrayList7.add(((ServiceInfo) obj5).getServiceId());
                }
                Uo.f(uTraceContext, uTraceUtils$ErrorType, Intrinsics.stringPlus("service notSupportEntrance:", arrayList7), 9310003);
                StringBuilder sb = new StringBuilder("[uploadNotSupportEntranceError] notSupportServices:");
                ArrayList arrayList8 = new ArrayList(I6.W(arrayList6));
                int size4 = arrayList6.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList6.get(i6);
                    i6++;
                    ServiceInfo serviceInfo3 = (ServiceInfo) obj6;
                    arrayList8.add("sceneId:" + serviceInfo3.getSceneId() + " serviceId:" + serviceInfo3.getServiceId() + " policy:" + ((Object) serviceInfo3.getPolicy()) + "supportEntrance:" + serviceInfo3.getSupportEntrance());
                    zAreEqual = zAreEqual;
                }
                z = zAreEqual;
                sb.append(arrayList8);
                sb.append(' ');
                Ze.b("DecisionCenter", sb.toString());
            }
        }
        StringBuilder sb2 = new StringBuilder("[getListByEntranceType] entranceType:");
        sb2.append(i2);
        sb2.append(", isSupportMultiInstance:");
        sb2.append(z);
        sb2.append(", serviceList:");
        ArrayList arrayList9 = new ArrayList(I6.W(arrayList3));
        int size5 = arrayList3.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj7 = arrayList3.get(i7);
            i7++;
            ServiceInfo serviceInfo4 = (ServiceInfo) obj7;
            arrayList9.add(serviceInfo4.getServiceId() + Typography.amp + serviceInfo4.getServiceInstanceId() + Typography.amp + serviceInfo4.getTimeStamp() + Typography.amp + serviceInfo4.isSupportMultiInstance());
        }
        sb2.append(arrayList9);
        Ze.b("DecisionCenter", sb2.toString());
        return arrayList3;
    }

    public static Map f() {
        return (Map) g.getValue();
    }

    public static Map g() {
        return (Map) f.getValue();
    }

    public static CopyOnWriteArrayList h() {
        return (CopyOnWriteArrayList) l.getValue();
    }

    public static Long i(String serviceId) {
        Object next;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Ze.f("DecisionCenter", "getVersionByServiceId serviceId:" + serviceId + ", mRecommendList.size = :" + h().size());
        Iterator it = h().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ServiceInfo) next).getServiceId(), serviceId));
        ServiceInfo serviceInfo = (ServiceInfo) next;
        Long lValueOf = serviceInfo != null ? Long.valueOf(serviceInfo.getVersionCode()) : null;
        Ze.a("DecisionCenter", "getVersionByServiceId serviceId:" + serviceId + " result:" + lValueOf);
        return lValueOf;
    }

    public static void j(a aVar, Integer num, UTraceContext uTraceContext, int i2) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            uTraceContext = null;
        }
        aVar.getClass();
        Function2 decisionCenter$query$1 = new DecisionCenter$query$1(uTraceContext, num, null);
        CoroutineStart coroutineStart = CoroutineStart.e;
        CoroutineContext coroutineContext = (2 & 1) != 0 ? EmptyCoroutineContext.INSTANCE : d;
        if ((2 & 2) != 0) {
            coroutineStart = CoroutineStart.b;
        }
        CoroutineContext coroutineContextA = kotlinx.coroutines.b.a(EmptyCoroutineContext.INSTANCE, coroutineContext, true);
        A8 a8 = R8.b;
        if (coroutineContextA != a8 && coroutineContextA.get(ContinuationInterceptor.Key) == null) {
            coroutineContextA = coroutineContextA.plus(a8);
        }
        Cm c0234he = coroutineStart == CoroutineStart.c ? new C0234he(coroutineContextA, decisionCenter$query$1) : new Cm(coroutineContextA, true);
        c0234he.R(coroutineStart, c0234he, decisionCenter$query$1);
        e = c0234he;
    }

    public static void l(int i2, boolean z) {
        Object objA;
        Ze.e("DecisionCenter", "entrance:" + i2 + " call unregister() isSupportMultiInstance:" + z + ",registered entrance:" + g().keySet() + ",registered multiInstance entrance:" + f().keySet());
        a aVar = c;
        try {
            if (z) {
                aVar.getClass();
                if (f().containsKey(Integer.valueOf(i2))) {
                    f().remove(Integer.valueOf(i2));
                } else {
                    Ze.g("DecisionCenter", "entrance:" + i2 + " not register multiInstanceObservers...");
                }
            } else {
                aVar.getClass();
                if (g().containsKey(Integer.valueOf(i2))) {
                    g().remove(Integer.valueOf(i2));
                } else {
                    Ze.g("DecisionCenter", "entrance:" + i2 + " not register...");
                }
            }
            aVar.getClass();
            if (g().isEmpty() && f().isEmpty()) {
                C0451p8 c0451p8C = c();
                C0642w4 observer = k;
                c0451p8C.getClass();
                Intrinsics.checkNotNullParameter(observer, "observer");
                C0451p8.d = kotlinx.coroutines.a.d(AbstractC0200g8.a(c0451p8C.a), null, new DecisionDao$unregisterContentObserver$1(observer, null), 3);
            }
            h.remove(Integer.valueOf(i2));
            objA = (Boolean) ((Map) i.getValue()).remove(Integer.valueOf(i2));
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        if (Result.a(objA) != null) {
            Ze.g("DecisionCenter", "unregister failed isSupportMultiInstance:" + z + "...");
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0172f8
    public final CoroutineContext d() {
        return this.b.b;
    }

    public final void k(int i2, boolean z, ListObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Ze.e("DecisionCenter", "entrance:" + i2 + " call register(),registered entrance:" + g().keySet());
        h.add(Integer.valueOf(i2));
        if (z) {
            f().put(Integer.valueOf(i2), observer);
        } else {
            g().put(Integer.valueOf(i2), observer);
        }
        ((Map) i.getValue()).put(Integer.valueOf(i2), Boolean.valueOf(z));
        if (f().size() + g().size() == 1) {
            C0451p8 c0451p8C = c();
            c0451p8C.getClass();
            C0642w4 observer2 = k;
            Intrinsics.checkNotNullParameter(observer2, "observer");
            C0451p8.d = kotlinx.coroutines.a.d(AbstractC0200g8.a(c0451p8C.a), null, new DecisionDao$registerContentObserver$1(observer2, null), 3);
        }
        j(this, Integer.valueOf(i2), null, 2);
    }
}
