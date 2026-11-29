package pantanal.decision;

import android.content.Context;
import android.util.SparseArray;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0185fl;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Vh;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes.dex */
public final class DecisionManager implements IServiceDecision {
    private static final String TAG = "DecisionManager";
    private final Context context;
    private final int entranceType;
    private final Map<String, Object> extrasInfo;
    private final boolean isFromSeedlingPlugin;
    private final boolean isSupportChildThread;
    private final InterfaceC0206ge multiInstanceDecisionAdapter$delegate;
    private final InterfaceC0206ge normalDecisionAdapter$delegate;
    private final InterfaceC0206ge sceneDecisionAdapter$delegate;
    public static final Companion Companion = new Companion(null);
    private static final SparseArray<IServiceDecision> mManagerInstances = new SparseArray<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ IServiceDecision getInstance$default(Companion companion, int i, Context context, boolean z, boolean z2, Map map, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                context = null;
            }
            return companion.getInstance(i, context, z, z2, map);
        }

        @JvmStatic
        public final IServiceDecision getInstance(int i, Context context, boolean z, boolean z2, Map<String, ? extends Object> extrasInfo) {
            Intrinsics.checkNotNullParameter(extrasInfo, "extrasInfo");
            IServiceDecision iServiceDecision = (IServiceDecision) DecisionManager.mManagerInstances.get(i);
            if (iServiceDecision != null) {
                return iServiceDecision;
            }
            DecisionManager decisionManager = new DecisionManager(i, context, z, z2, extrasInfo, null);
            ILog.DefaultImpls.i$default(Oh.b, DecisionManager.TAG, AbstractC0517rj.h(i, "getInstance, new Instance entranceType: "), false, null, false, 0, false, null, 252, null);
            DecisionManager.mManagerInstances.set(i, decisionManager);
            return decisionManager;
        }

        private Companion() {
        }
    }

    public /* synthetic */ DecisionManager(int i, Context context, boolean z, boolean z2, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, context, z, z2, map);
    }

    private final String getEntranceName() {
        return Entrance.Companion.findByType(this.entranceType).toString();
    }

    @JvmStatic
    public static final IServiceDecision getInstance(int i, Context context, boolean z, boolean z2, Map<String, ? extends Object> map) {
        return Companion.getInstance(i, context, z, z2, map);
    }

    private final MultiInstanceDecisionAdapter getMultiInstanceDecisionAdapter() {
        return (MultiInstanceDecisionAdapter) this.multiInstanceDecisionAdapter$delegate.getValue();
    }

    private final NormalDecisionAdapter getNormalDecisionAdapter() {
        return (NormalDecisionAdapter) this.normalDecisionAdapter$delegate.getValue();
    }

    private final SceneDecisionAdapter getSceneDecisionAdapter() {
        return (SceneDecisionAdapter) this.sceneDecisionAdapter$delegate.getValue();
    }

    @Override // pantanal.decision.IServiceDecision
    public boolean disableSubDomain(String subDomain) {
        boolean zDisableSubDomain;
        Object objA;
        Intrinsics.checkNotNullParameter(subDomain, "subDomain");
        Intrinsics.checkNotNullParameter(subDomain, "subDomain");
        ILog.DefaultImpls.e$default(Oh.b, "SeedlingServiceHelper", a.B("disableSubDomain = ", subDomain), false, null, false, 0, false, null, 252, null);
        boolean z = false;
        try {
            com.pantanal.server.content.sdk.a.c.j();
            Intrinsics.checkNotNullParameter(subDomain, "subDomain");
            zDisableSubDomain = C0185fl.a.disableSubDomain(subDomain);
            try {
                objA = Unit.a;
            } catch (Throwable th) {
                th = th;
                objA = b.a(th);
            }
        } catch (Throwable th2) {
            th = th2;
            zDisableSubDomain = false;
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "SeedlingServiceHelper", a.B("disableSubDomain error, msg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        } else {
            z = zDisableSubDomain;
        }
        Oh oh = Oh.b;
        StringBuilder sbL = a.l(this.entranceType, "disableSubDomain subDomain:", subDomain, ", entranceType:", ", result:");
        sbL.append(z);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        return z;
    }

    @Override // pantanal.decision.IServiceDecision
    public List<ServiceInfo> getCacheMultiInstanceRecommendList() {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, a.C("entrance = ", getEntranceName(), " begin to getCacheMultiInstanceRecommendList"), false, null, false, 0, false, null, 252, null);
        List<ServiceInfo> cacheMultiInstanceRecommendList = getMultiInstanceDecisionAdapter().getCacheMultiInstanceRecommendList();
        ILog.DefaultImpls.i$default(oh, TAG, "entrance = " + getEntranceName() + " getCacheMultiInstanceRecommendList,final list size = " + cacheMultiInstanceRecommendList.size(), false, null, false, 0, false, null, 252, null);
        int i = 0;
        for (Object obj : cacheMultiInstanceRecommendList) {
            int i2 = i + 1;
            if (i < 0) {
                H6.V();
                throw null;
            }
            Oh oh2 = Oh.b;
            StringBuilder sbL = a.l(cacheMultiInstanceRecommendList.size(), "entrance = ", getEntranceName(), " getCacheMultiInstanceRecommendList,final list size = ", ",idx=");
            sbL.append(i);
            sbL.append(" info:");
            sbL.append((ServiceInfo) obj);
            ILog.DefaultImpls.i$default(oh2, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
            i = i2;
        }
        return cacheMultiInstanceRecommendList;
    }

    @Override // pantanal.decision.IServiceDecision
    public List<ServiceInfo> getCacheRecommendList() {
        ILog.DefaultImpls.i$default(Oh.b, TAG, a.C("entrance = ", getEntranceName(), " begin to getCacheRecommendList"), false, null, false, 0, false, null, 252, null);
        return getNormalDecisionAdapter().queryCacheRecommendList();
    }

    @Override // pantanal.decision.IServiceDecision
    public List<ServiceInfo> getCurMultiInstanceRecommendList(int i) {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "entrance = " + getEntranceName() + " begin to getCurMultiInstanceRecommendList,recmdType = " + i, false, null, false, 0, false, null, 252, null);
        List<ServiceInfo> curMultiInstanceRecommendList = getMultiInstanceDecisionAdapter().getCurMultiInstanceRecommendList(i);
        ILog.DefaultImpls.v$default(oh, TAG, "entrance = " + getEntranceName() + " getCurMultiInstanceRecommendList,final list size = " + curMultiInstanceRecommendList.size(), false, null, false, 0, false, null, 252, null);
        int i2 = 0;
        for (Object obj : curMultiInstanceRecommendList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                H6.V();
                throw null;
            }
            Oh oh2 = Oh.b;
            StringBuilder sbL = a.l(curMultiInstanceRecommendList.size(), "entrance = ", getEntranceName(), " getCurMultiInstanceRecommendList,final list size = ", ",idx=");
            sbL.append(i2);
            sbL.append(" info:");
            sbL.append((ServiceInfo) obj);
            ILog.DefaultImpls.i$default(oh2, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
            i2 = i3;
        }
        return curMultiInstanceRecommendList;
    }

    @Override // pantanal.decision.IServiceDecision
    public List<ServiceInfo> getCurrentRecommendList(int i) {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "entrance = " + getEntranceName() + " begin to getCurrentRecommendList,recmdType = " + i, false, null, false, 0, false, null, 252, null);
        List<ServiceInfo> listQueryCurRecommendList = getNormalDecisionAdapter().queryCurRecommendList(i);
        ILog.DefaultImpls.i$default(oh, TAG, "entrance = " + getEntranceName() + " getCurrentRecommendList,final list size = " + listQueryCurRecommendList.size(), false, null, false, 0, false, null, 252, null);
        int i2 = 0;
        for (Object obj : listQueryCurRecommendList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                H6.V();
                throw null;
            }
            Oh oh2 = Oh.b;
            StringBuilder sbL = a.l(listQueryCurRecommendList.size(), "entrance = ", getEntranceName(), " getCurrentRecommendList,final list size = ", ",idx=");
            sbL.append(i2);
            sbL.append(" info:");
            sbL.append((ServiceInfo) obj);
            ILog.DefaultImpls.i$default(oh2, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
            i2 = i3;
        }
        return listQueryCurRecommendList;
    }

    @Override // pantanal.decision.IServiceDecision
    public long getCurrentServiceDecisionVersion() {
        try {
            return Long.parseLong("10030180");
        } catch (Exception e) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.B("getCurrentServiceDecisionVersion error msg = ", e.getMessage()), false, null, false, 0, false, null, 252, null);
            return 0L;
        }
    }

    @Override // pantanal.decision.IServiceDecision
    public List<ServiceInfo> getDecisionAllData() {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, a.C("entrance = ", getEntranceName(), " begin to getDecisionAllData"), false, null, false, 0, false, null, 252, null);
        List<ServiceInfo> listQueryDecisionAllData = getNormalDecisionAdapter().queryDecisionAllData();
        ILog.DefaultImpls.i$default(oh, TAG, "entrance = " + getEntranceName() + " getDecisionAllData,final list size = " + listQueryDecisionAllData.size(), false, null, false, 0, false, null, 252, null);
        int i = 0;
        for (Object obj : listQueryDecisionAllData) {
            int i2 = i + 1;
            if (i < 0) {
                H6.V();
                throw null;
            }
            Oh oh2 = Oh.b;
            StringBuilder sbL = a.l(listQueryDecisionAllData.size(), "entrance = ", getEntranceName(), " getDecisionAllData,final list size = ", ",idx=");
            sbL.append(i);
            sbL.append(" info:");
            sbL.append((ServiceInfo) obj);
            ILog.DefaultImpls.i$default(oh2, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
            i = i2;
        }
        return listQueryDecisionAllData;
    }

    @Override // pantanal.decision.IServiceDecision
    public List<PantaSceneInfo> queryRecommendSceneList(int i) {
        return getSceneDecisionAdapter().queryRecommendSceneList(this.entranceType, i, false);
    }

    @Override // pantanal.decision.IServiceDecision
    public List<PantaSceneInfo> queryRecommendSceneMultiInstanceist(int i) {
        return getSceneDecisionAdapter().queryRecommendSceneList(this.entranceType, i, true);
    }

    @Override // pantanal.decision.IServiceDecision
    public SeedlingServiceInfo queryServiceInfo(String serviceId) {
        Object objA;
        SeedlingServiceInfo seedlingServiceInfoEmpty;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingServiceHelper", a.B("queryServiceInfo: serviceId = ", serviceId), false, null, false, 0, false, null, 252, null);
        SeedlingServiceInfo seedlingServiceInfo = null;
        try {
            com.pantanal.server.content.sdk.a.c.j();
            Intrinsics.checkNotNullParameter(serviceId, "serviceId");
            com.pantanal.server.content.domail.SeedlingServiceInfo seedlingServiceInfoQueryServiceInfo = C0185fl.a.queryServiceInfo(serviceId);
            seedlingServiceInfoEmpty = new SeedlingServiceInfo(seedlingServiceInfoQueryServiceInfo.getServiceId(), seedlingServiceInfoQueryServiceInfo.getName(), seedlingServiceInfoQueryServiceInfo.getSubDomain(), seedlingServiceInfoQueryServiceInfo.getSubDomainDesc(), seedlingServiceInfoQueryServiceInfo.getIcon());
            try {
                objA = Unit.a;
            } catch (Throwable th) {
                th = th;
                seedlingServiceInfo = seedlingServiceInfoEmpty;
                objA = b.a(th);
                seedlingServiceInfoEmpty = seedlingServiceInfo;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "SeedlingServiceHelper", a.B("queryServiceInfo error, msg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        if (seedlingServiceInfoEmpty == null) {
            seedlingServiceInfoEmpty = SeedlingServiceInfo.Companion.empty();
        }
        Oh oh = Oh.b;
        StringBuilder sbL = a.l(this.entranceType, "queryServiceInfo serviceId:", serviceId, ", entranceType:", ", seedlingServiceInfo:");
        sbL.append(seedlingServiceInfoEmpty);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        return seedlingServiceInfoEmpty;
    }

    @Override // pantanal.decision.IServiceDecision
    public void registerDecisionListCallback(DecisionObserver cb, int i) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to registerDecisionListCallback,recmdType = ", ",extras=");
        sbL.append(map);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getNormalDecisionAdapter().registerDecisionListCallback(cb, i);
    }

    @Override // pantanal.decision.IServiceDecision
    public void registerDecisionSceneListCallback(int i, PantaSceneListObserver sceneListObserver) {
        Intrinsics.checkNotNullParameter(sceneListObserver, "sceneListObserver");
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to registerDecisionSceneListCallback,recomdType = ", ",extras=");
        sbL.append(map);
        sbL.append("observer = ");
        sbL.append(sceneListObserver);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getSceneDecisionAdapter().registerSceneListObserver(i, this.entranceType, sceneListObserver);
    }

    @Override // pantanal.decision.IServiceDecision
    public void registerMultiInstanceDecisionListCallBack(DecisionObserver cb, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to registerMultiInstanceDecisionListCallBack,recomdType = ", ",extras= ");
        sbL.append(map);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getMultiInstanceDecisionAdapter().registerMultiInstanceDecisionListCallBack(cb, i);
    }

    @Override // pantanal.decision.IServiceDecision
    public void registerSceneMultiInstanceCallback(int i, PantaSceneListObserver sceneMultiInstanceObserver) {
        Intrinsics.checkNotNullParameter(sceneMultiInstanceObserver, "sceneMultiInstanceObserver");
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to registerSceneMultiInstanceCallback,recomdType = ", ",extras=");
        sbL.append(map);
        sbL.append("observer = ");
        sbL.append(sceneMultiInstanceObserver);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getSceneDecisionAdapter().registerSceneMultiInstanceObserver(i, this.entranceType, sceneMultiInstanceObserver);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // pantanal.decision.IServiceDecision
    public void reportStatistics(StatisticsBean statisticsBean) {
        Intrinsics.checkNotNullParameter(statisticsBean, "statisticsBean");
        ILog.DefaultImpls.i$default(Oh.b, TAG, "entrance = " + getEntranceName() + " begin to reportStatistics,statisticsBean = " + statisticsBean + " ", false, null, false, 0, false, null, 252, null);
        ((pantanal.decision.statistics.a) pantanal.decision.statistics.a.a.getValue()).c((long) this.entranceType, statisticsBean);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // pantanal.decision.IServiceDecision
    public void reportStatisticsList(List<StatisticsBean> statisticsList) {
        Intrinsics.checkNotNullParameter(statisticsList, "statisticsList");
        ILog.DefaultImpls.i$default(Oh.b, TAG, "entrance = " + getEntranceName() + " begin to reportStatistics,statisticsList = " + statisticsList, false, null, false, 0, false, null, 252, null);
        ((pantanal.decision.statistics.a) pantanal.decision.statistics.a.a.getValue()).b((long) this.entranceType, statisticsList);
    }

    @Override // pantanal.decision.IServiceDecision
    public void unregisterAllDecisionListCallback(int i) {
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to unregisterAllDecisionListCallback,recomdType = ", ",extras=");
        sbL.append(map);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getNormalDecisionAdapter().unregisterAllDecisionListCallback(i);
    }

    @Override // pantanal.decision.IServiceDecision
    public void unregisterAllMultiInstanceListCallback(int i) {
        ILog.DefaultImpls.i$default(Oh.b, TAG, "entrance = " + getEntranceName() + " begin to unregisterAllMultiInstanceListCallback,recomdType = " + i + " ", false, null, false, 0, false, null, 252, null);
        getMultiInstanceDecisionAdapter().unregisterAllMultiInstanceListCallback(i);
    }

    @Override // pantanal.decision.IServiceDecision
    public void unregisterAllSceneListCallback(int i) {
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to unregisterAllSceneListCallback,recomdType = ", ",extras = ");
        sbL.append(map);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getSceneDecisionAdapter().unregisterAllSceneCommonObserver(i, this.entranceType);
    }

    @Override // pantanal.decision.IServiceDecision
    public void unregisterAllSceneMultiInstanceCallback(int i) {
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to unregisterAllSceneMultiInstanceCallback,recomdType = ", ",extras=");
        sbL.append(map);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getSceneDecisionAdapter().unregisterAllSceneMultiInstanceObserver(i, this.entranceType);
    }

    @Override // pantanal.decision.IServiceDecision
    public void unregisterDecisionListCallback(DecisionObserver cb, int i) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to unregisterDecisionListCallback,recomdType = ", ",extras=");
        sbL.append(map);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getNormalDecisionAdapter().unregisterDecisionListCallback(cb, i);
    }

    @Override // pantanal.decision.IServiceDecision
    public void unregisterDecisionSceneListCallback(int i, PantaSceneListObserver sceneListObserver) {
        Intrinsics.checkNotNullParameter(sceneListObserver, "sceneListObserver");
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to unregisterDecisionSceneListCallback,recomdType = ", ",extras=");
        sbL.append(map);
        sbL.append("cb = ");
        sbL.append(sceneListObserver);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getSceneDecisionAdapter().unregisterSceneListObserver(i, this.entranceType, sceneListObserver);
    }

    @Override // pantanal.decision.IServiceDecision
    public void unregisterMultiInstanceListCallback(DecisionObserver cb, int i) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to unregisterMultiInstanceListCallback,recomdType = ", ",extras=");
        sbL.append(map);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getMultiInstanceDecisionAdapter().unregisterMultiInstanceListCallback(cb, i);
    }

    @Override // pantanal.decision.IServiceDecision
    public void unregisterSceneMultiInstanceCallback(int i, PantaSceneListObserver sceneMultiInstanceObserver) {
        Intrinsics.checkNotNullParameter(sceneMultiInstanceObserver, "sceneMultiInstanceObserver");
        Oh oh = Oh.b;
        String entranceName = getEntranceName();
        Map<String, Object> map = this.extrasInfo;
        StringBuilder sbL = a.l(i, "entrance = ", entranceName, " begin to unregisterSceneMultiInstanceCallback,recomdType = ", ",extras=");
        sbL.append(map);
        sbL.append("cb = ");
        sbL.append(sceneMultiInstanceObserver);
        ILog.DefaultImpls.i$default(oh, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        getSceneDecisionAdapter().unregisterSceneMultiInstanceObserver(i, this.entranceType, sceneMultiInstanceObserver);
    }

    private DecisionManager(int i, Context context, boolean z, boolean z2, Map<String, ? extends Object> map) {
        this.entranceType = i;
        this.context = context;
        this.isSupportChildThread = z;
        this.isFromSeedlingPlugin = z2;
        this.extrasInfo = map;
        if (z2) {
            Oh oh = Oh.b;
            Oh.h = "1.3.180";
            Oh.i = "98117b2";
            Oh.d.getLogConfig().resetLogMsgSuffix(Oh.a());
            Intrinsics.checkNotNullParameter("Panta_SDP", "tagPrefix");
            Oh.d.getLogConfig().resetLogTagPrefix("Panta_SDP");
            String logTagSecondaryPrefix = Entrance.Companion.findByType(i).getShortName() + "_P";
            Intrinsics.checkNotNullParameter(logTagSecondaryPrefix, "logTagSecondaryPrefix");
            Oh.d.getLogConfig().resetLogTagSecondaryPrefix(logTagSecondaryPrefix);
        }
        Oh oh2 = Oh.b;
        ILog.DefaultImpls.i$default(oh2, TAG, "DecisionManager init,isFromSeedlingPlugin =" + z2 + ".", false, null, false, 0, false, null, 252, null);
        Vh.d(DecisionManager.class);
        ILog.DefaultImpls.i$default(oh2, TAG, "DecisionManager init,extrasInfo =" + map, false, null, false, 0, false, null, 252, null);
        this.multiInstanceDecisionAdapter$delegate = kotlin.a.b(new Function0<MultiInstanceDecisionAdapter>() { // from class: pantanal.decision.DecisionManager$multiInstanceDecisionAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final MultiInstanceDecisionAdapter invoke() {
                return new MultiInstanceDecisionAdapter(this.this$0.entranceType, this.this$0.context);
            }
        });
        this.normalDecisionAdapter$delegate = kotlin.a.a(LazyThreadSafetyMode.b, new Function0<NormalDecisionAdapter>() { // from class: pantanal.decision.DecisionManager$normalDecisionAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final NormalDecisionAdapter invoke() {
                return new NormalDecisionAdapter(this.this$0.entranceType, this.this$0.isSupportChildThread);
            }
        });
        this.sceneDecisionAdapter$delegate = kotlin.a.b(new Function0<SceneDecisionAdapter>() { // from class: pantanal.decision.DecisionManager$sceneDecisionAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final SceneDecisionAdapter invoke() {
                return new SceneDecisionAdapter(this.this$0.context);
            }
        });
    }
}
