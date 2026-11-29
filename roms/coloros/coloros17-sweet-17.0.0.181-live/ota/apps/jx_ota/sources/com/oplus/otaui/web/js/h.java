package com.oplus.otaui.web.js;

import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.SparseArray;
import android.view.WindowInsetsController;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.oplus.otaui.activity.AppointmentActivity;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppointmentActivity f8345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppointmentActivity f8346b;
    public final WebView c;
    public final SparseArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f8347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f8348f;

    public h(AppointmentActivity appointmentActivity, AppointmentActivity appointmentActivity2, WebView webView) {
        SparseArray sparseArray = new SparseArray();
        this.d = sparseArray;
        this.f8347e = Executors.newSingleThreadExecutor();
        this.f8348f = new Handler(Looper.getMainLooper());
        this.f8345a = appointmentActivity;
        this.f8346b = appointmentActivity2;
        this.c = webView;
        sparseArray.put(0, new g(this, 0));
        sparseArray.put(1, new g(this, 1));
    }

    public final void a(boolean z10) {
        String str = "if(window.onNativeResult) { window.onNativeResult(" + z10 + "); }";
        l.c("WebAppInterface", "Posting result to JS: ".concat(str));
        WebView webView = this.c;
        if (webView != null) {
            webView.evaluateJavascript(str, null);
        }
    }

    @JavascriptInterface
    public void enterTastePoster() {
        l.c("WebAppInterface", "enterTastePoster");
        AppointmentActivity appointmentActivity = this.f8345a;
        if (appointmentActivity == null) {
            l.c("WebAppInterface", "mContext is null");
            return;
        }
        String string = Settings.Global.getString(appointmentActivity.getContentResolver(), "tasteVersionName");
        String str = TextUtils.equals(string, n8.h.x()) ? "ota" : "sota";
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("version_type", str);
        arrayMap.put("version_name", n8.g.v0(string));
        arrayMap.put("page_type", "poster");
        dc.a.d(arrayMap, new StringBuilder("report enter recruit page: "), "DcsUtil", "2002").onCommon(appointmentActivity, "ota_report", "enter_recruit_page", arrayMap);
    }

    @JavascriptInterface
    public void receiveImageData(int i9, byte[] bArr, String str) {
        String str2;
        dc.a.r(androidx.view.e.r(i9, "type = ", ", receiveData length = "), bArr != null ? bArr.length : 0, "WebAppInterface");
        AppointmentActivity appointmentActivity = this.f8345a;
        if (appointmentActivity == null || this.f8346b == null || this.c == null) {
            l.c("WebAppInterface", "mContext or mActivity or mWebView is null");
            a(false);
            return;
        }
        if (bArr == null || bArr.length == 0) {
            l.c("WebAppInterface", "imageData is null or empty");
            a(false);
            return;
        }
        g gVar = (g) this.d.get(i9);
        if (gVar == null) {
            l.c("WebAppInterface", "No handler found for type: " + i9);
            a(false);
            return;
        }
        String string = Settings.Global.getString(appointmentActivity.getContentResolver(), "tasteVersionName");
        String strX = n8.h.x();
        if (TextUtils.isEmpty(string)) {
            str2 = "";
        } else {
            str2 = TextUtils.equals(string, strX) ? "ota" : "sota";
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("version_type", str2);
        arrayMap.put("version_name", n8.g.v0(string));
        arrayMap.put("rank", str);
        if (i9 == 0) {
            arrayMap.put("clicked_button", "237");
            arrayMap.put("button_type", "save_poster");
        } else if (i9 == 1) {
            arrayMap.put("clicked_button", "238");
            arrayMap.put("button_type", "share_poster");
        }
        this.f8347e.execute(new bf.b(this, gVar, bArr, arrayMap, 6));
    }

    @JavascriptInterface
    public void setStatusBarDarkFont() {
        AppointmentActivity appointmentActivity;
        WindowInsetsController insetsController;
        l.c("WebAppInterface", "setStatusBarDarkFont");
        AppointmentActivity appointmentActivity2 = this.f8345a;
        if (appointmentActivity2 == null || (appointmentActivity = this.f8346b) == null) {
            l.c("WebAppInterface", "mContext or mActivity is null");
            return;
        }
        appointmentActivity.f8205f0 = false;
        appointmentActivity.runOnUiThread(new e(this, 1));
        if (n8.g.W0(appointmentActivity2) || (insetsController = appointmentActivity.getWindow().getInsetsController()) == null) {
            return;
        }
        insetsController.setSystemBarsAppearance(8, 8);
    }

    @JavascriptInterface
    public void setStatusBarWhiteFont() {
        AppointmentActivity appointmentActivity;
        WindowInsetsController insetsController;
        l.c("WebAppInterface", "setStatusBarWhiteFont");
        AppointmentActivity appointmentActivity2 = this.f8345a;
        if (appointmentActivity2 == null || (appointmentActivity = this.f8346b) == null) {
            l.c("WebAppInterface", "mContext or mActivity is null");
            return;
        }
        appointmentActivity.f8205f0 = true;
        appointmentActivity.runOnUiThread(new e(this, 0));
        if (n8.g.W0(appointmentActivity2) || (insetsController = appointmentActivity.getWindow().getInsetsController()) == null) {
            return;
        }
        insetsController.setSystemBarsAppearance(0, 8);
    }
}
