package pantanal.app;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface ICardLifecycle extends ILifecycle {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static void onForceUpdate(ICardLifecycle iCardLifecycle, LifeCycleValue lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        }

        public static void onScrollState(ICardLifecycle iCardLifecycle, int i) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public enum LifeCycleValue {
        Unknown,
        Subscribe,
        Create,
        Start,
        Resume,
        Pause,
        Stop,
        Destroy,
        Unsubscribe,
        HostChange
    }

    void onForceUpdate(LifeCycleValue lifeCycleValue);

    void onHostChange(String str);

    void onScrollState(int i);

    void onSubscribe();

    void onUnsubscribe();
}
