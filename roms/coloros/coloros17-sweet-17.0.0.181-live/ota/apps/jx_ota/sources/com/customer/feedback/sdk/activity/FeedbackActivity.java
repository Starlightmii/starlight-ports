package com.customer.feedback.sdk.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import androidx.annotation.Keep;
import androidx.view.b;
import com.customer.feedback.sdk.FeedbackThirdWebManager;
import com.customer.feedback.sdk.R;
import com.customer.feedback.sdk.model.RequestData;
import com.customer.feedback.sdk.provider.UrlProvider;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.customer.feedback.sdk.util.NetworkUtil;
import com.customer.feedback.sdk.widget.ContainerView;
import com.heytap.webview.extension.protocol.ThemeConst;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.platform.usercenter.network.header.HeaderConstant;
import e9.a;
import hg.k;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.net.ssl.HttpsURLConnection;
import jf.c;
import jf.d;
import jf.e;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;
import p000if.g;
import p000if.i;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FeedbackActivity extends Activity {
    public static final int BACK_BY_H5 = 114;
    private static final long DELAY_MILLIS = 100;
    private static final int GET_DONE = 1010;
    private static final String JS_ANDROID_FEEDBACK = "android_feedback";
    private static final String NATIVE_ERR_URL = "file:///android_asset/feedback_html/err.html";
    public static final int QUERY_QUE_NUM = 1011;
    private static final int REQUESTCODE_FILECHOOSER = 1;
    private static final int REQUESTCODE_SHOW_FILECHOOSER = 2;
    private static final int REQUESTCODE_SHOW_NOTICE_FILECHOOSER = 3;
    public static final int SHOW_NO_NETWORK = 112;
    private static final int SYSTEM_FOLDING_MODE_CLOSE = 0;
    private static final String SYSTEM_FOLDING_MODE_KEYS = "oplus_system_folding_mode";
    private static final int SYSTEM_FOLDING_MODE_OPEN = 1;
    public static final String TAG = "FeedbackActivity";
    public static final int TO_NOTICE_PAGE = 113;
    private static final int TYPE_REQUEST_IMAGE_BEHAVIOR = 2;
    private static final int TYPE_REQUEST_INTERNET_BEHAVIOR = 1;
    public static String sAppVersion = "1.0";
    public String FEEDBACK_URL;
    public String INDEX_URL;
    private int darkBgColor;
    private boolean isQueryNumber;
    private Context mApplicationContext;
    private String mCachedOnlineCustomerTitle;
    private FrameLayout mContainer;
    private ContainerView mContainerView;
    private String mFailingUrl;
    private ValueCallback<Uri[]> mFilePaths;
    private com.customer.feedback.sdk.feedbacka.feedbackc mImageAccessAgreeStatusListener;
    private boolean mIsNightMode;
    private int mLightColor;
    private com.customer.feedback.sdk.feedbacka.feedbackd mNetworkStatusListener;
    private ContainerView mNoticeContainerView;
    private ValueCallback<Uri[]> mNoticeFilePaths;
    private String mNoticeUrl;
    private OnBackInvokedCallback mOnBackInvokedCallback;
    private e mPrivacyBehaviorAgreeDialog;
    private boolean mRedirect;
    private e mSslErrorDialog;
    private String mTargetPage;
    private i mThirdWebJsInterface;
    private ValueCallback<Uri> mUploadMessage;
    private boolean mWebViewIsStarted;
    private WebView noticeWebView;
    private boolean openFeedbackRedirect;
    private Map<String, String> requestHeaderMap;
    private WebSettings webSettings;
    private WebView webView;
    private boolean onBackPressedAtShowWrong = false;
    private boolean whenDoWebviewGoback = false;
    private Handler handler = new feedbackq(this, 0);
    private boolean mGoneNoticePageDirect = false;
    private boolean isH5HomePage = true;
    private boolean mWaitForToken = false;
    private ContentObserver mFoldingScreenObserver = new feedbackh();
    private com.customer.feedback.sdk.feedbacka.feedbacke mOnTokenChangedListener = new feedbacki();
    private WebChromeClient mWebChromeClient = new feedbackk();
    private boolean loadFailedState = false;
    private WebViewClient mWebViewClient = new feedbackl();
    private boolean[] trigBooleanTag = new boolean[2];
    private boolean loadFailForNoNetwork = false;
    private final String CUSTOMER_CENTER_JS_NAME = ThemeConst.ObjectName.JS_INTERFACE_THEME;

    public class feedbacka implements c {
        public feedbacka() {
        }

        @Override // jf.c
        public final void feedbacka() {
            if (FeedbackActivity.this.mContainerView != null) {
                FeedbackActivity.this.mContainerView.feedbacka(1);
            }
            if (FeedbackActivity.this.mNetworkStatusListener != null) {
                FeedbackActivity.this.mNetworkStatusListener.returnNetworkStatus(false);
            }
            if (FeedbackActivity.this.mImageAccessAgreeStatusListener != null) {
                FeedbackActivity.this.mImageAccessAgreeStatusListener.feedbacka(false);
            }
            FeedbackActivity.this.finish();
            FeedbackActivity.this.mNetworkStatusListener = null;
            FeedbackActivity.this.mImageAccessAgreeStatusListener = null;
        }
    }

    public class feedbackb implements d {
        public feedbackb() {
        }

        @Override // jf.d
        public final void feedbacka() {
            SharedPreferences.Editor editorEdit;
            SharedPreferences.Editor editorPutBoolean;
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            SharedPreferences sharedPreferences = feedbackActivity != null ? feedbackActivity.getSharedPreferences("feedback_sp", 0) : null;
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("key_privacy_behavior_agree", true)) != null) {
                editorPutBoolean.apply();
            }
            if (FeedbackActivity.this.mNetworkStatusListener != null) {
                FeedbackActivity.this.mNetworkStatusListener.returnNetworkStatus(true);
            }
            if (FeedbackActivity.this.mImageAccessAgreeStatusListener != null) {
                FeedbackActivity.this.mImageAccessAgreeStatusListener.feedbacka(true);
            }
            FeedbackActivity.this.init();
            FeedbackActivity.this.mNetworkStatusListener = null;
            FeedbackActivity.this.mImageAccessAgreeStatusListener = null;
        }
    }

    public class feedbackc implements Runnable {
        public final /* synthetic */ Context feedbacka;
        public final /* synthetic */ Handler feedbackb;

        public feedbackc(Context context, Handler handler) {
            this.feedbacka = context;
            this.feedbackb = handler;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x0168  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r6v2 */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            HttpsURLConnection httpsURLConnection;
            Boolean boolValueOf;
            Context context = this.feedbacka;
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                LogUtil.d(FeedbackActivity.TAG, "request data=" + UrlProvider.getQuestionNumberUrl());
                String questionNumberUrl = UrlProvider.getQuestionNumberUrl();
                ?? r6 = 0;
                strM = null;
                String strM = null;
                try {
                    try {
                        httpsURLConnection = (HttpsURLConnection) new URL(questionNumberUrl).openConnection();
                        try {
                            httpsURLConnection.setConnectTimeout(30000);
                            httpsURLConnection.setReadTimeout(30000);
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.addRequestProperty("Content-type", HeaderConstant.HEAD_V_APPLICATION_JSON);
                            Map<String, String> header = HeaderInfoHelper.getHeader(applicationContext, true);
                            if (header != null) {
                                if (header.containsKey("FB-SLANGUAGE")) {
                                    String str = header.get("FB-SLANGUAGE");
                                    if (!TextUtils.isEmpty(str)) {
                                        header.put("FB-LANGUAGE", str);
                                        LogUtil.d("feedbacke.feedbacke", "replace language -> " + str);
                                    }
                                }
                                for (String str2 : header.keySet()) {
                                    if (!str2.equalsIgnoreCase("FB-IP")) {
                                        httpsURLConnection.addRequestProperty(str2, header.get(str2));
                                    }
                                }
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(RequestData.TYPE_OPEN_ID, header.get("FB-VAID"));
                                    jSONObject.put(RequestData.TYPE_BRAND, header.get("FB-BRAND"));
                                    jSONObject.put("model", header.get("FB-MODEL"));
                                    jSONObject.put(RequestData.TYPE_OS, HeaderInfoHelper.getVersion());
                                    g.a(jSONObject);
                                } catch (JSONException e3) {
                                    LogUtil.e("feedbacke.feedbacke", "recordHeaderData: " + e3.getMessage());
                                }
                            }
                            httpsURLConnection.connect();
                            strM = k.m(httpsURLConnection.getInputStream());
                            httpsURLConnection.disconnect();
                        } catch (Exception e10) {
                            e = e10;
                            LogUtil.e("feedbacke.feedbacke", "SendAndWaitResponse IOException:" + e);
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        r6 = questionNumberUrl;
                        if (r6 != 0) {
                            r6.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                    httpsURLConnection = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r6 != 0) {
                        r6.disconnect();
                    }
                    throw th;
                }
                LogUtil.d(FeedbackActivity.TAG, "result=" + strM);
                if (strM == null) {
                    boolValueOf = Boolean.FALSE;
                } else {
                    try {
                        boolValueOf = Boolean.valueOf(new JSONObject(strM).getBoolean(ClientDataEntity.COL_DATA));
                    } catch (JSONException e12) {
                        LogUtil.e("JsonParser", "exceptionInfo：" + e12);
                        boolValueOf = Boolean.FALSE;
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = FeedbackActivity.QUERY_QUE_NUM;
                messageObtain.obj = boolValueOf;
                Handler handler = this.feedbackb;
                if (handler != null) {
                    handler.sendMessage(messageObtain);
                }
            }
        }
    }

    public class feedbackd {
        public feedbackd() {
        }

        @JavascriptInterface
        public String isNight() {
            return FeedbackActivity.this.mIsNightMode + "";
        }
    }

    public class feedbacke implements View.OnClickListener {
        public feedbacke() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FeedbackActivity.this.mNoticeContainerView.feedbacka(0);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.setNavigationColor(feedbackActivity.mNoticeContainerView);
            String url = FeedbackActivity.this.noticeWebView.getUrl();
            if (TextUtils.isEmpty(url)) {
                return;
            }
            FeedbackActivity.this.noticeWebView.loadUrl(url);
        }
    }

    public class feedbackf extends WebViewClient {
        public feedbackf() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void feedbacka() {
            if (FeedbackActivity.this.mNoticeContainerView != null) {
                FeedbackActivity.this.mNoticeContainerView.feedbacka(1);
                FeedbackActivity.this.restoreOnlineCustomerTitleBarIfNeeded();
            }
        }

        @Override // android.webkit.WebViewClient
        public final void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
            super.doUpdateVisitedHistory(webView, str, z10);
            FeedbackActivity.this.updateOnBackInvoked();
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            FeedbackActivity.LogUtil("Notice onPageFinished,loadFailForNoNetwork=" + FeedbackActivity.this.loadFailForNoNetwork + ",progress=" + webView.getProgress());
            super.onPageFinished(webView, str);
            if (FeedbackActivity.this.loadFailForNoNetwork) {
                LogUtil.e(FeedbackActivity.TAG, "Notice onPageFinished, loadFailForNoNetwork is true");
                FeedbackActivity.this.mNoticeContainerView.feedbacka(2);
                FeedbackActivity feedbackActivity = FeedbackActivity.this;
                feedbackActivity.setNavigationColor(feedbackActivity.mNoticeContainerView);
                return;
            }
            if (webView.getProgress() == 100) {
                if (FeedbackActivity.this.mNoticeContainerView == null) {
                    LogUtil.e(FeedbackActivity.TAG, "Notice onPageFinished, mNoticeContainerView is null");
                } else {
                    FeedbackActivity.this.mNoticeContainerView.postDelayed(new b(this, 21), FeedbackActivity.DELAY_MILLIS);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            FeedbackActivity.LogUtil("Notice onPageStarted=" + str);
            super.onPageStarted(webView, str, bitmap);
            FeedbackActivity.this.loadFailForNoNetwork = false;
            Arrays.fill(FeedbackActivity.this.trigBooleanTag, false);
            FeedbackActivity.this.trigBooleanTag[0] = true;
            FeedbackActivity.this.mNoticeContainerView.feedbacka(0);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.setNavigationColor(feedbackActivity.mNoticeContainerView);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i9, String str, String str2) {
            FeedbackActivity.LogUtil("Notice onReceivedError,errorCode:" + i9 + " ;description:" + str + ";failingData=" + str2);
            FeedbackActivity.this.showErrorPage();
        }

        @Override // android.webkit.WebViewClient
        public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (FeedbackActivity.this.noticeWebView == null) {
                return false;
            }
            ((ViewGroup) FeedbackActivity.this.noticeWebView.getParent()).removeView(FeedbackActivity.this.noticeWebView);
            FeedbackActivity.this.noticeWebView.destroy();
            FeedbackActivity.this.noticeWebView = null;
            return true;
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            FeedbackActivity.LogUtil("Notice shouldOverrideUrlLoading=" + str);
            if (str.startsWith("http://") || str.startsWith("https://")) {
                return false;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (str.startsWith("fat://fb/main")) {
                    intent.setPackage(FeedbackActivity.this.getPackageName());
                } else {
                    intent.addFlags(268435456);
                }
                FeedbackActivity.this.startActivity(intent);
                return true;
            } catch (Exception e3) {
                LogUtil.e(FeedbackActivity.TAG, "shouldOverrideUrlLoading: " + e3.getMessage());
                return true;
            }
        }
    }

    public class feedbackg extends WebChromeClient {
        public feedbackg() {
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i9) {
        }

        @Override // android.webkit.WebChromeClient
        public final void onReceivedTitle(WebView webView, String str) {
            LogUtil.d(FeedbackActivity.TAG, "Notice onReceivedTitle: " + str);
            if (FeedbackActivity.this.loadFailForNoNetwork || !FeedbackActivity.this.isOnlineCustomer() || str.startsWith("http://") || str.startsWith("https://")) {
                return;
            }
            FeedbackActivity.this.mCachedOnlineCustomerTitle = str;
            FeedbackActivity.this.mNoticeContainerView.feedbackb(true);
            FeedbackActivity.this.mNoticeContainerView.setTitle(str);
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            LogUtil.d(FeedbackActivity.TAG, "Notice onShowFileChooser");
            FeedbackActivity.this.mNoticeFilePaths = valueCallback;
            String strL = a.l(FeedbackActivity.this.mApplicationContext);
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setPackage(strL);
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            Intent intentCreateChooser = Intent.createChooser(intent, "");
            try {
                LogUtil.d(FeedbackActivity.TAG, "onShowFileChooser ->noticeWebView DocPackageName:".concat(strL));
                FeedbackActivity.this.startActivityForResult(intentCreateChooser, 3);
                return true;
            } catch (SecurityException e3) {
                LogUtil.e(FeedbackActivity.TAG, "onShowFileChooser ->noticeWebView startActivity error:" + e3);
                return true;
            }
        }
    }

    public class feedbackh extends ContentObserver {
        public feedbackh() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            FeedbackActivity.this.setScreenOrientationByConfig();
        }
    }

    public class feedbacki implements com.customer.feedback.sdk.feedbacka.feedbacke {
        public feedbacki() {
        }

        @Override // com.customer.feedback.sdk.feedbacka.feedbacke
        public final void feedbacka(String str) {
            if (FeedbackActivity.this.mWaitForToken) {
                if (!TextUtils.isEmpty(str)) {
                    LogUtil.i(FeedbackActivity.TAG, "onTokenChanged goAhead");
                    FeedbackActivity.this.webView.evaluateJavascript("javascript:goAhead()", null);
                    FeedbackActivity.this.mWaitForToken = false;
                } else {
                    LogUtil.w(FeedbackActivity.TAG, "direct -> " + FeedbackActivity.this.mGoneNoticePageDirect);
                    if (FeedbackActivity.this.mGoneNoticePageDirect) {
                        FeedbackActivity.this.finish();
                    }
                }
            }
        }
    }

    public class feedbackj implements View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return true;
        }
    }

    public class feedbackk extends WebChromeClient {
        public feedbackk() {
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            FeedbackActivity.LogUtil(consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i9) {
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            LogUtil.d(FeedbackActivity.TAG, " onShowFileChooser");
            FeedbackActivity.this.mFilePaths = valueCallback;
            String strL = a.l(FeedbackActivity.this.mApplicationContext);
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setPackage(strL);
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("image/*");
            Intent intentCreateChooser = Intent.createChooser(intent, "");
            try {
                LogUtil.d(FeedbackActivity.TAG, "onShowFileChooser -> DocPackageName:".concat(strL));
                FeedbackActivity.this.startActivityForResult(intentCreateChooser, 2);
                return true;
            } catch (SecurityException e3) {
                LogUtil.e(FeedbackActivity.TAG, "onShowFileChooser -> startActivity error:" + e3);
                return true;
            }
        }
    }

    public class feedbackl extends WebViewClient {
        public feedbackl() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            FeedbackActivity.LogUtil("onPageFinished");
            super.onPageFinished(webView, str);
            if (!FeedbackActivity.this.loadFailedState && !FeedbackActivity.this.onBackPressedAtShowWrong) {
                if (FeedbackActivity.this.mWebViewIsStarted) {
                    FeedbackActivity.this.mWebViewIsStarted = false;
                }
            } else {
                FeedbackActivity.this.loadFailedState = false;
                if (FeedbackActivity.this.onBackPressedAtShowWrong) {
                    FeedbackActivity.this.mContainerView.feedbacka(1);
                    FeedbackActivity.this.onBackPressedAtShowWrong = false;
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            FeedbackActivity.LogUtil("onPageStarted url=" + str);
            webView.resumeTimers();
            FeedbackActivity.this.mWebViewIsStarted = true;
            if (!FeedbackActivity.this.whenDoWebviewGoback) {
                FeedbackActivity.this.mContainerView.feedbacka(0);
                FeedbackActivity feedbackActivity = FeedbackActivity.this;
                feedbackActivity.setNavigationColor(feedbackActivity.mContainerView);
            } else {
                FeedbackActivity.this.whenDoWebviewGoback = false;
                if (FeedbackActivity.this.onBackPressedAtShowWrong) {
                    FeedbackActivity.this.mContainerView.feedbacka(0);
                    FeedbackActivity feedbackActivity2 = FeedbackActivity.this;
                    feedbackActivity2.setNavigationColor(feedbackActivity2.mContainerView);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i9, String str, String str2) {
            FeedbackActivity.LogUtil("onReceivedError,errcode=" + i9 + " description=" + str);
            FeedbackActivity.this.mFailingUrl = str2;
            FeedbackActivity.this.loadFailedState = true;
            FeedbackActivity.this.handler.sendEmptyMessage(112);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            FeedbackActivity.this.mContainerView.feedbacka(2);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.setNavigationColor(feedbackActivity.mContainerView);
            FeedbackActivity.LogUtil("onReceivedSslError:" + sslError.toString());
            FeedbackActivity.this.loadFailedState = true;
            FeedbackActivity.this.sslReceivedErrorProcess(sslErrorHandler, false);
        }

        @Override // android.webkit.WebViewClient
        public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (FeedbackActivity.this.webView == null) {
                return false;
            }
            ((ViewGroup) FeedbackActivity.this.webView.getParent()).removeView(FeedbackActivity.this.webView);
            FeedbackActivity.this.webView.destroy();
            FeedbackActivity.this.webView = null;
            return true;
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            FeedbackActivity.LogUtil("shouldOverrideUrlLoading url=" + str);
            return false;
        }
    }

    public class feedbackm implements jf.b {
        public feedbackm() {
        }

        @Override // jf.b
        public final void feedbacka() {
            if (FeedbackActivity.this.mSslErrorDialog != null) {
                FeedbackActivity.this.mSslErrorDialog.dismiss();
            }
            FeedbackActivity.this.finish();
        }
    }

    public class feedbackn implements c {
        public feedbackn() {
        }

        @Override // jf.c
        public final void feedbacka() {
            FeedbackActivity.this.finish();
        }
    }

    public class feedbacko implements d {
        public feedbacko() {
        }

        @Override // jf.d
        public final void feedbacka() {
            FeedbackActivity.this.mContainerView.feedbacka(0);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.setNavigationColor(feedbackActivity.mContainerView);
            FeedbackActivity.this.getHandler().sendEmptyMessageDelayed(112, 1000L);
        }
    }

    public class feedbackp implements jf.b {
        public feedbackp() {
        }

        @Override // jf.b
        public final void feedbacka() {
            if (FeedbackActivity.this.mPrivacyBehaviorAgreeDialog != null) {
                FeedbackActivity.this.mPrivacyBehaviorAgreeDialog.dismiss();
            }
            FeedbackActivity.this.finish();
        }
    }

    public static class feedbackq extends Handler {
        public final WeakReference<FeedbackActivity> feedbacka;

        public /* synthetic */ feedbackq(FeedbackActivity feedbackActivity, int i9) {
            this(feedbackActivity);
        }

        public static /* synthetic */ void feedbacka(FeedbackActivity feedbackActivity, String str) {
            if (!"FALSE".equalsIgnoreCase(str)) {
                feedbackActivity.finish();
                return;
            }
            if (!feedbackActivity.mRedirect) {
                feedbackActivity.whenDoWebviewGoback = true;
            }
            if (feedbackActivity.getWebView() != null) {
                feedbackActivity.getWebView().evaluateJavascript("javascript:h5Route()", null);
            } else {
                LogUtil.e(FeedbackActivity.TAG, "onReceiveValue: webView is null!");
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            int i9 = message.what;
            WeakReference<FeedbackActivity> weakReference = this.feedbacka;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            FeedbackActivity feedbackActivity = this.feedbacka.get();
            if (i9 == 0) {
                if (feedbackActivity == null || feedbackActivity.getContainerView() == null) {
                    return;
                }
                feedbackActivity.getContainerView().feedbacka(0);
                feedbackActivity.setNavigationColor(feedbackActivity.getContainerView());
            }
            if (i9 == 1) {
                if (feedbackActivity == null || feedbackActivity.getContainerView() == null) {
                    return;
                }
                feedbackActivity.getContainerView().feedbacka(1);
                return;
            }
            if (i9 == 1010) {
                feedbackActivity.findView();
                feedbackActivity.setWebView();
                feedbackActivity.setBrightness();
                feedbackActivity.loadUrl();
                return;
            }
            if (i9 == 1011) {
                feedbackActivity.openFeedbackRedirect = !((Boolean) message.obj).booleanValue();
                feedbackActivity.isQueryNumber = true;
                feedbackActivity.sendMessage();
                FeedbackActivity.LogUtil("openFeedbackRedirect=" + feedbackActivity.openFeedbackRedirect);
                return;
            }
            switch (i9) {
                case 112:
                    feedbackActivity.showNoNetworkView(feedbackActivity.getString(R.string.no_network_connect_str));
                    break;
                case 113:
                    String str = (String) message.obj;
                    if (feedbackActivity.mNoticeContainerView == null) {
                        feedbackActivity.createNoticeWebView(str);
                        if (!TextUtils.isEmpty(str)) {
                            feedbackActivity.noticeWebView.loadUrl(str);
                            if (!TextUtils.isEmpty(com.customer.feedback.sdk.feedbacka.feedbacka()) && !str.startsWith(com.customer.feedback.sdk.feedbacka.feedbacka())) {
                                boolean zU = a.u();
                                WebView webView = feedbackActivity.noticeWebView;
                                if (webView != null && webView.getSettings() != null) {
                                    if (zU) {
                                        webView.getSettings().setAlgorithmicDarkeningAllowed(true);
                                    } else {
                                        webView.getSettings().setAlgorithmicDarkeningAllowed(false);
                                    }
                                }
                            }
                        }
                        if (feedbackActivity.isGoNoticePageDirect()) {
                            feedbackActivity.dismissContainerView();
                        }
                    }
                    break;
                case 114:
                    if (feedbackActivity.getWebView() != null) {
                        feedbackActivity.getWebView().evaluateJavascript("javascript:isHome()", new i3.b(feedbackActivity, 0));
                    }
                    break;
            }
        }

        public feedbackq(FeedbackActivity feedbackActivity) {
            this.feedbacka = new WeakReference<>(feedbackActivity);
        }
    }

    public static void LogUtil(String str) {
        LogUtil.d(TAG, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void backEvent() {
        LogUtil.d(TAG, "backEvent");
        if (this.mGoneNoticePageDirect) {
            finish();
        }
        if (noticeWebViewGoBack()) {
            return;
        }
        try {
            WebView webView = this.webView;
            String url = webView == null ? "" : webView.getUrl();
            if (!TextUtils.isEmpty(url) && !NATIVE_ERR_URL.equalsIgnoreCase(url) && url.startsWith(this.INDEX_URL)) {
                if (this.mContainerView.getCurrentShowViewType() == 2) {
                    this.onBackPressedAtShowWrong = true;
                }
                this.handler.sendEmptyMessage(114);
                return;
            }
            if (hasWindowFocus()) {
                super.onBackPressed();
            } else {
                finish();
            }
        } catch (Exception e3) {
            LogUtil.e(TAG, "exceptionInfo：" + e3);
            finish();
        }
    }

    private void cancelDialogs() {
        e eVar = this.mPrivacyBehaviorAgreeDialog;
        if (eVar != null) {
            eVar.cancel();
        }
        e eVar2 = this.mSslErrorDialog;
        if (eVar2 != null) {
            eVar2.cancel();
        }
    }

    private void changeDarkModel() {
        if (isOnlineCustomer()) {
            if (this.mIsNightMode) {
                this.noticeWebView.addJavascriptInterface(new feedbackd(), ThemeConst.ObjectName.JS_INTERFACE_THEME);
            } else {
                this.noticeWebView.removeJavascriptInterface(ThemeConst.ObjectName.JS_INTERFACE_THEME);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createNoticeWebView(String str) {
        if (this.noticeWebView != null) {
            destroyNoticeView();
        }
        this.mNoticeUrl = str;
        this.mCachedOnlineCustomerTitle = null;
        ContainerView containerView = new ContainerView(this);
        this.mNoticeContainerView = containerView;
        containerView.setOnApplyWindowInsetsListener(new p000if.b(this, containerView, true));
        WebView contentView = this.mNoticeContainerView.getContentView();
        this.noticeWebView = contentView;
        setWebSetting(contentView.getSettings());
        this.mThirdWebJsInterface = new i();
        this.noticeWebView.getSettings().setDomStorageEnabled(com.customer.feedback.sdk.feedbacka.feedbacky);
        this.noticeWebView.setOverScrollMode(2);
        changeDarkModel();
        this.noticeWebView.addJavascriptInterface(new p000if.e(this, this.mNoticeContainerView), JS_ANDROID_FEEDBACK);
        this.noticeWebView.addJavascriptInterface(this.mThirdWebJsInterface, FeedbackThirdWebManager.getInstance().getThirdWebInterfaceName());
        this.mNoticeContainerView.feedbackc(this.mIsNightMode);
        this.mNoticeContainerView.setBackClick(new i3.a(this, 0));
        this.mNoticeContainerView.setReloadListener(new feedbacke());
        this.noticeWebView.setWebViewClient(new feedbackf());
        this.noticeWebView.setWebChromeClient(new feedbackg());
        this.mContainer.addView(this.mNoticeContainerView, new FrameLayout.LayoutParams(-1, -1));
        updateOnBackInvoked();
    }

    private void destroyLeakReference() {
        this.webView = null;
        this.webSettings = null;
        this.mThirdWebJsInterface = null;
        this.mContainerView = null;
        this.mNetworkStatusListener = null;
    }

    private void destroyNoticeView() {
        WebView webView = this.noticeWebView;
        if (webView != null) {
            webView.clearFormData();
            this.noticeWebView.clearHistory();
            this.noticeWebView.clearFocus();
            this.noticeWebView.destroy();
            ContainerView containerView = this.mNoticeContainerView;
            if (containerView != null) {
                containerView.removeView(containerView.f4913feedbackh);
                this.mContainer.removeView(this.mNoticeContainerView);
            }
            this.noticeWebView = null;
            this.mNoticeContainerView = null;
            this.mNoticeUrl = null;
            this.mCachedOnlineCustomerTitle = null;
        }
        updateOnBackInvoked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void findView() {
        WebView webView = this.webView;
        if (webView == null) {
            return;
        }
        this.webSettings = webView.getSettings();
        this.requestHeaderMap = HeaderInfoHelper.getHeader(this.mApplicationContext);
    }

    private void getFAQNum() {
        this.INDEX_URL = UrlProvider.getIndexUrl();
        this.FEEDBACK_URL = UrlProvider.getFeedbackUrl();
        newThreadExec(getApplicationContext(), getHandler());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        this.mContainerView.setVisibility(0);
        this.mContainerView.feedbacka(0);
        setNavigationColor(this.mContainerView);
        if (!NetworkUtil.hasNetworkConnect(this.mApplicationContext)) {
            this.handler.sendEmptyMessageDelayed(112, 1000L);
        } else {
            initParam();
            getFAQNum();
        }
    }

    private void initParam() {
        String stringExtra;
        String stringExtra2;
        Intent intent = getIntent();
        String stringExtra3 = "";
        try {
            stringExtra = intent.getStringExtra("AppCode");
        } catch (Exception e3) {
            try {
                LogUtil.e("FbUtils", " getStringFromIntent error " + e3.getMessage());
                stringExtra = "";
            } catch (Exception e10) {
                e = e10;
                LogUtil.e(TAG, "exceptionInfo：" + e);
                stringExtra = stringExtra3;
                HeaderInfoHelper.setAppCode(stringExtra);
                LogUtil("initParam AppCode = " + stringExtra);
            }
        }
        try {
            this.mRedirect = a.q("redirect_to_feedback", intent);
            try {
                stringExtra2 = intent.getStringExtra("target_page");
            } catch (Exception e11) {
                LogUtil.e("FbUtils", " getStringFromIntent error " + e11.getMessage());
                stringExtra2 = "";
            }
            this.mTargetPage = stringExtra2;
            try {
                stringExtra3 = intent.getStringExtra("intent_app_version");
            } catch (Exception e12) {
                LogUtil.e("FbUtils", " getStringFromIntent error " + e12.getMessage());
            }
            sAppVersion = stringExtra3;
            if (getIntent().getData() != null) {
                String queryParameter = getIntent().getData().getQueryParameter("target");
                LogUtil.d(TAG, "targetPage -> " + queryParameter);
                if (RequestData.TYPE_FEEDBACK.equals(queryParameter)) {
                    this.mRedirect = true;
                    this.mTargetPage = UrlProvider.FEEDBACK_URL_IGNORE_ONLINE_SERVICE;
                }
            }
        } catch (Exception e13) {
            e = e13;
            stringExtra3 = stringExtra;
            LogUtil.e(TAG, "exceptionInfo：" + e);
            stringExtra = stringExtra3;
        }
        HeaderInfoHelper.setAppCode(stringExtra);
        LogUtil("initParam AppCode = " + stringExtra);
    }

    private boolean isKeyboardIsShowing() {
        int height = getWindow().getDecorView().getHeight();
        Rect rect = new Rect();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return (height * 2) / 3 > rect.bottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOnlineCustomer() {
        return (TextUtils.isEmpty(this.mNoticeUrl) || TextUtils.isEmpty(com.customer.feedback.sdk.feedbacka.feedbacka()) || !this.mNoticeUrl.startsWith(com.customer.feedback.sdk.feedbacka.feedbacka())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createNoticeWebView$2(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        if (NetworkUtil.hasNetworkConnect(this.mApplicationContext)) {
            this.loadFailedState = false;
            this.onBackPressedAtShowWrong = false;
        }
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadUrl() {
        LogUtil("mRedirect=" + this.mRedirect);
        if (a.q("fromNotification", getIntent())) {
            String questionListUrl = UrlProvider.getQuestionListUrl();
            WebView webView = this.webView;
            if (webView != null) {
                webView.loadUrl(questionListUrl, this.requestHeaderMap);
                return;
            }
            return;
        }
        if (!this.mRedirect) {
            WebView webView2 = this.webView;
            if (webView2 != null) {
                webView2.loadUrl(this.INDEX_URL, this.requestHeaderMap);
                return;
            }
            return;
        }
        if (this.webView != null) {
            String targetPageUrl = UrlProvider.getTargetPageUrl(this.mTargetPage);
            LogUtil.d(TAG, "redirect url -> " + targetPageUrl);
            this.webView.loadUrl(targetPageUrl, this.requestHeaderMap);
        }
    }

    private static void newThreadExec(Context context, Handler handler) {
        new Thread(new feedbackc(context, handler)).start();
    }

    private boolean noticeWebViewGoBack() {
        WebView webView = this.noticeWebView;
        if (webView == null) {
            return false;
        }
        if (webView.canGoBack()) {
            this.noticeWebView.goBack();
            return true;
        }
        destroyNoticeView();
        WebView webView2 = this.webView;
        if (webView2 == null) {
            return true;
        }
        webView2.evaluateJavascript("javascript:setGlobalLife('onResume')", null);
        return true;
    }

    private void requestPrivacyBehaviorAgreeDialog(int i9) {
        String string;
        SoftReference<com.customer.feedback.sdk.feedbacka.feedbackd> softReference = com.customer.feedback.sdk.feedbacka.feedbackb(this).feedbackb;
        this.mNetworkStatusListener = softReference != null ? softReference.get() : null;
        SoftReference<com.customer.feedback.sdk.feedbacka.feedbackc> softReference2 = com.customer.feedback.sdk.feedbacka.feedbackb(this).feedbackc;
        this.mImageAccessAgreeStatusListener = softReference2 != null ? softReference2.get() : null;
        if (this.mPrivacyBehaviorAgreeDialog == null) {
            int i10 = com.customer.feedback.sdk.feedbacka.feedbackq;
            if (i10 > 0) {
                try {
                    LogUtil.d("FbUtils", "Custom app name");
                    string = getString(i10);
                } catch (Resources.NotFoundException e3) {
                    LogUtil.e("FbUtils", "get App name from resId error: " + e3.getMessage());
                    PackageManager packageManager = getPackageManager();
                    try {
                        string = packageManager.getApplicationInfo(getPackageName(), 128).loadLabel(packageManager).toString();
                    } catch (Exception e10) {
                        LogUtil.e("FbUtils", "exceptionInfo：" + e10);
                        string = "";
                    }
                }
            } else {
                PackageManager packageManager2 = getPackageManager();
                string = packageManager2.getApplicationInfo(getPackageName(), 128).loadLabel(packageManager2).toString();
            }
            String string2 = getString(R.string.dialog_permission_internet_and_image, string);
            if (i9 == 1) {
                string2 = getString(R.string.dialog_permission_internet, string);
            } else if (i9 == 2) {
                string2 = getString(R.string.dialog_permission_image, string);
            }
            String string3 = getString(R.string.dialog_permission_title);
            String string4 = getString(R.string.dialog_confirm);
            String string5 = getString(R.string.color_runtime_sslverify_cancel);
            feedbackb feedbackbVar = new feedbackb();
            feedbacka feedbackaVar = new feedbacka();
            feedbackp feedbackpVar = new feedbackp();
            e eVar = new e(this);
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(string3)) {
                bundle.putString("TITLE", string3);
            }
            if (!TextUtils.isEmpty(string2)) {
                bundle.putString("MESSAGE", string2);
            }
            if (!TextUtils.isEmpty(string4)) {
                bundle.putString("POSITIVE", string4);
            }
            if (!TextUtils.isEmpty(string5)) {
                bundle.putString("NEGATIVE", string5);
            }
            eVar.f10539a = bundle;
            eVar.c = feedbackaVar;
            eVar.f10540b = feedbackbVar;
            eVar.d = feedbackpVar;
            this.mPrivacyBehaviorAgreeDialog = eVar;
        }
        this.mPrivacyBehaviorAgreeDialog.show();
        e eVar2 = this.mPrivacyBehaviorAgreeDialog;
        eVar2.getClass();
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        eVar2.b(this, (int) ((point.x / eVar2.getContext().getResources().getDisplayMetrics().density) + 0.5f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreOnlineCustomerTitleBarIfNeeded() {
        if (!isOnlineCustomer() || this.mNoticeContainerView == null || TextUtils.isEmpty(this.mCachedOnlineCustomerTitle)) {
            return;
        }
        this.mNoticeContainerView.feedbackb(true);
        this.mNoticeContainerView.setTitle(this.mCachedOnlineCustomerTitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessage() {
        if (this.isQueryNumber) {
            this.isQueryNumber = false;
            if (!this.mRedirect && this.openFeedbackRedirect) {
                this.mRedirect = true;
            }
            this.handler.sendEmptyMessage(1010);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness() {
        if (a.q("isOpen", getIntent())) {
            int intExtra = 100;
            try {
                intExtra = getIntent().getIntExtra("bright", 100);
            } catch (Exception e3) {
                LogUtil.e("FbUtils", " getIntFromIntent error " + e3.getMessage());
            }
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = intExtra / 255.0f;
            window.setAttributes(attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNavigationColor(ContainerView containerView) {
        int color;
        if (a.v(this) && Settings.System.getInt(getContentResolver(), "enable_launcher_taskbar", 0) != 1) {
            getWindow().setNavigationBarColor(0);
            return;
        }
        int currentShowViewType = containerView.getCurrentShowViewType();
        if (currentShowViewType == 0) {
            color = a.u() ? -16777216 : getResources().getColor(R.color.feedback_background_color);
            getWindow().setNavigationBarColor(color);
            containerView.setNavigationBarBackground(color);
        } else {
            if (currentShowViewType != 2) {
                LogUtil.i(TAG, "ignore");
                return;
            }
            color = a.u() ? -16777216 : -1;
            getWindow().setNavigationBarColor(color);
            containerView.setNavigationBarBackground(color);
        }
    }

    private void setWebSetting(WebSettings webSettings) {
        if (webSettings != null) {
            String version = HeaderInfoHelper.getVersion();
            CopyOnWriteArrayList copyOnWriteArrayList = com.customer.feedback.sdk.feedbacka.f4906feedbackf;
            String strU = dc.a.u("/FB-OS ", version, "/FB-SDK-VERSION 17.10.0");
            LogUtil("ua -> " + strU);
            webSettings.setUserAgentString(webSettings.getUserAgentString() + strU);
            webSettings.setJavaScriptEnabled(true);
            webSettings.setJavaScriptCanOpenWindowsAutomatically(true);
            webSettings.setSaveFormData(true);
            webSettings.setCacheMode(-1);
            webSettings.setAllowContentAccess(false);
            webSettings.setAllowFileAccess(false);
            webSettings.setDomStorageEnabled(true);
            webSettings.setAllowUniversalAccessFromFileURLs(false);
            webSettings.setAllowFileAccessFromFileURLs(false);
            webSettings.setTextSize(WebSettings.TextSize.NORMAL);
            webSettings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWebView() {
        setWebSetting(this.webSettings);
        WebView webView = this.webView;
        if (webView != null) {
            webView.setFocusableInTouchMode(true);
            this.webView.setFocusable(true);
            this.webView.requestFocus();
            this.webView.addJavascriptInterface(new p000if.e(this, this.mContainerView), JS_ANDROID_FEEDBACK);
            this.webView.setWebChromeClient(this.mWebChromeClient);
            this.webView.setWebViewClient(this.mWebViewClient);
            this.webView.setScrollBarStyle(0);
            this.webView.setForceDarkAllowed(false);
            this.webView.setOverScrollMode(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void showErrorPage() {
        if (!this.loadFailForNoNetwork) {
            this.loadFailForNoNetwork = true;
            this.mNoticeContainerView.feedbacka(2);
            setNavigationColor(this.mNoticeContainerView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNoNetworkView(String str) {
        LogUtil("showNoNetworkView");
        ContainerView containerView = this.mContainerView;
        if (containerView != null) {
            containerView.feedbacka(2);
            setNavigationColor(this.mContainerView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sslReceivedErrorProcess(SslErrorHandler sslErrorHandler, boolean z10) {
        if (this.mSslErrorDialog == null) {
            String string = getString(R.string.color_runtime_sslverify_title);
            String string2 = getString(R.string.color_runtime_sslverify_msg);
            String string3 = getString(R.string.color_runtime_sslverify_continue);
            String string4 = getString(R.string.color_runtime_sslverify_cancel);
            feedbacko feedbackoVar = new feedbacko();
            feedbackn feedbacknVar = new feedbackn();
            feedbackm feedbackmVar = new feedbackm();
            e eVar = new e(this);
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(string)) {
                bundle.putString("TITLE", string);
            }
            if (!TextUtils.isEmpty(string2)) {
                bundle.putString("MESSAGE", string2);
            }
            if (!TextUtils.isEmpty(string3)) {
                bundle.putString("POSITIVE", string3);
            }
            if (!TextUtils.isEmpty(string4)) {
                bundle.putString("NEGATIVE", string4);
            }
            eVar.f10539a = bundle;
            eVar.c = feedbacknVar;
            eVar.f10540b = feedbackoVar;
            eVar.d = feedbackmVar;
            this.mSslErrorDialog = eVar;
        }
        this.mSslErrorDialog.show();
        this.mSslErrorDialog.c(this.mIsNightMode);
        e eVar2 = this.mSslErrorDialog;
        eVar2.getClass();
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        eVar2.b(this, (int) ((point.x / eVar2.getContext().getResources().getDisplayMetrics().density) + 0.5f));
    }

    private void switchDialogsDarkMode(boolean z10) {
        e eVar = this.mPrivacyBehaviorAgreeDialog;
        if (eVar != null) {
            eVar.c(z10);
        }
        e eVar2 = this.mSslErrorDialog;
        if (eVar2 != null) {
            eVar2.c(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void updateOnBackInvoked() {
        LogUtil.d(TAG, "updateOnBackInvoked mGoneNoticePageDirect: " + this.mGoneNoticePageDirect + "  noticeWebView: " + this.noticeWebView + "  isH5HomePage: " + this.isH5HomePage);
        if (this.mOnBackInvokedCallback == null) {
            this.mOnBackInvokedCallback = df.a.a(new b(this, 20));
        }
        if (this.mGoneNoticePageDirect) {
            df.a.c(getOnBackInvokedDispatcher(), this.mOnBackInvokedCallback);
            return;
        }
        if (this.noticeWebView != null) {
            df.a.b(getOnBackInvokedDispatcher(), 0, this.mOnBackInvokedCallback);
            return;
        }
        WebView webView = this.webView;
        String url = webView == null ? "" : webView.getUrl();
        if (TextUtils.isEmpty(url) || NATIVE_ERR_URL.equalsIgnoreCase(url) || !url.startsWith(this.INDEX_URL)) {
            df.a.c(getOnBackInvokedDispatcher(), this.mOnBackInvokedCallback);
        } else if (this.isH5HomePage) {
            df.a.c(getOnBackInvokedDispatcher(), this.mOnBackInvokedCallback);
        } else {
            df.a.b(getOnBackInvokedDispatcher(), 0, this.mOnBackInvokedCallback);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Locale localeO = a.o();
        Locale.setDefault(localeO);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(localeO);
        super.attachBaseContext(context.createConfigurationContext(configuration));
    }

    public void checkPermissions() {
        if (a.s() && !com.customer.feedback.sdk.feedbacka.feedbackp) {
            LogUtil.d(TAG, "isExpVersion");
            init();
            return;
        }
        boolean z10 = com.customer.feedback.sdk.feedbacka.feedbackn;
        boolean z11 = com.customer.feedback.sdk.feedbacka.feedbacko;
        int i9 = 0;
        SharedPreferences sharedPreferences = getSharedPreferences("feedback_sp", 0);
        boolean z12 = sharedPreferences != null ? sharedPreferences.getBoolean("key_privacy_behavior_agree", false) : false;
        LogUtil.d(TAG, "hasInternetPermission: " + z10 + ", hasImageAccessPermission: " + z11 + ", hasInnerAccess: " + z12);
        if ((z10 && z11) || z12) {
            init();
            return;
        }
        if (z10) {
            i9 = 2;
        } else if (z11) {
            i9 = 1;
        }
        requestPrivacyBehaviorAgreeDialog(i9);
    }

    public void dismissContainerView() {
        ContainerView containerView = this.mContainerView;
        if (containerView != null) {
            containerView.setVisibility(8);
        }
    }

    public void enableStatusBarPadding(boolean z10) {
        ContainerView containerView = this.mNoticeContainerView;
        if (containerView != null && containerView.isShown()) {
            LogUtil.d(TAG, "NoticeContainerView enableStatusBarPadding");
            ContainerView containerView2 = this.mNoticeContainerView;
            if (z10 == containerView2.feedbackq || containerView2.feedbackj.getVisibility() == 0) {
                return;
            }
            containerView2.feedbackq = z10;
            containerView2.setPadding(containerView2.getPaddingStart(), containerView2.feedbackq ? a.t(containerView2.getContext()) : 0, containerView2.getPaddingEnd(), containerView2.getPaddingBottom());
            return;
        }
        ContainerView containerView3 = this.mContainerView;
        if (containerView3 == null || !containerView3.isShown()) {
            return;
        }
        LogUtil.d(TAG, "ContainerView enableStatusBarPadding");
        ContainerView containerView4 = this.mContainerView;
        if (z10 == containerView4.feedbackq || containerView4.feedbackj.getVisibility() == 0) {
            return;
        }
        containerView4.feedbackq = z10;
        containerView4.setPadding(containerView4.getPaddingStart(), containerView4.feedbackq ? a.t(containerView4.getContext()) : 0, containerView4.getPaddingEnd(), containerView4.getPaddingBottom());
    }

    public ContainerView getContainerView() {
        return this.mContainerView;
    }

    public Handler getHandler() {
        return this.handler;
    }

    public WebView getNoticeWebView() {
        return this.noticeWebView;
    }

    public WebView getWebView() {
        return this.webView;
    }

    public boolean isGoNoticePageDirect() {
        return this.mGoneNoticePageDirect;
    }

    public boolean isLoadFailedState() {
        return this.loadFailedState;
    }

    public void jumpToNoticePage(String str) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 113;
        messageObtain.obj = str;
        this.handler.sendMessage(messageObtain);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i9, int i10, Intent intent) {
        super.onActivityResult(i9, i10, intent);
        if (i9 == 1) {
            if (this.mUploadMessage == null) {
                return;
            }
            this.mUploadMessage.onReceiveValue((intent == null || i10 != -1) ? null : intent.getData());
            this.mUploadMessage = null;
            return;
        }
        if (i9 == 2) {
            if (this.mFilePaths == null) {
                return;
            }
            this.mFilePaths.onReceiveValue((intent == null || i10 != -1 || intent.getData() == null) ? null : new Uri[]{intent.getData()});
            this.mFilePaths = null;
            return;
        }
        if (i9 != 3 || this.mNoticeFilePaths == null) {
            return;
        }
        this.mNoticeFilePaths.onReceiveValue((intent == null || i10 != -1 || intent.getData() == null) ? null : new Uri[]{intent.getData()});
        this.mNoticeFilePaths = null;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        LogUtil.d(TAG, "onBackPressed");
        backEvent();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z10;
        super.onConfigurationChanged(configuration);
        LogUtil("onConfigurationChanged: " + configuration);
        int i9 = com.customer.feedback.sdk.feedbacka.feedbackk;
        LogUtil.d("FbUtils", " isNightMode ,mode = " + i9);
        if (i9 == 0) {
            z10 = true;
        } else {
            if (i9 != 1) {
                String str = kf.a.f10838a;
                if (configuration != null && (configuration.uiMode & 48) == 32) {
                    z10 = true;
                }
            }
            z10 = false;
        }
        if (this.mIsNightMode ^ z10) {
            e eVar = this.mPrivacyBehaviorAgreeDialog;
            if (eVar != null) {
                eVar.c(z10);
            }
            e eVar2 = this.mSslErrorDialog;
            if (eVar2 != null) {
                eVar2.c(z10);
            }
        }
        if (this.webView != null && z10 != this.mIsNightMode) {
            LogUtil.d(TAG, "javascript:setWebNightMode()");
            this.webView.evaluateJavascript("javascript:setWebNightMode()", null);
            setStatusBarAndNav(z10, null, this.mContainerView);
            this.mContainerView.feedbackc(z10);
            ContainerView containerView = this.mNoticeContainerView;
            if (containerView != null) {
                containerView.feedbackc(z10);
                setNavigationColor(this.mNoticeContainerView);
            } else {
                setNavigationColor(this.mContainerView);
            }
            this.mIsNightMode = z10;
            this.mContainer.setBackgroundColor(z10 ? this.darkBgColor : this.mLightColor);
            if (!isOnlineCustomer() || this.noticeWebView == null) {
                boolean z11 = this.mIsNightMode;
                WebView webView = this.noticeWebView;
                if (webView != null && webView.getSettings() != null) {
                    if (z11) {
                        webView.getSettings().setAlgorithmicDarkeningAllowed(true);
                    } else {
                        webView.getSettings().setAlgorithmicDarkeningAllowed(false);
                    }
                }
            } else {
                changeDarkModel();
                this.noticeWebView.reload();
            }
        }
        e eVar3 = this.mPrivacyBehaviorAgreeDialog;
        if (eVar3 != null) {
            eVar3.b(this, configuration.screenWidthDp);
        }
        e eVar4 = this.mSslErrorDialog;
        if (eVar4 != null) {
            eVar4.b(this, configuration.screenWidthDp);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mApplicationContext = getApplicationContext();
        setScreenOrientationByConfig();
        boolean z10 = false;
        getContentResolver().registerContentObserver(Settings.Global.getUriFor(SYSTEM_FOLDING_MODE_KEYS), false, this.mFoldingScreenObserver);
        LogUtil("onCreate");
        this.mIsNightMode = a.u();
        setContentView(R.layout.feedback_activity);
        this.mContainer = (FrameLayout) findViewById(R.id.container);
        this.mContainerView = (ContainerView) findViewById(R.id.containerview);
        this.mLightColor = getResources().getColor(R.color.feedback_background_color);
        setStatusBarAndNav(this.mIsNightMode, null, this.mContainerView);
        WebView.setWebContentsDebuggingEnabled(com.customer.feedback.sdk.feedbacka.f4908g);
        this.webView = this.mContainerView.getContentView();
        this.mContainerView.feedbackc(this.mIsNightMode);
        getWindow().getDecorView().setForceDarkAllowed(false);
        this.mContainer.setBackgroundColor(this.mIsNightMode ? -16777216 : this.mLightColor);
        this.mContainerView.setReloadListener(new i3.a(this, 1));
        this.mContainerView.setBackClick(new i3.a(this, 2));
        checkPermissions();
        ContainerView containerView = this.mContainerView;
        containerView.setOnApplyWindowInsetsListener(new p000if.b(this, containerView, z10));
        com.customer.feedback.sdk.feedbacka.feedbacke feedbackeVar = this.mOnTokenChangedListener;
        if (feedbackeVar != null) {
            com.customer.feedback.sdk.feedbacka.f4906feedbackf.add(feedbackeVar);
        }
        updateOnBackInvoked();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        LogUtil("onDestroy");
        super.onDestroy();
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        cancelDialogs();
        try {
            WebView webView = this.webView;
            if (webView != null) {
                webView.stopLoading();
                this.webView.setWebChromeClient(null);
                this.webView.setWebViewClient(null);
                this.webView.clearFormData();
                this.webView.clearHistory();
                this.webView.clearFocus();
                ContainerView containerView = this.mContainerView;
                containerView.removeView(containerView.f4913feedbackh);
                this.webView.destroy();
                this.webView = null;
            }
            destroyNoticeView();
            destroyLeakReference();
        } catch (Exception e3) {
            LogUtil.e(TAG, "exceptionInfo：" + e3);
        }
        getContentResolver().unregisterContentObserver(this.mFoldingScreenObserver);
        com.customer.feedback.sdk.feedbacka.feedbacke feedbackeVar = this.mOnTokenChangedListener;
        if (feedbackeVar != null) {
            com.customer.feedback.sdk.feedbacka.f4906feedbackf.remove(feedbackeVar);
        } else {
            CopyOnWriteArrayList copyOnWriteArrayList = com.customer.feedback.sdk.feedbacka.f4906feedbackf;
        }
    }

    public void onHomePage(boolean z10) {
        this.isH5HomePage = z10;
        updateOnBackInvoked();
    }

    @Override // android.app.Activity
    public void onResume() {
        LogUtil.d(TAG, "onResume");
        super.onResume();
        boolean zU = a.u();
        this.mIsNightMode = zU;
        switchDialogsDarkMode(zU);
        boolean z10 = this.mIsNightMode;
        ContainerView containerView = this.mContainerView;
        if (containerView.feedbackp ^ z10) {
            containerView.feedbackc(z10);
        }
    }

    @Override // android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onSaveInstanceState(Bundle bundle) {
    }

    public void setGoNoticePageDirect(boolean z10) {
        this.mGoneNoticePageDirect = z10;
        updateOnBackInvoked();
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i9) {
        super.setRequestedOrientation(i9);
    }

    public void setScreenOrientationByConfig() {
        com.customer.feedback.sdk.feedbacka feedbackaVarFeedbackb = com.customer.feedback.sdk.feedbacka.feedbackb(this.mApplicationContext);
        if (Settings.Global.getInt(getContentResolver(), SYSTEM_FOLDING_MODE_KEYS, 0) == 1) {
            setRequestedOrientation(feedbackaVarFeedbackb.f4910feedbacke);
        } else {
            setRequestedOrientation(feedbackaVarFeedbackb.feedbackd);
        }
    }

    public void setStatusBarAndNav(boolean z10, ArrayList<Integer> arrayList, ContainerView containerView) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int i9;
        this.darkBgColor = com.customer.feedback.sdk.feedbacka.feedbackb();
        if (arrayList == null || arrayList.size() != 4) {
            iIntValue = this.mLightColor;
            iIntValue2 = this.darkBgColor;
            iIntValue3 = iIntValue;
            iIntValue4 = iIntValue2;
        } else {
            iIntValue = arrayList.get(0).intValue();
            iIntValue2 = arrayList.get(1).intValue();
            iIntValue3 = arrayList.get(2).intValue();
            iIntValue4 = arrayList.get(3).intValue();
        }
        LogUtil("setStatusBar");
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        if (z10) {
            iIntValue = iIntValue2;
        }
        if (!z10) {
            iIntValue4 = iIntValue3;
        }
        if (!a.v(this) || Settings.System.getInt(getContentResolver(), "enable_launcher_taskbar", 0) == 1) {
            window.setNavigationBarColor(iIntValue4);
            i9 = 1280;
        } else {
            window.setNavigationBarColor(0);
            i9 = 5888;
        }
        window.setStatusBarColor(0);
        containerView.setBackgroundColor(iIntValue);
        containerView.setNavigationBarBackground(iIntValue4);
        window.getDecorView().setSystemUiVisibility(z10 ? i9 & (-8193) : i9 | Segment.SIZE);
    }

    public void setWebEvaluateJS(String str) {
        if (this.webView != null) {
            LogUtil("setWebEvaluateJS," + str);
            this.webView.evaluateJavascript(str, null);
        }
    }

    public void waitForToken() {
        LogUtil.e(TAG, "waiteForToken");
        this.mWaitForToken = true;
    }
}
