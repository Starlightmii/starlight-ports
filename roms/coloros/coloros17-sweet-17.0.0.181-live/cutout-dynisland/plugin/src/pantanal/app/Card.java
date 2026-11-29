package pantanal.app;

import android.view.View;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.CardCategory;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes.dex */
public interface Card extends IPantanalService, ICardLifecycle {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static Object getInnerCard(Card card) {
            return new Object();
        }

        public static View getView(Card card) {
            return IPantanalService.DefaultImpls.getView(card);
        }

        public static /* synthetic */ boolean onDragEnd$default(Card card, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDragEnd");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            return card.onDragEnd(z);
        }

        public static void onForceUpdate(Card card, ICardLifecycle.LifeCycleValue lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            ICardLifecycle.DefaultImpls.onForceUpdate(card, lifecycle);
        }

        public static void onRenderFailed(Card card) {
        }

        public static void onScrollState(Card card, int i) {
            ICardLifecycle.DefaultImpls.onScrollState(card, i);
        }

        @RequiresVersionSdk(version = VersionSdk.SDK_1_2_54)
        public static void setAllowCardRefreshable(Card card, boolean z) {
        }

        public static void setUIDataInterceptor(Card card, UIDataInterceptor cb) {
            Intrinsics.checkNotNullParameter(cb, "cb");
            IPantanalService.DefaultImpls.setUIDataInterceptor(card, cb);
        }
    }

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_48)
    void exitLongPressMode();

    CardCategory getCardType();

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_48)
    Object getCustomConfig(String str);

    Object getInnerCard();

    boolean onDragEnd(boolean z);

    void onDragStart();

    void onRenderFailed();

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_48)
    boolean performMenuItemClickAction(String str, Map<String, ? extends Object> map);

    void releaseView();

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_54)
    void setAllowCardRefreshable(boolean z);
}
