package pantanal.decision;

import android.content.Context;
import android.os.Looper;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0687xl;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.InterfaceC0518rk;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.server.content.decision.b;
import com.pantanal.server.content.decision.c;
import com.pantanal.server.content.recommendlist.SceneInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes2.dex */
public final class SceneDecisionAdapter {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "SceneDecisionAdapter";
    private final Context context;
    private final InterfaceC0206ge entranceToOuterCommonObservers$delegate = a.b(new Function0<ConcurrentHashMap<Integer, CopyOnWriteArraySet<PantaSceneListObserver>>>() { // from class: pantanal.decision.SceneDecisionAdapter$entranceToOuterCommonObservers$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, CopyOnWriteArraySet<PantaSceneListObserver>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    private final InterfaceC0206ge entranceToOuterMultiInstanceObservers$delegate = a.b(new Function0<ConcurrentHashMap<Integer, CopyOnWriteArraySet<PantaSceneListObserver>>>() { // from class: pantanal.decision.SceneDecisionAdapter$entranceToOuterMultiInstanceObservers$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, CopyOnWriteArraySet<PantaSceneListObserver>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    private final InterfaceC0206ge entranceToStaticCommonObserver$delegate = a.b(new Function0<ConcurrentHashMap<Integer, InterfaceC0518rk>>() { // from class: pantanal.decision.SceneDecisionAdapter$entranceToStaticCommonObserver$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, InterfaceC0518rk> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    private final InterfaceC0206ge entranceToStaticMultiInstanceObserver$delegate = a.b(new Function0<ConcurrentHashMap<Integer, InterfaceC0518rk>>() { // from class: pantanal.decision.SceneDecisionAdapter$entranceToStaticMultiInstanceObserver$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Integer, InterfaceC0518rk> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SceneDecisionAdapter(Context context) {
        this.context = context;
    }

    private final InterfaceC0518rk buildStaticSceneObserver(final int i, final boolean z) {
        return new InterfaceC0518rk() { // from class: pantanal.decision.SceneDecisionAdapter.buildStaticSceneObserver.1
            @Override // com.oplus.systemui.plugins.r8.InterfaceC0518rk
            public void onListChanged(List<SceneInfo> originList, UTraceContext uTraceContext) {
                Intrinsics.checkNotNullParameter(originList, "originList");
                if (z) {
                    ILog.DefaultImpls.i$default(Oh.b, SceneDecisionAdapter.TAG, AbstractC0517rj.h(originList.size(), "registerSceneMultiInstanceObserver,receive new multi instance scene data from static sdk,scene count = "), false, null, false, 0, false, null, 252, null);
                } else {
                    ILog.DefaultImpls.i$default(Oh.b, SceneDecisionAdapter.TAG, AbstractC0517rj.h(originList.size(), "registerSceneListObserver,receive new scene data from static sdk,scene count = "), false, null, false, 0, false, null, 252, null);
                }
                this.printOriginSceneList(originList, z);
                if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                    kotlinx.coroutines.a.d(AbstractC0200g8.a((f) com.pantanal.fundation.internal.thread.a.c.getValue()), null, new SceneDecisionAdapter$buildStaticSceneObserver$1$onListChanged$1(this, i, originList, z, null), 3);
                } else {
                    this.parseSceneListAndNotity(i, originList, z);
                }
            }
        };
    }

    private final PantaSceneInfo convertToPantaSceneBean(int i, SceneInfo sceneInfo, Function2<? super Integer, ? super String, Unit> function2) {
        List<com.pantanal.server.content.recommendlist.ServiceInfo> serviceList = sceneInfo.getServiceList();
        ArrayList arrayList = new ArrayList(I6.W(serviceList));
        Iterator<T> it = serviceList.iterator();
        while (it.hasNext()) {
            arrayList.add(DecisionHelper.toDecisionServiceInfo((com.pantanal.server.content.recommendlist.ServiceInfo) it.next(), i, function2));
        }
        return new PantaSceneInfo(sceneInfo.getSceneId(), sceneInfo.getCardSleeveType(), L6.r0(arrayList), sceneInfo.getCreateTime(), sceneInfo.getUpdateTime(), sceneInfo.getScore(), sceneInfo.getShouldFocus(), sceneInfo.getExpectSceneCnt(), sceneInfo.getHomeFlag(), sceneInfo.getSceneLevel(), sceneInfo.getFocusTime(), sceneInfo.getCombinationStrategy(), sceneInfo.getForceGuaranteed());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PantaSceneInfo convertToPantaSceneBean$default(SceneDecisionAdapter sceneDecisionAdapter, int i, SceneInfo sceneInfo, Function2 function2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function2 = null;
        }
        return sceneDecisionAdapter.convertToPantaSceneBean(i, sceneInfo, function2);
    }

