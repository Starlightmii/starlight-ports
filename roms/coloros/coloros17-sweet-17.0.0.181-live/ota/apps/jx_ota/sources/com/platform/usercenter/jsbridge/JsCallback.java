package com.platform.usercenter.jsbridge;

import android.text.TextUtils;
import android.webkit.WebView;
import androidx.view.e;
import com.heytap.mcssdk.mode.CommandMessage;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JsCallback {
    private static final String CALLBACK_JS_FORMAT = "javascript:RainbowBridge.onComplete(%s,%s);";
    private String mPort;
    private WeakReference<WebView> mWebViewWeakRef;

    public static class JsCallbackException extends Exception {
        public JsCallbackException(String str) {
            super(str);
        }
    }

    private JsCallback(WebView webView, String str) {
        this.mWebViewWeakRef = new WeakReference<>(webView);
        this.mPort = str;
    }

    public static void invokeJsCallback(JsCallback jsCallback, boolean z10, JSONObject jSONObject, String str) {
        if (jsCallback == null) {
            return;
        }
        try {
            jsCallback.call(z10, jSONObject, str);
        } catch (JsCallbackException e3) {
            UCLogUtil.e(e3);
        }
    }

    public static JsCallback newInstance(WebView webView, String str) {
        return new JsCallback(webView, str);
    }

    public void call(boolean z10, JSONObject jSONObject, String str) throws JsCallbackException {
        WebView webView = this.mWebViewWeakRef.get();
        if (webView == null) {
            throw new JsCallbackException("The WebView related to the JsCallback has been recycled!");
        }
        sendJSCallback(z10, jSONObject, str, webView);
    }

    public void sendJSCallback(boolean z10, JSONObject jSONObject, String str, final WebView webView) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(CommandMessage.CODE, !z10 ? 1 : 0);
            if (TextUtils.isEmpty(str)) {
                jSONObject3.put("msg", "");
            } else {
                jSONObject3.put("msg", str);
            }
            jSONObject2.put(ClientDataEntity.COL_STATUS, jSONObject3);
            if (jSONObject != null) {
                jSONObject2.put(ClientDataEntity.COL_DATA, jSONObject);
            }
        } catch (JSONException e3) {
            UCLogUtil.e(e3);
        }
        Locale locale = Locale.US;
        final String strM = e.m("javascript:RainbowBridge.onComplete(", this.mPort, ",", jSONObject2.toString(), ");");
        if (AsyncTaskExecutor.isMainThread()) {
            webView.evaluateJavascript(strM, null);
        } else {
            AsyncTaskExecutor.runOnMainThread(new Runnable() { // from class: com.platform.usercenter.jsbridge.JsCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    webView.evaluateJavascript(strM, null);
                }
            });
        }
    }
}
