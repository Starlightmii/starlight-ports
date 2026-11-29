package jd;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.oplus.ota.R;
import com.oplus.otaui.activity.AgreementActivity;
import com.oplus.otaui.activity.BaseActivity;
import com.oplus.otaui.activity.DescriptionActivity;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10450a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f10451b = new aa.e(this, 10);
    public final /* synthetic */ BaseActivity c;

    public a(AgreementActivity agreementActivity) {
        this.c = agreementActivity;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        switch (this.f10450a) {
            case 0:
                dc.a.p("onPageFinished link = ", str, "AgreementActivity");
                AgreementActivity agreementActivity = (AgreementActivity) this.c;
                boolean z10 = agreementActivity.O;
                aa.e eVar = (aa.e) this.f10451b;
                if (z10) {
                    eVar.sendEmptyMessage(1);
                } else {
                    eVar.removeMessages(1);
                }
                super.onPageFinished(webView, str);
                agreementActivity.L.setVisibility(8);
                agreementActivity.J.setVisibility(0);
                agreementActivity.K.setVisibility(8);
                break;
            default:
                dc.a.p("onPageFinished link = ", str, "DescriptionActivity");
                boolean z11 = ((DescriptionActivity) this.c).T;
                aa.e eVar2 = (aa.e) this.f10451b;
                if (z11) {
                    eVar2.sendEmptyMessage(1);
                } else {
                    eVar2.removeMessages(1);
                }
                super.onPageFinished(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.f10450a) {
            case 0:
                super.onPageStarted(webView, str, bitmap);
                n8.l.c("AgreementActivity", "onPageStarted ");
                ((aa.e) this.f10451b).sendEmptyMessageDelayed(1, 15000L);
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                n8.l.c("DescriptionActivity", "onPageStarted ");
                ((aa.e) this.f10451b).sendEmptyMessageDelayed(1, 15000L);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        switch (this.f10450a) {
            case 0:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                n8.l.c("AgreementActivity", "errorCode: " + webResourceError.getErrorCode() + " description: " + ((Object) webResourceError.getDescription()));
                StringBuilder sb2 = new StringBuilder("errorString: ");
                sb2.append(webResourceError.toString());
                n8.l.c("AgreementActivity", sb2.toString());
                if (webResourceRequest.isForMainFrame()) {
                    ((AgreementActivity) this.c).O = true;
                }
                break;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                n8.l.c("DescriptionActivity", "errorCode: " + webResourceError.getErrorCode() + " description: " + ((Object) webResourceError.getDescription()));
                StringBuilder sb3 = new StringBuilder("errorString: ");
                sb3.append(webResourceError.toString());
                n8.l.c("DescriptionActivity", sb3.toString());
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.f10450a) {
            case 0:
                String string = webResourceRequest.getUrl().toString();
                if (!string.startsWith("alipays://")) {
                    return false;
                }
                AgreementActivity agreementActivity = (AgreementActivity) this.c;
                if (n8.g.T0(agreementActivity.G, "com.eg.android.AlipayGphone")) {
                    agreementActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
                } else {
                    Toast.makeText(agreementActivity.G, R.string.not_installed_alipay, 0).show();
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    public a(DescriptionActivity descriptionActivity) {
        this.c = descriptionActivity;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        switch (this.f10450a) {
            case 1:
                try {
                    str = URLDecoder.decode(str, "UTF-8");
                    break;
                } catch (UnsupportedEncodingException e3) {
                    e3.printStackTrace();
                }
                dc.a.p("shouldOverrideUrlLoading: url ", str, "DescriptionActivity");
                DescriptionActivity descriptionActivity = (DescriptionActivity) this.c;
                if (descriptionActivity.O.contains("?")) {
                    String str2 = descriptionActivity.O;
                    String strSubstring = str2.substring(str2.indexOf("?"));
                    if (!strSubstring.isEmpty() && str.contains(strSubstring)) {
                        n8.l.c("DescriptionActivity", "redirected, do not jump to browser");
                        return false;
                    }
                }
                if (descriptionActivity.O.equals(str)) {
                    return false;
                }
                descriptionActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i9, String str, String str2) {
        switch (this.f10450a) {
            case 1:
                dc.a.m(i9, "onReceivedError errorCode = ", "DescriptionActivity");
                ((DescriptionActivity) this.c).T = true;
                webView.setVisibility(8);
                break;
            default:
                super.onReceivedError(webView, i9, str, str2);
                break;
        }
    }
}