    private final List<PantaSceneInfo> convertToPantaSceneList(int i, List<SceneInfo> list, Function2<? super Integer, ? super String, Unit> function2) {
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList(I6.W(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            PantaSceneInfo pantaSceneInfoConvertToPantaSceneBean = convertToPantaSceneBean(i, (SceneInfo) it.next(), function2);
            stringBuffer.append(pantaSceneInfoConvertToPantaSceneBean.getReportSceneInfo());
            arrayList.add(pantaSceneInfoConvertToPantaSceneBean);
        }
        List<PantaSceneInfo> listR0 = L6.r0(arrayList);
        com.pantanal.fundation.internal.track.a.f.i().d(i).j(stringBuffer.toString(), null, 2);
        return listR0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List convertToPantaSceneList$default(SceneDecisionAdapter sceneDecisionAdapter, int i, List list, Function2 function2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function2 = null;
        }
        return sceneDecisionAdapter.convertToPantaSceneList(i, list, function2);
    }

    private final ConcurrentHashMap<Integer, CopyOnWriteArraySet<PantaSceneListObserver>> getEntranceToOuterCommonObservers() {
        return (ConcurrentHashMap) this.entranceToOuterCommonObservers$delegate.getValue();
    }

    private final ConcurrentHashMap<Integer, CopyOnWriteArraySet<PantaSceneListObserver>> getEntranceToOuterMultiInstanceObservers() {
        return (ConcurrentHashMap) this.entranceToOuterMultiInstanceObservers$delegate.getValue();
    }

    private final ConcurrentHashMap<Integer, InterfaceC0518rk> getEntranceToStaticCommonObserver() {
        return (ConcurrentHashMap) this.entranceToStaticCommonObserver$delegate.getValue();
    }

    private final ConcurrentHashMap<Integer, InterfaceC0518rk> getEntranceToStaticMultiInstanceObserver() {
        return (ConcurrentHashMap) this.entranceToStaticMultiInstanceObserver$delegate.getValue();
    }

    private final void notifyToObservers(int i, List<PantaSceneInfo> list, boolean z) {
        Set set;
        if (z) {
            set = (CopyOnWriteArraySet) getEntranceToOuterMultiInstanceObservers().get(Integer.valueOf(i));
            if (set == null) {
                set = EmptySet.b;
            }
        } else {
            set = (CopyOnWriteArraySet) getEntranceToOuterCommonObservers().get(Integer.valueOf(i));
            if (set == null) {
                set = EmptySet.b;
            }
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, "notifyToObservers begin,supportMultiInstance =" + z + ",finally to entrance scene list size = " + list.size() + ",total observer count = " + set.size(), false, null, false, 0, false, null, 252, null);
        printPantaSceneList(list);
        C0687xl.n(com.pantanal.fundation.internal.track.a.f.i().d(i), null, set.size(), 3);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((PantaSceneListObserver) it.next()).onSceneListChanged(list);
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.h(set.size(), "notifyToObservers done,total observer count = "), false, null, false, 0, false, null, 252, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void parseSceneListAndNotity(int i, List<SceneInfo> list, boolean z) {
        notifyToObservers(i, convertToPantaSceneList(i, list, new Function2<Integer, String, Unit>() { // from class: pantanal.decision.SceneDecisionAdapter$parseSceneListAndNotity$errorCallback$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                invoke(num.intValue(), str);
                return Unit.a;
            }

            public final void invoke(int i2, String errorInfo) {
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                ILog.DefaultImpls.i$default(Oh.b, SceneDecisionAdapter.TAG, "parseSceneListAndNotity errorCallback errorCode:" + i2 + ", errorInfo:" + errorInfo, false, null, false, 0, false, null, 252, null);
            }
        }), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void printOriginSceneList(List<SceneInfo> list, boolean z) {
        StringBuilder sb = new StringBuilder("printOriginSceneList scene count = " + list.size() + ",supportMultiInstance=" + z + ",scene detail:\n");
        StringBuilder sb2 = new StringBuilder();
        for (SceneInfo sceneInfo : list) {
            String sensitiveMessageOfServiceList = DecisionHelper.getSensitiveMessageOfServiceList(sceneInfo.getServiceList());
            if (sensitiveMessageOfServiceList.length() > 0) {
                sb2.append(sensitiveMessageOfServiceList + "\n");
            }
            SceneInfo sceneInfoCopy$default = SceneInfo.copy$default(sceneInfo, 0L, 0, DecisionHelper.getSimplifyServiceList(sceneInfo.getServiceList()), 0L, 0L, 0, 0, 0.0f, false, 0L, 0, 0, false, 0, false, 32763, null);
            sb.append("scene:" + sceneInfo.getSceneId() + ",service count = " + sceneInfo.getServiceList().size() + ",full data= " + sceneInfoCopy$default + "\n");
        }
        Oh oh = Oh.b;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "sensitiveMsgSb.toString()");
        ILog.DefaultImpls.i$default(oh, TAG, string, false, string2, false, 0, false, null, 244, null);
    }

    private final void printPantaSceneList(List<PantaSceneInfo> list) {
        StringBuilder sb = new StringBuilder(com.heytap.log.a.e(list.size(), "notifyToObservers begin,printPantaSceneList scene count = ", ",scene detail:\n"));
        for (PantaSceneInfo pantaSceneInfo : list) {
            sb.append("scene:" + pantaSceneInfo.getSceneID() + ",service count = " + pantaSceneInfo.getServiceList().size() + ",full data= " + pantaSceneInfo + "\n");
        }
        Oh oh = Oh.b;
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        ILog.DefaultImpls.i$default(oh, TAG, string, false, null, false, 0, false, null, 252, null);
    }

    private final void queryAndNotify(int i, int i2, boolean z) {
        ILog.DefaultImpls.i$default(Oh.b, TAG, "queryAndNotify,begin entrance = " + Entrance.Companion.findByType(i2), false, null, false, 0, false, null, 252, null);
        com.pantanal.fundation.internal.track.a.f.i().d(i2).k(1);
        notifyToObservers(i2, queryRecommendSceneList(i2, i, z), z);
    }

    public static /* synthetic */ List queryRecommendSceneList$default(SceneDecisionAdapter sceneDecisionAdapter, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        return sceneDecisionAdapter.queryRecommendSceneList(i, i2, z);
    }

    private final void registSceneMultiInstanceObserverToStaticSdk(int i) {
        InterfaceC0518rk observer = buildStaticSceneObserver(i, true);
        com.pantanal.server.content.sdk.a.c.j();
        Intrinsics.checkNotNullParameter(observer, "observer");
        b.a.j(i, true, observer);
        getEntranceToStaticMultiInstanceObserver().put(Integer.valueOf(i), observer);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "registSceneMultiInstanceObserverToStaticSdk done,entrance=" + Entrance.Companion.findByType(i), false, null, false, 0, false, null, 252, null);
    }

    private final void registerSceneCommonObserverToStaticSdk(int i) {
        InterfaceC0518rk observer = buildStaticSceneObserver(i, false);
        com.pantanal.server.content.sdk.a.c.j();
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(observer, "observer");
        b.a.j(i, false, observer);
        com.pantanal.fundation.internal.track.a.f.i().d(i).h(11);
        getEntranceToStaticCommonObserver().put(Integer.valueOf(i), observer);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "registerSceneObserverToStaticSdk done,entrance=" + Entrance.Companion.findByType(i), false, null, false, 0, false, null, 252, null);
    }

