package pantanal.app;

import android.content.Intent;
import android.view.View;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.CardCategory;

/* JADX INFO: loaded from: classes2.dex */
public interface ILaunchInterceptor {

    public static final class DefaultImpls {
        public static void onStartActivityV2(ILaunchInterceptor iLaunchInterceptor, View view, CardCategory cardCategory, String str, List<? extends Intent> intentList, Object obj, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(cardCategory, "cardCategory");
            Intrinsics.checkNotNullParameter(intentList, "intentList");
            ILog.DefaultImpls.i$default(Oh.b, "ILaunchInterceptor", "onStartActivityV2 default impl.", false, null, false, 0, false, null, 252, null);
        }
    }

    void onStartActivity(View view, CardCategory cardCategory, String str, List<? extends Intent> list);

    void onStartActivityV2(View view, CardCategory cardCategory, String str, List<? extends Intent> list, Object obj, Map<String, ? extends Object> map);
}
