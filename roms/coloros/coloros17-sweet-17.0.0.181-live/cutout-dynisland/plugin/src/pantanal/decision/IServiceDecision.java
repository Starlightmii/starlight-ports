package pantanal.decision;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IServiceDecision {

    public static final class DefaultImpls {
        public static /* synthetic */ List getCurMultiInstanceRecommendList$default(IServiceDecision iServiceDecision, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCurMultiInstanceRecommendList");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            return iServiceDecision.getCurMultiInstanceRecommendList(i);
        }

        public static /* synthetic */ List getCurrentRecommendList$default(IServiceDecision iServiceDecision, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCurrentRecommendList");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            return iServiceDecision.getCurrentRecommendList(i);
        }

        public static /* synthetic */ List queryRecommendSceneList$default(IServiceDecision iServiceDecision, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryRecommendSceneList");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            return iServiceDecision.queryRecommendSceneList(i);
        }

        public static /* synthetic */ List queryRecommendSceneMultiInstanceist$default(IServiceDecision iServiceDecision, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryRecommendSceneMultiInstanceist");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            return iServiceDecision.queryRecommendSceneMultiInstanceist(i);
        }

        public static /* synthetic */ void registerDecisionListCallback$default(IServiceDecision iServiceDecision, DecisionObserver decisionObserver, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerDecisionListCallback");
            }
            if ((i2 & 2) != 0) {
                i = 3;
            }
            iServiceDecision.registerDecisionListCallback(decisionObserver, i);
        }

        public static /* synthetic */ void registerDecisionSceneListCallback$default(IServiceDecision iServiceDecision, int i, PantaSceneListObserver pantaSceneListObserver, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerDecisionSceneListCallback");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            iServiceDecision.registerDecisionSceneListCallback(i, pantaSceneListObserver);
        }

        public static /* synthetic */ void registerMultiInstanceDecisionListCallBack$default(IServiceDecision iServiceDecision, DecisionObserver decisionObserver, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerMultiInstanceDecisionListCallBack");
            }
            if ((i2 & 2) != 0) {
                i = 3;
            }
            iServiceDecision.registerMultiInstanceDecisionListCallBack(decisionObserver, i);
        }

        public static /* synthetic */ void registerSceneMultiInstanceCallback$default(IServiceDecision iServiceDecision, int i, PantaSceneListObserver pantaSceneListObserver, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerSceneMultiInstanceCallback");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            iServiceDecision.registerSceneMultiInstanceCallback(i, pantaSceneListObserver);
        }

        public static /* synthetic */ void unregisterAllDecisionListCallback$default(IServiceDecision iServiceDecision, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterAllDecisionListCallback");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            iServiceDecision.unregisterAllDecisionListCallback(i);
        }

        public static /* synthetic */ void unregisterAllMultiInstanceListCallback$default(IServiceDecision iServiceDecision, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterAllMultiInstanceListCallback");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            iServiceDecision.unregisterAllMultiInstanceListCallback(i);
        }

        public static /* synthetic */ void unregisterAllSceneListCallback$default(IServiceDecision iServiceDecision, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterAllSceneListCallback");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            iServiceDecision.unregisterAllSceneListCallback(i);
        }

        public static /* synthetic */ void unregisterAllSceneMultiInstanceCallback$default(IServiceDecision iServiceDecision, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterAllSceneMultiInstanceCallback");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            iServiceDecision.unregisterAllSceneMultiInstanceCallback(i);
        }

        public static /* synthetic */ void unregisterDecisionListCallback$default(IServiceDecision iServiceDecision, DecisionObserver decisionObserver, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterDecisionListCallback");
            }
            if ((i2 & 2) != 0) {
                i = 3;
            }
            iServiceDecision.unregisterDecisionListCallback(decisionObserver, i);
        }

        public static /* synthetic */ void unregisterDecisionSceneListCallback$default(IServiceDecision iServiceDecision, int i, PantaSceneListObserver pantaSceneListObserver, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterDecisionSceneListCallback");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            iServiceDecision.unregisterDecisionSceneListCallback(i, pantaSceneListObserver);
        }

        public static /* synthetic */ void unregisterMultiInstanceListCallback$default(IServiceDecision iServiceDecision, DecisionObserver decisionObserver, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterMultiInstanceListCallback");
            }
            if ((i2 & 2) != 0) {
                i = 3;
            }
            iServiceDecision.unregisterMultiInstanceListCallback(decisionObserver, i);
        }

        public static /* synthetic */ void unregisterSceneMultiInstanceCallback$default(IServiceDecision iServiceDecision, int i, PantaSceneListObserver pantaSceneListObserver, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterSceneMultiInstanceCallback");
            }
            if ((i2 & 1) != 0) {
                i = 3;
            }
            iServiceDecision.unregisterSceneMultiInstanceCallback(i, pantaSceneListObserver);
        }
    }

    boolean disableSubDomain(String str);

    List<ServiceInfo> getCacheMultiInstanceRecommendList();

    List<ServiceInfo> getCacheRecommendList();

    List<ServiceInfo> getCurMultiInstanceRecommendList(int i);

    List<ServiceInfo> getCurrentRecommendList(int i);

    long getCurrentServiceDecisionVersion();

    List<ServiceInfo> getDecisionAllData();

    List<PantaSceneInfo> queryRecommendSceneList(int i);

    List<PantaSceneInfo> queryRecommendSceneMultiInstanceist(int i);

    SeedlingServiceInfo queryServiceInfo(String str);

    void registerDecisionListCallback(DecisionObserver decisionObserver, int i);

    void registerDecisionSceneListCallback(int i, PantaSceneListObserver pantaSceneListObserver);

    void registerMultiInstanceDecisionListCallBack(DecisionObserver decisionObserver, int i);

    void registerSceneMultiInstanceCallback(int i, PantaSceneListObserver pantaSceneListObserver);

    void reportStatistics(StatisticsBean statisticsBean);

    void reportStatisticsList(List<StatisticsBean> list);

    void unregisterAllDecisionListCallback(int i);

    void unregisterAllMultiInstanceListCallback(int i);

    void unregisterAllSceneListCallback(int i);

    void unregisterAllSceneMultiInstanceCallback(int i);

    void unregisterDecisionListCallback(DecisionObserver decisionObserver, int i);

    void unregisterDecisionSceneListCallback(int i, PantaSceneListObserver pantaSceneListObserver);

    void unregisterMultiInstanceListCallback(DecisionObserver decisionObserver, int i);

    void unregisterSceneMultiInstanceCallback(int i, PantaSceneListObserver pantaSceneListObserver);
}
