package sd;

import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.shelf.s;
import com.oplus.otaui.web.WebViewWrapper$LoadStatus;
import kd.k;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebView f13070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13071b;
    public String c;
    public c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f13072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f13073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f13074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WebViewWrapper$LoadStatus f13075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final db.d f13076i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f13077j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f13078k;

    public d() {
        this.f13073f = new Handler();
        this.f13074g = new s();
        this.f13075h = WebViewWrapper$LoadStatus.LOAD_SUCCESS;
        this.f13076i = new db.d(this, 25);
        this.f13077j = new b(this);
        this.f13078k = new k(this, 1);
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        l.h("WebViewWrapper", "loadUrl() string = " + str, null);
        if (this.f13071b == null) {
            this.f13071b = str;
        }
        if (this.f13075h == WebViewWrapper$LoadStatus.LOADING && TextUtils.equals(this.c, str)) {
            l.c("WebViewWrapper", "loadUrl() isLoading true, return.");
            return;
        }
        WebView webView = this.f13070a;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    public final void b() {
        if (this.f13070a == null) {
            return;
        }
        l.c("WebViewWrapper", "recycle()");
        this.f13070a.setWebChromeClient(null);
        this.f13070a.setWebViewClient(null);
        this.f13070a.stopLoading();
        this.f13070a.clearFormData();
        this.f13070a.clearMatches();
        this.f13070a.clearSslPreferences();
        this.f13070a.clearDisappearingChildren();
        this.f13070a.clearAnimation();
        Handler handler = this.f13073f;
        if (handler != null) {
            handler.removeCallbacks(this.f13076i);
        }
        this.f13070a.clearHistory();
        ViewParent parent = this.f13070a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f13070a);
        }
        this.f13070a.removeAllViews();
        this.f13070a.destroy();
        this.f13070a.freeMemory();
        this.f13072e = null;
        this.f13070a = null;
    }

    public d(com.oplus.otaui.web.js.d dVar) {
        this.f13073f = new Handler();
        this.f13074g = new s();
        this.f13075h = WebViewWrapper$LoadStatus.LOAD_SUCCESS;
        this.f13076i = new db.d(this, 25);
        b bVar = new b(this);
        this.f13077j = bVar;
        k kVar = new k(this, 1);
        this.f13078k = kVar;
        l.c("WebViewWrapper", "create()");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        WebView webView = new WebView(OTAApplication.f7930i);
        this.f13070a = webView;
        webView.setLayoutParams(layoutParams);
        this.f13070a.setBackgroundColor(0);
        WebSettings settings = this.f13070a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setTextZoom(100);
        settings.setDomStorageEnabled(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccess(false);
        this.f13070a.setWebChromeClient(bVar);
        this.f13070a.setWebViewClient(kVar);
        this.f13072e = dVar;
    }
}
