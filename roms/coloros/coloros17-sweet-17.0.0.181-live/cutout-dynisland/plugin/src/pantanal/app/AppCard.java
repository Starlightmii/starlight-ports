package pantanal.app;

import android.os.Bundle;
import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes2.dex */
public interface AppCard extends Card {

    public static final class DefaultImpls {
        public static Object getInnerCard(AppCard appCard) {
            return Card.DefaultImpls.getInnerCard(appCard);
        }

        public static View getView(AppCard appCard) {
            return Card.DefaultImpls.getView(appCard);
        }

        public static void onForceUpdate(AppCard appCard, ICardLifecycle.LifeCycleValue lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Card.DefaultImpls.onForceUpdate(appCard, lifecycle);
        }

        public static void onRenderFailed(AppCard appCard) {
            Card.DefaultImpls.onRenderFailed(appCard);
        }

        public static void onScrollState(AppCard appCard, int i) {
            Card.DefaultImpls.onScrollState(appCard, i);
        }

        @RequiresVersionSdk(version = VersionSdk.SDK_1_2_54)
        public static void setAllowCardRefreshable(AppCard appCard, boolean z) {
            Card.DefaultImpls.setAllowCardRefreshable(appCard, z);
        }

        public static void setUIDataInterceptor(AppCard appCard, UIDataInterceptor cb) {
            Intrinsics.checkNotNullParameter(cb, "cb");
            Card.DefaultImpls.setUIDataInterceptor(appCard, cb);
        }
    }

    List<Integer> getSupportedMorphSizeList();

    void onSizeChange(View view, Bundle bundle);

    void setClientAliveComponent(String str);
}
