package pantanal.decision;

import android.content.Context;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0264ih;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0687xl;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0066bd;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.server.content.recommendlist.ListObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import pantanal.app.bean.Entrance;
import pantanal.decision.MultiInstanceDecisionAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceDecisionAdapter {
    public static final Companion Companion = new Companion(null);
    private static final long DELAY_TIME = 300000;
    public static final String TAG = "MultiInstanceDecisionAdapter";
    private BindClientHelper bindClientHelper;
    private final Context context;
    private final ConcurrentHashMap<Integer, ListObserver> entranceToInnerObserver;
    private final ConcurrentHashMap<Integer, CopyOnWriteArraySet<DecisionObserver>> entranceToOuterObserver;
    private final int entranceType;
    private final InterfaceC0206ge mRecommendList$delegate;
    private InterfaceC0066bd unbindJob;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public MultiInstanceDecisionAdapter(int i, Context context) {
        this.entranceType = i;
        this.context = context;
        this.entranceToOuterObserver = new ConcurrentHashMap<>();
        this.entranceToInnerObserver = new ConcurrentHashMap<>();
        this.mRecommendList$delegate = a.b(new Function0<CopyOnWriteArrayList<com.pantanal.server.content.recommendlist.ServiceInfo>>() { // from class: pantanal.decision.MultiInstanceDecisionAdapter$mRecommendList$2
            @Override // kotlin.jvm.functions.Function0
            public final CopyOnWriteArrayList<com.pantanal.server.content.recommendlist.ServiceInfo> invoke() {
                return new CopyOnWriteArrayList<>();
            }
        });
    }

    private final void addObserver(ConcurrentHashMap<Integer, CopyOnWriteArraySet<DecisionObserver>> concurrentHashMap, int i, DecisionObserver decisionObserver) {
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = concurrentHashMap.get(Integer.valueOf(i));
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            concurrentHashMap.put(Integer.valueOf(i), copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(decisionObserver);
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.g(i, copyOnWriteArraySet.size(), "addObserver, entranceType = ", ", observer count:"), false, null, false, 0, false, null, 252, null);
    }

    private final String getEntranceName() {
        return Entrance.Companion.findByType(this.entranceType).toString();
    }

    private final CopyOnWriteArrayList<com.pantanal.server.content.recommendlist.ServiceInfo> getMRecommendList() {
        return (CopyOnWriteArrayList) this.mRecommendList$delegate.getValue();
    }

    private final void notifyObserversByEntranceType(List<com.pantanal.server.content.recommendlist.ServiceInfo> list) throws JSONException {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(list);
        String entranceName = getEntranceName();
        ILog.DefaultImpls.v$default(Oh.b, TAG, com.heytap.log.a.B("notifyObserversByEntranceType begin, entranceType:", entranceName), false, null, false, 0, false, null, 252, null);
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = this.entranceToOuterObserver.get(Integer.valueOf(this.entranceType));
        JSONObject jSONObject = new JSONObject();
        final List<com.pantanal.server.content.recommendlist.ServiceInfo> listFilterStaticServiceList = DecisionHelper.filterStaticServiceList(this.entranceType, copyOnWriteArrayList, copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null, jSONObject);
        ArrayList arrayList = new ArrayList();
        if (jSONObject.length() > 0) {
            arrayList.add(arrayList.toString());
        }
        InterfaceC0206ge interfaceC0206geB = a.b(new Function0<List<? extends ServiceInfo>>() { // from class: pantanal.decision.MultiInstanceDecisionAdapter$notifyObserversByEntranceType$newListToEntrance$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List<? extends ServiceInfo> invoke() {
                List<com.pantanal.server.content.recommendlist.ServiceInfo> list2 = listFilterStaticServiceList;
                MultiInstanceDecisionAdapter multiInstanceDecisionAdapter = this;
                ArrayList arrayList2 = new ArrayList(I6.W(list2));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(DecisionHelper.toDecisionServiceInfo$default((com.pantanal.server.content.recommendlist.ServiceInfo) it.next(), multiInstanceDecisionAdapter.entranceType, (Function2) null, 2, (Object) null));
                }
                return arrayList2;
            }
        });
        if (copyOnWriteArraySet != null) {
            Iterator<T> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                ((DecisionObserver) it.next()).onListChanged(notifyObserversByEntranceType$lambda$3(interfaceC0206geB));
            }
            C0687xl.n(com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType), arrayList, copyOnWriteArraySet.size(), 1);
            int i = 0;
            for (Object obj : notifyObserversByEntranceType$lambda$3(interfaceC0206geB)) {
                int i2 = i + 1;
                if (i < 0) {
                    H6.V();
                    throw null;
                }
                int size = notifyObserversByEntranceType$lambda$3(interfaceC0206geB).size();
                StringBuilder sbL = com.heytap.log.a.l(i, "notifyObserversByEntranceType entranceType:", entranceName, ", finally to entrance serviceInfo, index:", ", totalSize:");
                sbL.append(size);
                sbL.append(", info:");
                sbL.append((ServiceInfo) obj);
                ILog.DefaultImpls.i$default(Oh.b, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
                i = i2;
            }
        }
        Oh oh = Oh.b;
        int size2 = copyOnWriteArraySet != null ? copyOnWriteArraySet.size() : 0;
        int size3 = notifyObserversByEntranceType$lambda$3(interfaceC0206geB).size();
        StringBuilder sbL2 = com.heytap.log.a.l(size2, "notifyObserversByEntranceType done, entranceType:", entranceName, ",total observer count = ", ", total service size = ");
        sbL2.append(size3);
        ILog.DefaultImpls.i$default(oh, TAG, sbL2.toString(), false, null, false, 0, false, null, 252, null);
    }

    private static final List<ServiceInfo> notifyObserversByEntranceType$lambda$3(InterfaceC0206ge interfaceC0206ge) {
        return (List) interfaceC0206ge.getValue();
    }

    private final void notifyToObservers(List<com.pantanal.server.content.recommendlist.ServiceInfo> list) throws JSONException {
        updateRecommendList(list);
        notifyObserversByEntranceType(list);
    }

    private final void queryAndNotify(int i) throws JSONException {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, com.heytap.log.a.B("queryAndNotify,begin entrance = ", getEntranceName()), false, null, false, 0, false, null, 252, null);
        com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType).k(1);
        List<com.pantanal.server.content.recommendlist.ServiceInfo> listQueryMultiInstanceRecListToStaticSdk = queryMultiInstanceRecListToStaticSdk(i);
        if (listQueryMultiInstanceRecListToStaticSdk.isEmpty()) {
            ILog.DefaultImpls.w$default(oh, TAG, "queryAndNotify, list from ums is empty!", false, null, false, 0, false, null, 252, null);
        } else {
            ILog.DefaultImpls.i$default(oh, TAG, com.heytap.log.a.e(listQueryMultiInstanceRecListToStaticSdk.size(), "queryAndNotify, received data from ums,size = ", ",begin notify observers!"), true, null, false, 0, false, null, 248, null);
        }
        notifyToObservers(listQueryMultiInstanceRecListToStaticSdk);
    }

    private final List<com.pantanal.server.content.recommendlist.ServiceInfo> queryMultiInstanceRecListToStaticSdk(int i) {
        List<com.pantanal.server.content.recommendlist.ServiceInfo> listA = com.pantanal.server.content.sdk.a.c.j().a(AbstractC0594uc.w(Integer.valueOf(this.entranceType)), i, true);
        com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType).k(2);
        Oh oh = Oh.b;
        int size = listA.size();
        int i2 = this.entranceType;
        StringBuilder sbN = com.heytap.log.a.n("queryMultiInstanceRecListToStaticSdk from static sdk end,recomdType = ", i, size, ",list size = ", ",entranceType=");
        sbN.append(i2);
        ILog.DefaultImpls.i$default(oh, TAG, sbN.toString(), true, null, false, 0, false, null, 248, null);
        return listA;
    }

    private final void registerMultiInstanceObserverToStaticSdk(int i) {
        final String entranceName = getEntranceName();
        com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType).h(11);
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, AbstractC0517rj.g(i, this.entranceType, "registerMultiInstanceObserverToStaticSdk, recomdType = ", ",entrance = "), true, null, false, 0, false, null, 248, null);
        final boolean zB = AbstractC0264ih.b(this.context);
        if (zB && this.bindClientHelper == null) {
            this.bindClientHelper = new BindClientHelper(this.context);
        }
        ListObserver listObserver = new ListObserver() { // from class: com.oplus.systemui.plugins.r8.Gg
            @Override // com.pantanal.server.content.recommendlist.ListObserver
            public final void onListChanged(List list, UTraceContext uTraceContext) {
                MultiInstanceDecisionAdapter.registerMultiInstanceObserverToStaticSdk$lambda$2(entranceName, this, zB, "registerMultiInstanceObserverToStaticSdk", list, uTraceContext);
            }
        };
        com.pantanal.server.content.sdk.a.c.j().d(this.entranceType, i, true, listObserver);
        this.entranceToInnerObserver.put(Integer.valueOf(this.entranceType), listObserver);
        ILog.DefaultImpls.i$default(oh, TAG, "registerMultiInstanceObserverToStaticSdk done,entrance=" + entranceName, false, null, false, 0, false, null, 252, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerMultiInstanceObserverToStaticSdk$lambda$2(String entrance, MultiInstanceDecisionAdapter this$0, boolean z, String methodName, List newList, UTraceContext uTraceContext) {
        String initData;
        Intrinsics.checkNotNullParameter(entrance, "$entrance");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(methodName, "$methodName");
        Intrinsics.checkNotNullParameter(newList, "newList");
        List<com.pantanal.server.content.recommendlist.ServiceInfo> simplifyServiceList = DecisionHelper.getSimplifyServiceList(newList);
        Oh oh = Oh.b;
        com.pantanal.server.content.recommendlist.ServiceInfo serviceInfo = (com.pantanal.server.content.recommendlist.ServiceInfo) L6.c0(newList);
        ILog.DefaultImpls.i$default(oh, TAG, "onListChanged, initData size = " + ((serviceInfo == null || (initData = serviceInfo.getInitData()) == null) ? null : Integer.valueOf(initData.length())) + " " + entrance + " receive new list from staic sdk,list size = " + simplifyServiceList, false, null, false, 0, false, null, 252, null);
        C0687xl c0687xlD = com.pantanal.fundation.internal.track.a.f.i().d(this$0.entranceType);
        if (c0687xlD.c.isEmpty()) {
            c0687xlD.i("ums_notity");
        }
        c0687xlD.h(31);
        try {
            this$0.notifyToObservers(newList);
            Unit unit = Unit.a;
        } catch (Throwable th) {
            b.a(th);
        }
        if (z) {
            BindClientHelper bindClientHelper = this$0.bindClientHelper;
            if (bindClientHelper != null) {
                bindClientHelper.setListSize(newList.size());
            }
            if (!newList.isEmpty()) {
                InterfaceC0066bd interfaceC0066bd = this$0.unbindJob;
                if (interfaceC0066bd != null) {
                    interfaceC0066bd.b(null);
                }
                this$0.unbindJob = null;
                Oh oh2 = Oh.b;
                BindClientHelper bindClientHelper2 = this$0.bindClientHelper;
                ILog.DefaultImpls.i$default(oh2, TAG, methodName + ", start bind ums client isBound=" + (bindClientHelper2 != null ? Boolean.valueOf(bindClientHelper2.isBound()) : null), false, null, false, 0, false, null, 252, null);
                BindClientHelper bindClientHelper3 = this$0.bindClientHelper;
                if (bindClientHelper3 != null && !bindClientHelper3.isBound()) {
                    com.pantanal.fundation.internal.utils.a.a(new x(12, this$0));
                }
            } else if (this$0.unbindJob == null) {
                this$0.unbindJob = kotlinx.coroutines.a.d(AbstractC0200g8.a(R8.c), null, new MultiInstanceDecisionAdapter$registerMultiInstanceObserverToStaticSdk$staticObserver$1$3(methodName, this$0, null), 3);
            }
        }
        if (newList.isEmpty()) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, "list from static sdk is empty!", false, null, false, 0, false, null, 252, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerMultiInstanceObserverToStaticSdk$lambda$2$lambda$1(MultiInstanceDecisionAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BindClientHelper bindClientHelper = this$0.bindClientHelper;
        if (bindClientHelper != null) {
            bindClientHelper.bindUmsClient(this$0.context);
        }
    }

    private final void unregisterEntranceTypeInStaticSdkObserver(int i, int i2) {
        com.pantanal.server.content.sdk.a.c.j().e(i, i2, true);
    }

    private final void updateRecommendList(List<com.pantanal.server.content.recommendlist.ServiceInfo> list) {
        getMRecommendList().clear();
        getMRecommendList().addAll(list);
    }

    public final List<ServiceInfo> getCacheMultiInstanceRecommendList() {
        List listFilterStaticServiceListByEntrance$default = DecisionHelper.filterStaticServiceListByEntrance$default(getMRecommendList(), this.entranceType, null, 4, null);
        ArrayList arrayList = new ArrayList(I6.W(listFilterStaticServiceListByEntrance$default));
        Iterator it = listFilterStaticServiceListByEntrance$default.iterator();
        while (it.hasNext()) {
            arrayList.add(DecisionHelper.toDecisionServiceInfo$default((com.pantanal.server.content.recommendlist.ServiceInfo) it.next(), this.entranceType, (Function2) null, 2, (Object) null));
        }
        return arrayList;
    }

    public final List<ServiceInfo> getCurMultiInstanceRecommendList(int i) {
        String entranceName = getEntranceName();
        ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.B("getCurMultiInstanceRecommendList begin, entrance = ", entranceName), false, null, false, 0, false, null, 252, null);
        List<com.pantanal.server.content.recommendlist.ServiceInfo> listQueryMultiInstanceRecListToStaticSdk = queryMultiInstanceRecListToStaticSdk(i);
        List listFilterStaticServiceListByEntrance$default = DecisionHelper.filterStaticServiceListByEntrance$default(listQueryMultiInstanceRecListToStaticSdk, this.entranceType, null, 4, null);
        ArrayList arrayList = new ArrayList(I6.W(listFilterStaticServiceListByEntrance$default));
        Iterator it = listFilterStaticServiceListByEntrance$default.iterator();
        while (it.hasNext()) {
            arrayList.add(DecisionHelper.toDecisionServiceInfo$default((com.pantanal.server.content.recommendlist.ServiceInfo) it.next(), this.entranceType, (Function2) null, 2, (Object) null));
        }
        Oh oh = Oh.b;
        int size = listQueryMultiInstanceRecListToStaticSdk.size();
        int size2 = arrayList.size();
        StringBuilder sbL = com.heytap.log.a.l(size, "getCurMultiInstanceRecommendList end,entrance = ", entranceName, ",originList size = ", ",resultList size = ");
        sbL.append(size2);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        return arrayList;
    }

    public final void registerMultiInstanceDecisionListCallBack(DecisionObserver observer, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(observer, "observer");
        String entranceName = getEntranceName();
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, com.heytap.log.a.B("registerMultiInstanceDecisionListCallBack begin,entrance=", entranceName), false, null, false, 0, false, null, 252, null);
        addObserver(this.entranceToOuterObserver, this.entranceType, observer);
        com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType).l(this.entranceToOuterObserver.size(), i, "register_multi_instance");
        if (this.entranceToInnerObserver.containsKey(Integer.valueOf(this.entranceType))) {
            queryAndNotify(i);
            ILog.DefaultImpls.i$default(oh, TAG, com.heytap.log.a.C("registerMultiInstanceDecisionListCallBack,already register to staticSdk,entrance=", entranceName, ",no more do it again."), false, null, false, 0, false, null, 252, null);
        } else {
            registerMultiInstanceObserverToStaticSdk(i);
        }
        ILog.DefaultImpls.i$default(oh, TAG, com.heytap.log.a.B("registerMultiInstanceDecisionListCallBack done,entrance=", entranceName), false, null, false, 0, false, null, 252, null);
    }

    public final void unregisterAllMultiInstanceListCallback(int i) {
        if (!this.entranceToOuterObserver.containsKey(Integer.valueOf(this.entranceType))) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "unregisterAllMultiInstanceListCallback ,entrance= " + getEntranceName() + ",unregister entranceType = " + this.entranceType + " in StaticSdk、entranceToOuterObserver and entranceToInnerObserver", false, null, false, 0, false, null, 252, null);
            this.entranceToInnerObserver.remove(Integer.valueOf(this.entranceType));
            unregisterEntranceTypeInStaticSdkObserver(this.entranceType, i);
            return;
        }
        if (!this.entranceToInnerObserver.containsKey(Integer.valueOf(this.entranceType))) {
            this.entranceToOuterObserver.remove(Integer.valueOf(this.entranceType));
            ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.C("unregisterAllMultiInstanceListCallback ,entrance= ", getEntranceName(), ",not register"), false, null, false, 0, false, null, 252, null);
            return;
        }
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = this.entranceToOuterObserver.get(Integer.valueOf(this.entranceType));
        unregisterEntranceTypeInStaticSdkObserver(this.entranceType, i);
        this.entranceToInnerObserver.remove(Integer.valueOf(this.entranceType));
        this.entranceToOuterObserver.remove(Integer.valueOf(this.entranceType));
        com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType).o(0, i, "unregister_multi_instance");
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        int i2 = this.entranceType;
        Integer numValueOf = copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null;
        StringBuilder sbL = com.heytap.log.a.l(i2, "unregisterAllMultiInstanceListCallback entrance= ", entranceName, ",remove ", " observer size = ");
        sbL.append(numValueOf);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
    }

    public final void unregisterMultiInstanceListCallback(DecisionObserver observer, int i) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        CopyOnWriteArraySet<DecisionObserver> copyOnWriteArraySet = this.entranceToOuterObserver.get(Integer.valueOf(this.entranceType));
        Boolean boolValueOf = copyOnWriteArraySet != null ? Boolean.valueOf(copyOnWriteArraySet.remove(observer)) : null;
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "unregisterMultiInstanceListCallback begin,entrance= " + getEntranceName() + ",remain observer count = " + (copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null) + ",removeResult = " + boolValueOf, false, null, false, 0, false, null, 252, null);
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.isEmpty()) {
            unregisterEntranceTypeInStaticSdkObserver(this.entranceType, i);
            this.entranceToInnerObserver.remove(Integer.valueOf(this.entranceType));
            this.entranceToOuterObserver.remove(Integer.valueOf(this.entranceType));
            ILog.DefaultImpls.i$default(oh, TAG, "unregisterMultiInstanceListCallback to static sdk,entrance= " + getEntranceName() + ",total observer count = " + (copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null), false, null, false, 0, false, null, 252, null);
        } else {
            ILog.DefaultImpls.i$default(oh, TAG, AbstractC0517rj.h(copyOnWriteArraySet.size(), "unregisterMultiInstanceListCallback do nothing,remain observer count = "), false, null, false, 0, false, null, 252, null);
        }
        com.pantanal.fundation.internal.track.a.f.i().d(this.entranceType).o(copyOnWriteArraySet != null ? Integer.valueOf(copyOnWriteArraySet.size()) : null, i, "unregister_multi_instance");
    }

    public /* synthetic */ MultiInstanceDecisionAdapter(int i, Context context, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : context);
    }
}
