package pantanal.app;

import android.content.Intent;
import android.view.View;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.CardCategory;

/* JADX INFO: loaded from: classes.dex */
public interface ILaunchInterceptorV2 {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static boolean onStartActivityV2(ILaunchInterceptorV2 iLaunchInterceptorV2, View view, CardCategory cardCategory, String str, List<? extends Intent> intentList, Object obj, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(cardCategory, "cardCategory");
            Intrinsics.checkNotNullParameter(intentList, "intentList");
            ILog.DefaultImpls.i$default(Oh.b, "ILaunchInterceptorV2", "onStartActivityV2 default impl.", false, null, false, 0, false, null, 252, null);
            return true;
        }
    }

    boolean onStartActivity(View view, CardCategory cardCategory, String str, List<? extends Intent> list, Object obj);

    boolean onStartActivityV2(View view, CardCategory cardCategory, String str, List<? extends Intent> list, Object obj, Map<String, ? extends Object> map);
}
