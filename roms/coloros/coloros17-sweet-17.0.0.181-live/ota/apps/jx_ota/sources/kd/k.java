package kd;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.oplus.otaui.activity.fragment.FragmentBusy;
import com.oplus.otaui.web.WebViewWrapper$LoadStatus;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10826b;

    public /* synthetic */ k(Object obj, int i9) {
        this.f10825a = i9;
        this.f10826b = obj;
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        switch (this.f10825a) {
            case 0:
                super.onPageCommitVisible(webView, str);
                FragmentBusy fragmentBusy = (FragmentBusy) this.f10826b;
                fragmentBusy.A = true;
                if (fragmentBusy.f8277y) {
                    fragmentBusy.q0();
                }
                break;
            default:
                super.onPageCommitVisible(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        switch (this.f10825a) {
            case 0:
                dc.a.p("onPageFinished link =", str, "FragmentBusy");
                FragmentBusy fragmentBusy = (FragmentBusy) this.f10826b;
                if (fragmentBusy.d) {
                    fragmentBusy.E.sendEmptyMessage(1);
                }
                super.onPageFinished(webView, str);
                break;
            default:
                super.onPageFinished(webView, str);
                StringBuilder sb2 = new StringBuilder("onPageFinished LoadError=");
                sd.d dVar = (sd.d) this.f10826b;
                WebViewWrapper$LoadStatus webViewWrapper$LoadStatus = dVar.f13075h;
                WebViewWrapper$LoadStatus webViewWrapper$LoadStatus2 = WebViewWrapper$LoadStatus.LOAD_ERROR;
                sb2.append(webViewWrapper$LoadStatus == webViewWrapper$LoadStatus2);
                sb2.append(", webUrl=");
                sb2.append(str);
                n8.l.c("WebViewWrapper", sb2.toString());
                sd.c cVar = dVar.d;
                if (cVar != null) {
                    if (dVar.f13075h == webViewWrapper$LoadStatus2) {
                        cVar.m();
                    } else {
                        cVar.i();
                    }
                }
                Handler handler = dVar.f13073f;
                if (handler != null) {
                    handler.removeCallbacks(dVar.f13076i);
                }
                dVar.f13075h = WebViewWrapper$LoadStatus.LOAD_SUCCESS;
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.f10825a) {
            case 0:
                super.onPageStarted(webView, str, bitmap);
                n8.l.c("FragmentBusy", "onPageStarted ");
                FragmentBusy fragmentBusy = (FragmentBusy) this.f10826b;
                fragmentBusy.A = false;
                fragmentBusy.E.removeMessages(1);
                fragmentBusy.E.sendEmptyMessageDelayed(1, 15000L);
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                n8.l.c("WebViewWrapper", "onPageStarted url=" + str);
                webView.resumeTimers();
                sd.d dVar = (sd.d) this.f10826b;
                Handler handler = dVar.f13073f;
                if (handler != null) {
                    handler.postDelayed(dVar.f13076i, 20000L);
                }
                dVar.f13075h = WebViewWrapper$LoadStatus.LOADING;
                dVar.c = str;
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i9, String str, String str2) {
        switch (this.f10825a) {
            case 0:
                dc.a.m(i9, "onReceivedError errorCode = ", "FragmentBusy");
                FragmentBusy fragmentBusy = (FragmentBusy) this.f10826b;
                fragmentBusy.d = true;
                if (webView != null) {
                    webView.setVisibility(8);
                }
                fragmentBusy.f8263b.D0();
                break;
            default:
                n8.l.c("WebViewWrapper", "onReceivedError:" + i9 + ", " + str);
                WebViewWrapper$LoadStatus webViewWrapper$LoadStatus = WebViewWrapper$LoadStatus.LOAD_ERROR;
                sd.d dVar = (sd.d) this.f10826b;
                dVar.f13075h = webViewWrapper$LoadStatus;
                sd.c cVar = dVar.d;
                if (cVar != null) {
                    cVar.m();
                }
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.f10825a) {
            case 1:
                sd.c cVar = ((sd.d) this.f10826b).d;
                if (cVar != null) {
                    cVar.h();
                }
                sslErrorHandler.cancel();
                break;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        switch (this.f10825a) {
            case 0:
                try {
                    str = URLDecoder.decode(str, "UTF-8");
                    break;
                } catch (UnsupportedEncodingException e3) {
                    e3.printStackTrace();
                }
                dc.a.p("shouldOverrideUrlLoading: url ", str, "FragmentBusy");
                FragmentBusy fragmentBusy = (FragmentBusy) this.f10826b;
                if (fragmentBusy.c.contains("?")) {
                    String str2 = fragmentBusy.c;
                    String strSubstring = str2.substring(str2.indexOf("?"));
                    if (!strSubstring.isEmpty() && str.contains(strSubstring)) {
                        n8.l.c("FragmentBusy", "redirected, do not jump to browser");
                        return false;
                    }
                }
                if (fragmentBusy.c.equals(str) || fragmentBusy.f8263b == null) {
                    return false;
                }
                fragmentBusy.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            default:
                n8.l.c("WebViewWrapper", "shouldOverrideUrlLoading():" + str);
                n8.l.c("WebViewWrapper", "handleOverrideUrlLoading() url = " + str);
                if (!TextUtils.isEmpty(str)) {
                    try {
                        if (str.startsWith("http:") || str.startsWith("https:")) {
                            webView.loadUrl(str);
                            break;
                        }
                        return true;
                    } catch (Exception unused) {
                    }
                }
                return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        switch (this.f10825a) {
            case 0:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                n8.l.c("FragmentBusy", "errorCode: " + webResourceError.getErrorCode() + " description: " + ((Object) webResourceError.getDescription()));
                StringBuilder sb2 = new StringBuilder("errorString: ");
                sb2.append(webResourceError);
                n8.l.c("FragmentBusy", sb2.toString());
                if (webResourceRequest.isForMainFrame()) {
                    ((FragmentBusy) this.f10826b).f8263b.D0();
                }
                break;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
        }
    }
}
