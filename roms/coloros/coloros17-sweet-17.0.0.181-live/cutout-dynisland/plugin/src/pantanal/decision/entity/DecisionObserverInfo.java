package pantanal.decision.entity;

import com.pantanal.server.content.recommendlist.ServiceInfo;
import kotlin.jvm.internal.Intrinsics;
import pantanal.decision.DecisionObserver;
import pantanal.decision.ObserverWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class DecisionObserverInfo {
    private final ObserverWrapper<ServiceInfo> obWrapper;
    private final DecisionObserver observer;

    public DecisionObserverInfo(DecisionObserver observer, ObserverWrapper<ServiceInfo> obWrapper) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(obWrapper, "obWrapper");
        this.observer = observer;
        this.obWrapper = obWrapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DecisionObserverInfo copy$default(DecisionObserverInfo decisionObserverInfo, DecisionObserver decisionObserver, ObserverWrapper observerWrapper, int i, Object obj) {
        if ((i & 1) != 0) {
            decisionObserver = decisionObserverInfo.observer;
        }
        if ((i & 2) != 0) {
            observerWrapper = decisionObserverInfo.obWrapper;
        }
        return decisionObserverInfo.copy(decisionObserver, observerWrapper);
    }

    public final DecisionObserver component1() {
        return this.observer;
    }

    public final ObserverWrapper<ServiceInfo> component2() {
        return this.obWrapper;
    }

    public final DecisionObserverInfo copy(DecisionObserver observer, ObserverWrapper<ServiceInfo> obWrapper) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(obWrapper, "obWrapper");
        return new DecisionObserverInfo(observer, obWrapper);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DecisionObserverInfo)) {
            return false;
        }
        DecisionObserverInfo decisionObserverInfo = (DecisionObserverInfo) obj;
        return Intrinsics.areEqual(this.observer, decisionObserverInfo.observer) && Intrinsics.areEqual(this.obWrapper, decisionObserverInfo.obWrapper);
    }

    public final ObserverWrapper<ServiceInfo> getObWrapper() {
        return this.obWrapper;
    }

    public final DecisionObserver getObserver() {
        return this.observer;
    }

    public int hashCode() {
        return this.obWrapper.hashCode() + (this.observer.hashCode() * 31);
    }

    public String toString() {
        return "DecisionObserverInfo(observer=" + this.observer + ", obWrapper=" + this.obWrapper + ")";
    }
}
