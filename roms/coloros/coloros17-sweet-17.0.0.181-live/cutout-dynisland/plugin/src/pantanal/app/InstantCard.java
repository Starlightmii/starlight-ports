package pantanal.app;

import android.os.Bundle;
import android.view.View;
import com.oplus.systemui.plugins.r8.InterfaceC0204gc;
import com.oplus.systemui.plugins.r8.Mc;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes2.dex */
public interface InstantCard extends Card {

    public static final class DefaultImpls {
        public static Object getInnerCard(InstantCard instantCard) {
            return Card.DefaultImpls.getInnerCard(instantCard);
        }

        public static View getInnerCardView(InstantCard instantCard) {
            return null;
        }

        public static View getView(InstantCard instantCard) {
            return Card.DefaultImpls.getView(instantCard);
        }

        public static void onForceUpdate(InstantCard instantCard, ICardLifecycle.LifeCycleValue lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Card.DefaultImpls.onForceUpdate(instantCard, lifecycle);
        }

        public static void onRenderFailed(InstantCard instantCard) {
            Card.DefaultImpls.onRenderFailed(instantCard);
        }

        public static void onScrollState(InstantCard instantCard, int i) {
            Card.DefaultImpls.onScrollState(instantCard, i);
        }

        @RequiresVersionSdk(version = VersionSdk.SDK_1_2_54)
        public static void setAllowCardRefreshable(InstantCard instantCard, boolean z) {
            Card.DefaultImpls.setAllowCardRefreshable(instantCard, z);
        }

        public static void setUIDataInterceptor(InstantCard instantCard, UIDataInterceptor cb) {
            Intrinsics.checkNotNullParameter(cb, "cb");
            Card.DefaultImpls.setUIDataInterceptor(instantCard, cb);
        }
    }

    View getInnerCardView();

    void load(Bundle bundle, Mc mc, OnLoadCallback onLoadCallback);

    void notifyEngine(Bundle bundle, PantanalNotifyCallback pantanalNotifyCallback);

    void onLoadData();

    void registerCardMessageCallback(InterfaceC0204gc interfaceC0204gc);

    void replyMessage(int i, String str);

    void sendMessage(int i, String str);

    void setExtras(Map<String, ? extends Object> map);

    boolean supportLoadData();
}
