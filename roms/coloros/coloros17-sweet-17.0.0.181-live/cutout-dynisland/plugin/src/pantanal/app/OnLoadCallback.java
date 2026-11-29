package pantanal.app;

import android.view.View;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface OnLoadCallback {

    public static final class DefaultImpls {
        public static void onCardViewCreated(OnLoadCallback onLoadCallback, Object innerCard, View view, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(innerCard, "innerCard");
            Intrinsics.checkNotNullParameter(view, "view");
            ILog.DefaultImpls.i$default(Oh.b, "OnLoadCallback", "onCardViewCreated default impl.", false, null, false, 0, false, null, 252, null);
        }

        public static void onError(OnLoadCallback onLoadCallback, int i, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            ILog.DefaultImpls.i$default(Oh.b, "OnLoadCallback", "onError default impl.", false, null, false, 0, false, null, 252, null);
        }

        public static void onFirstFrame(OnLoadCallback onLoadCallback, View view) {
            ILog.DefaultImpls.i$default(Oh.b, "OnLoadCallback", "onFirstFrame default impl.", false, null, false, 0, false, null, 252, null);
        }

        public static void onPreview(OnLoadCallback onLoadCallback, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ILog.DefaultImpls.i$default(Oh.b, "OnLoadCallback", "onPreview default impl.", false, null, false, 0, false, null, 252, null);
        }

        public static void onSuccess(OnLoadCallback onLoadCallback, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ILog.DefaultImpls.i$default(Oh.b, "OnLoadCallback", "onSuccess default impl.", false, null, false, 0, false, null, 252, null);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class EngineLoadCode {
        public static final int ERROR_DATA = 1008;
        public static final int ERROR_ENGINE_TYPE_UNSET = 1009;
        public static final int ERROR_FILE_NOT_FOUND = 1003;
        public static final int ERROR_INCOMPATIBLE = 1006;
        public static final int ERROR_INSPECTOR_UNREADY = 1007;
        public static final int ERROR_INSTALL_FAILED = 1004;
        public static final int ERROR_INSTANT_ENGINE_INIT = 1001;
        public static final int ERROR_INSTANT_GET_VIEW = 0;
        public static final int ERROR_INSTANT_RESULT_NULL = -102;
        public static final int ERROR_PAGE_NOT_FOUND = 1005;
        public static final int ERROR_SEEDLING_INIT_FAILED = 4096;
        public static final int ERROR_SEEDLING_LOAD_FAILED = 2048;
        public static final int ERROR_SMART_ENGINE_CODE_INFLATE = 2;
        public static final int ERROR_SMART_ENGINE_CODE_REFRESH = 3;
        public static final int ERROR_SMART_ENGINE_CODE_UNKNOWN_DATA = 4;
        public static final int ERROR_TIME_OUT = 1010;
        public static final int ERROR_UNKNOW = 1000;
        public static final int ERROR_URL = 1002;
        public static final EngineLoadCode INSTANCE = new EngineLoadCode();
        public static final int SEEDLING_CARD_CONFIG_ERROR = 2006;
        public static final int SEEDLING_HOST_USE_ERROR = 2003;
        public static final int SEEDLING_INTERRUPT_BY_ENTRANCE = 2007;
        public static final int SEEDLING_PLUGIN_FEATURE_NOT_SUPPORT = 1003;
        public static final int SEEDLING_PLUGIN_THROW_EXCE_ERROR = 1002;
        public static final int SEEDLING_PLUGIN_VERIFY_ERROR = 1001;
        public static final int SEEDLING_SERVICE_ID_ERROR = 2004;
        public static final int SEEDLING_TASK_IS_CANCELED = 2005;
        public static final int SEEDLING_UPK_COPY_ERROR = 2001;
        public static final int SEEDLING_UPK_LOAD_ERROR = 2002;
        public static final int SEEDLING_WAIT_CARD_DATA_TIME_OUT = 2008;
        public static final int SUCCESS_INSTANT_GET_VIEW = 200;
        public static final int SUCCUSS_SEEDLING_LOAD_FINISHED = 1024;

        private EngineLoadCode() {
        }
    }

    void onCardViewCreated(Object obj, View view, Map<String, ? extends Object> map);

    void onError(int i, String str);

    void onFirstFrame(View view);

    void onPreview(View view);

    void onSuccess(View view);
}
