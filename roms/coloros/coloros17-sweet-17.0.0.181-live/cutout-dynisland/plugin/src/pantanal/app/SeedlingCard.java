package pantanal.app;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.oplus.seedling.sdk.callback.ParseDataByEngineCallback;
import com.oplus.seedling.sdk.seedling.IViewStatusListener;
import com.oplus.seedling.sdk.seedling.SeedlingCardEngineType;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes.dex */
public interface SeedlingCard extends Card {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static Object getInnerCard(SeedlingCard seedlingCard) {
            return Card.DefaultImpls.getInnerCard(seedlingCard);
        }

        public static View getView(SeedlingCard seedlingCard) {
            return Card.DefaultImpls.getView(seedlingCard);
        }

        public static void onForceUpdate(SeedlingCard seedlingCard, ICardLifecycle.LifeCycleValue lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Card.DefaultImpls.onForceUpdate(seedlingCard, lifecycle);
        }

        public static void onRenderFailed(SeedlingCard seedlingCard) {
            Card.DefaultImpls.onRenderFailed(seedlingCard);
        }

        public static void onScrollState(SeedlingCard seedlingCard, int i) {
            Card.DefaultImpls.onScrollState(seedlingCard, i);
        }

        @RequiresVersionSdk(version = VersionSdk.SDK_1_2_54)
        public static void setAllowCardRefreshable(SeedlingCard seedlingCard, boolean z) {
            Card.DefaultImpls.setAllowCardRefreshable(seedlingCard, z);
        }

        public static void setUIDataInterceptor(SeedlingCard seedlingCard, UIDataInterceptor cb) {
            Intrinsics.checkNotNullParameter(cb, "cb");
            Card.DefaultImpls.setUIDataInterceptor(seedlingCard, cb);
        }
    }

    SeedlingCardEngineType getCardEngineType();

    String getCodeContext();

    String getCurrentPageId();

    String getServiceId();

    long getTimestamp();

    String getUpkVersion();

    View getViewBySize(int i);

    List<View> getViewListBySize(int i);

    Object getViewProperty(View view, String str);

    Bitmap getViewScreenShot();

    void notifyCanStartAnimation(View view, boolean z);

    void notifyLiteReload();

    void notifySizeChange(int i, int i2);

    void onTrimMemory(int i);

    void parseDataByEngine(String str, ParseDataByEngineCallback parseDataByEngineCallback);

    boolean performCardClickAction(Map<String, ? extends Object> map);

    void setAODStatus(boolean z);

    void setDynamicConfiguration(View view, Bundle bundle);

    void setMaxHeight(int i);

    void setMaxHeight(View view, int i);

    void setMaxWidth(int i);

    void setMaxWidth(View view, int i);

    void setScreenLocked(boolean z);

    void setSecondaryScreenCapsuleDarkMode(boolean z, boolean z2, int i);

    void setViewStatusListener(View view, IViewStatusListener iViewStatusListener);

    void setWidgetColor(int i, boolean z);
}
