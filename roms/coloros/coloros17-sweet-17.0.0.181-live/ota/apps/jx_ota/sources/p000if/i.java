package p000if;

import android.webkit.JavascriptInterface;
import com.customer.feedback.sdk.FeedbackThirdWebManager;
import com.customer.feedback.sdk.util.LogUtil;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    @JavascriptInterface
    public final String invoke(String method) {
        j.g(method, "method");
        LogUtil.d("ThirdWebJsInterface", "invoke ->method:".concat(method));
        String strInvoke = FeedbackThirdWebManager.getInstance().invoke(method);
        j.f(strInvoke, "getInstance().invoke(method)");
        return strInvoke;
    }

    @JavascriptInterface
    public final String invokeWithParams(String method, String params) {
        j.g(method, "method");
        j.g(params, "params");
        LogUtil.d("ThirdWebJsInterface", "invokeWithParams ->method:" + method + ";params:" + params);
        String strInvokeWithParams = FeedbackThirdWebManager.getInstance().invokeWithParams(method, params);
        j.f(strInvokeWithParams, "getInstance().invokeWithParams(method, params)");
        return strInvokeWithParams;
    }
}