    public final List<PantaSceneInfo> queryRecommendSceneList(int i, int i2, boolean z) {
        List listB;
        Object next;
        ILog.DefaultImpls.i$default(Oh.b, TAG, "queryRecommendSceneList begin,entrance = " + Entrance.Companion.findByType(i), false, null, false, 0, false, null, 252, null);
        com.pantanal.server.content.sdk.a.c.j();
        b bVar = b.a;
        Ze.e("SceneDecisionCenter", "query scene recommend list, entranceType:" + i + ", isSupportMultiInstance = " + z + ' ');
        c cVarF = b.f();
        InterfaceC0206ge interfaceC0206ge = c.c;
        cVarF.getClass();
        List listH = b.h(i, c.b(null), z, 8);
        Hc.v("SceneDecisionCenter", listH, "querySceneRecommendList", "sceneResultList");
        if (!z) {
            b.f().getClass();
            ArrayList arrayListB = c.b(null);
            Ze.e("SceneDecisionCenter", "[filterSceneMultiInstance] start");
            if (arrayListB.isEmpty()) {
                Ze.g("SceneDecisionCenter", "[filterSceneMultiInstance] filter list is null or empty.");
                listB = EmptyList.b;
            } else {
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayListB.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayListB.get(i3);
                    i3++;
                    String serviceId = ((com.pantanal.server.content.recommendlist.ServiceInfo) obj).getServiceId();
                    Object arrayList2 = linkedHashMap.get(serviceId);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(serviceId, arrayList2);
                    }
                    ((List) arrayList2).add(obj);
                }
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    List list = (List) ((Map.Entry) it.next()).getValue();
                    if (!list.isEmpty()) {
                        if (list.size() == 1) {
                            ((com.pantanal.server.content.recommendlist.ServiceInfo) list.get(0)).setServiceInstanceId("");
                            arrayList.addAll(list);
                        } else {
                            Iterator it2 = list.iterator();
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (it2.hasNext()) {
                                    long timeStamp = ((com.pantanal.server.content.recommendlist.ServiceInfo) next).getTimeStamp();
                                    do {
                                        Object next2 = it2.next();
                                        long timeStamp2 = ((com.pantanal.server.content.recommendlist.ServiceInfo) next2).getTimeStamp();
                                        if (timeStamp < timeStamp2) {
                                            next = next2;
                                            timeStamp = timeStamp2;
                                        }
                                    } while (it2.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo = (com.pantanal.server.content.recommendlist.ServiceInfo) next;
                            if (serviceInfo != null) {
                                serviceInfo.setServiceInstanceId("");
                                arrayList.add(serviceInfo);
                            }
                            StringBuilder sb = new StringBuilder("[filterSceneMultiInstance] serviceId: ");
                            sb.append((Object) (serviceInfo == null ? null : serviceInfo.getServiceId()));
                            sb.append(" has ");
                            sb.append(list.size());
                            sb.append(" records, remain last time:");
                            sb.append(serviceInfo == null ? null : Long.valueOf(serviceInfo.getTimeStamp()));
                            sb.append(" and rest serviceInstanceId empty");
                            Ze.b("SceneDecisionCenter", sb.toString());
                        }
                    }
                }
                listB = b.b(arrayList);
            }
            listH = listB;
        }
        List list2 = listH;
        com.pantanal.fundation.internal.track.a.f.i().d(i).k(2);
        List<PantaSceneInfo> listConvertToPantaSceneList$default = convertToPantaSceneList$default(this, i, list2, null, 4, null);
        Oh oh = Oh.b;
        Entrance entranceFindByType = Entrance.Companion.findByType(i);
        int size2 = list2.size();
        int size3 = listConvertToPantaSceneList$default.size();
        StringBuilder sb2 = new StringBuilder("queryRecommendSceneList end,entrance = ");
        sb2.append(entranceFindByType);
        sb2.append(",supportMultiInstance = ");
        sb2.append(z);
        sb2.append(",originList size = ");
        ILog.DefaultImpls.i$default(oh, TAG, AbstractC0517rj.k(sb2, size2, size3, ",resultList size = "), false, null, false, 0, false, null, 252, null);
        return listConvertToPantaSceneList$default;
    }

    public final void registerSceneListObserver(int i, int i2, PantaSceneListObserver sceneListObserver) {
        Intrinsics.checkNotNullParameter(sceneListObserver, "sceneListObserver");
        Oh oh = Oh.b;
        Entrance.Companion companion = Entrance.Companion;
        ILog.DefaultImpls.i$default(oh, TAG, "registSceneListObserver begin,entrance=" + companion.findByType(i2), false, null, false, 0, false, null, 252, null);
        CopyOnWriteArraySet<PantaSceneListObserver> copyOnWriteArraySet = getEntranceToOuterCommonObservers().get(Integer.valueOf(i2));
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            getEntranceToOuterCommonObservers().put(Integer.valueOf(i2), copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(sceneListObserver);
        com.pantanal.fundation.internal.track.a.f.i().d(i2).l(copyOnWriteArraySet.size(), i, "register");
        if (getEntranceToStaticCommonObserver().containsKey(Integer.valueOf(i2))) {
            ILog.DefaultImpls.i$default(oh, TAG, "registerSceneListObserver,already register to staticSdk,entrance=" + companion.findByType(i2) + ",no more do it again.", false, null, false, 0, false, null, 252, null);
            queryAndNotify(i, i2, false);
        } else {
            registerSceneCommonObserverToStaticSdk(i2);
        }
        ILog.DefaultImpls.i$default(oh, TAG, "entrance=" + companion.findByType(i2) + " registerSceneListObserver done,total observer size = " + copyOnWriteArraySet.size(), false, null, false, 0, false, null, 252, null);
    }

    public final void registerSceneMultiInstanceObserver(int i, int i2, PantaSceneListObserver sceneMultiInstanceObserver) {
        Intrinsics.checkNotNullParameter(sceneMultiInstanceObserver, "sceneMultiInstanceObserver");
        Oh oh = Oh.b;
        Entrance.Companion companion = Entrance.Companion;
        ILog.DefaultImpls.i$default(oh, TAG, "registerSceneMultiInstanceObserver begin,entrance=" + companion.findByType(i2), false, null, false, 0, false, null, 252, null);
        CopyOnWriteArraySet<PantaSceneListObserver> copyOnWriteArraySet = getEntranceToOuterMultiInstanceObservers().get(Integer.valueOf(i2));
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            getEntranceToOuterMultiInstanceObservers().put(Integer.valueOf(i2), copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(sceneMultiInstanceObserver);
        com.pantanal.fundation.internal.track.a.f.i().d(i2).l(i, copyOnWriteArraySet.size(), "register_multi_instance");
        if (!getEntranceToStaticMultiInstanceObserver().containsKey(Integer.valueOf(i2))) {
            registSceneMultiInstanceObserverToStaticSdk(i2);
            return;
        }
        ILog.DefaultImpls.i$default(oh, TAG, "registerSceneMultiInstanceObserver,already register to staticSdk,entrance=" + companion.findByType(i2) + ",no more do it again.", false, null, false, 0, false, null, 252, null);
        queryAndNotify(i, i2, true);
        ILog.DefaultImpls.i$default(oh, TAG, "entrance=" + companion.findByType(i2) + " registerSceneMultiInstanceObserver done,total observer size = " + copyOnWriteArraySet.size(), false, null, false, 0, false, null, 252, null);
    }

    public final void unregisterAllSceneCommonObserver(int i, int i2) {
        ILog.DefaultImpls.i$default(Oh.b, TAG, "unregisterAllSceneListObserverOfCurEntrance begin,entrance = " + Entrance.Companion.findByType(i2), false, null, false, 0, false, null, 252, null);
        getEntranceToStaticCommonObserver().remove(Integer.valueOf(i2));
        CopyOnWriteArraySet<PantaSceneListObserver> copyOnWriteArraySet = getEntranceToOuterCommonObservers().get(Integer.valueOf(i2));
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.clear();
        }
        getEntranceToOuterCommonObservers().remove(Integer.valueOf(i2));
        com.pantanal.server.content.sdk.a.c.j();
        b.k(i2, false);
        com.pantanal.fundation.internal.track.a.f.i().d(i2).o(Integer.valueOf(getEntranceToOuterCommonObservers().size()), i, "unregister");
    }

    public final void unregisterAllSceneMultiInstanceObserver(int i, int i2) {
        ILog.DefaultImpls.i$default(Oh.b, TAG, "unregisterAllSceneMultiInstanceObserver begin,entrance = " + Entrance.Companion.findByType(i2), false, null, false, 0, false, null, 252, null);
        getEntranceToStaticMultiInstanceObserver().remove(Integer.valueOf(i2));
        CopyOnWriteArraySet<PantaSceneListObserver> copyOnWriteArraySet = getEntranceToOuterMultiInstanceObservers().get(Integer.valueOf(i2));
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.clear();
        }
        getEntranceToOuterMultiInstanceObservers().remove(Integer.valueOf(i2));
        com.pantanal.server.content.sdk.a.c.j();
        b.k(i2, true);
        com.pantanal.fundation.internal.track.a.f.i().d(i2).o(Integer.valueOf(getEntranceToOuterMultiInstanceObservers().size()), i, "unregister_multi_instance");
    }

    public final void unregisterSceneListObserver(int i, int i2, PantaSceneListObserver sceneListObserver) {
        Intrinsics.checkNotNullParameter(sceneListObserver, "sceneListObserver");
        CopyOnWriteArraySet<PantaSceneListObserver> copyOnWriteArraySet = getEntranceToOuterCommonObservers().get(Integer.valueOf(i2));
        Boolean boolValueOf = copyOnWriteArraySet != null ? Boolean.valueOf(copyOnWriteArraySet.remove(sceneListObserver)) : null;
        Oh oh = Oh.b;
        Entrance.Companion companion = Entrance.Companion;
        ILog.DefaultImpls.i$default(oh, TAG, "unregisterSceneListObserver begin,entrance= " + companion.findByType(i2) + ",remain observer count = " + (copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null) + ",removeResult = " + boolValueOf, false, null, false, 0, false, null, 252, null);
        if (copyOnWriteArraySet != null && !copyOnWriteArraySet.isEmpty()) {
            ILog.DefaultImpls.i$default(oh, TAG, "unregisterSceneListObserver do nothing,remain observer count = " + (copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null), false, null, false, 0, false, null, 252, null);
            return;
        }
        unregisterAllSceneCommonObserver(i, i2);
        ILog.DefaultImpls.i$default(oh, TAG, "unregisterSceneListObserver to static sdk,entrance= " + companion.findByType(i2) + ",total observer count = " + (copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null), false, null, false, 0, false, null, 252, null);
    }

    public final void unregisterSceneMultiInstanceObserver(int i, int i2, PantaSceneListObserver sceneListObserver) {
        Intrinsics.checkNotNullParameter(sceneListObserver, "sceneListObserver");
        CopyOnWriteArraySet<PantaSceneListObserver> copyOnWriteArraySet = getEntranceToOuterMultiInstanceObservers().get(Integer.valueOf(i2));
        Boolean boolValueOf = copyOnWriteArraySet != null ? Boolean.valueOf(copyOnWriteArraySet.remove(sceneListObserver)) : null;
        Oh oh = Oh.b;
        Entrance.Companion companion = Entrance.Companion;
        ILog.DefaultImpls.i$default(oh, TAG, "unregisterSceneMultiInstanceObserver begin,entrance= " + companion.findByType(i2) + ",remain observer count = " + (copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null) + ",removeResult = " + boolValueOf, false, null, false, 0, false, null, 252, null);
        if (copyOnWriteArraySet != null && !copyOnWriteArraySet.isEmpty()) {
            ILog.DefaultImpls.i$default(oh, TAG, "unregisterSceneMultiInstanceObserver do nothing,remain observer count = " + Integer.valueOf(copyOnWriteArraySet.size()), false, null, false, 0, false, null, 252, null);
            return;
        }
        unregisterAllSceneMultiInstanceObserver(i, i2);
        ILog.DefaultImpls.i$default(oh, TAG, "unregisterSceneMultiInstanceObserver to static sdk,entrance= " + companion.findByType(i2) + ",total observer count = " + (copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null), false, null, false, 0, false, null, 252, null);
        com.pantanal.fundation.internal.track.a.f.i().d(i2).o(copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null, i, "unregister_multi_instance");
    }
}
