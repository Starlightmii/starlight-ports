package p000if;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import androidx.emoji2.text.k;
import androidx.window.area.c;
import androidx.window.embedding.ActivityEmbeddingController;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.log.CustomerLogCallback;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.customer.feedback.sdk.util.UploadListener;
import com.customer.feedback.sdk.widget.ContainerView;
import com.oplus.os.OplusBuild;
import e9.a;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import jd.r;
import kotlin.Result;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlin.reflect.w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public static UploadListener c;
    public static c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f9963e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FeedbackActivity f9964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContainerView f9965b;

    public e(FeedbackActivity feedbackActivity, ContainerView containerView) {
        this.f9964a = feedbackActivity;
        this.f9965b = containerView;
    }

    @JavascriptInterface
    public void callDialer(String str) {
        FeedbackActivity feedbackActivity = this.f9964a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        feedbackActivity.runOnUiThread(new c(0, this, str));
    }

    @JavascriptInterface
    public void dismissLoading() {
        FeedbackActivity feedbackActivity = this.f9964a;
        LogUtil.d("HeaderInterface", "dismissLoading");
        if (feedbackActivity.isLoadFailedState()) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        feedbackActivity.getHandler().sendMessage(messageObtain);
    }

    @JavascriptInterface
    public void enableStatusBarPadding(boolean z10) {
        LogUtil.d("HeaderInterface", "enableStatusBarPadding: " + z10);
        this.f9964a.runOnUiThread(new r(this, 2, z10));
    }

    @JavascriptInterface
    public void fbLog(String str) {
        LogUtil.d("HeaderInterface", str);
    }

    @JavascriptInterface
    public void finishActivity() {
        LogUtil.d("HeaderInterface", "finishActivity");
        this.f9964a.finish();
    }

    @JavascriptInterface
    public int getFontWeight() {
        Object objM48constructorimpl;
        FeedbackActivity feedbackActivity = this.f9964a;
        try {
            objM48constructorimpl = Result.m48constructorimpl(Boolean.valueOf(OplusBuild.VERSION.SDK_VERSION >= 34));
        } catch (Throwable th) {
            objM48constructorimpl = Result.m48constructorimpl(d.a(th));
        }
        Throwable thM51exceptionOrNullimpl = Result.m51exceptionOrNullimpl(objM48constructorimpl);
        if (thM51exceptionOrNullimpl != null) {
            LogUtil.e("VersionUtil", "isAboveOS15, errMsg=" + thM51exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m53isFailureimpl(objM48constructorimpl)) {
            objM48constructorimpl = bool;
        }
        Boolean bool2 = (Boolean) objM48constructorimpl;
        LogUtil.d("VersionUtil", "isAboveOS15, result=" + bool2.booleanValue());
        int i9 = -1;
        if (bool2.booleanValue()) {
            try {
                int i10 = Settings.System.getInt(feedbackActivity.getContentResolver(), COUINumericKeyboard.FONT_VARIATION_SETTINGS, -1);
                int i11 = (61440 & i10) >> 12;
                int i12 = i10 & 4095;
                if (i11 == 1) {
                    i9 = i12;
                }
            } catch (Exception e3) {
                LogUtil.d("HeaderInterface", "getFontWeight error: " + e3.getMessage());
            }
        }
        LogUtil.d("HeaderInterface", "getFontWeight: " + i9);
        return i9;
    }

    @JavascriptInterface
    public String getH5NightBg() {
        LogUtil.d("HeaderInterface", "getH5NightBg");
        CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
        StringBuilder sb2 = new StringBuilder();
        float[] fArr = feedbacka.feedbackw;
        sb2.append(fArr[0] * 255.0f);
        sb2.append(",");
        sb2.append(fArr[1] * 255.0f);
        sb2.append(",");
        sb2.append(fArr[2] * 255.0f);
        return sb2.toString();
    }

    @JavascriptInterface
    public String getHeader() {
        LogUtil.d("HeaderInterface", "getHeader");
        Map<String, String> header = HeaderInfoHelper.getHeader(this.f9964a.getApplicationContext());
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (String str : header.keySet()) {
            String str2 = header.get(str);
            if (z10) {
                sb2.append(str + "=" + str2);
                z10 = false;
            } else if (str2 != null) {
                sb2.append("&" + str + "=" + str2);
            } else {
                sb2.append("&" + str + "=");
            }
        }
        return sb2.toString();
    }

    @JavascriptInterface
    public boolean getLogReminder() {
        LogUtil.d("HeaderInterface", "getLogReminder");
        return feedbacka.feedbackx;
    }

    @JavascriptInterface
    public int getNavigationBarHeight() {
        LogUtil.d("HeaderInterface", "getNavigationBarHeight");
        return a.r(this.f9964a);
    }

    @JavascriptInterface
    public int getNavigationBarHeightDp() {
        LogUtil.d("HeaderInterface", "getNavigationBarHeightDp");
        FeedbackActivity feedbackActivity = this.f9964a;
        float fR = a.r(feedbackActivity);
        String str = kf.a.f10838a;
        return (int) ((fR / feedbackActivity.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @JavascriptInterface
    public String getNetType() {
        LogUtil.d("HeaderInterface", "getNetType");
        return HeaderInfoHelper.getNetType(this.f9964a);
    }

    @JavascriptInterface
    public boolean getNightMode() {
        LogUtil.d("HeaderInterface", "getNightMode");
        return a.u();
    }

    @JavascriptInterface
    public int getStatusBarHeightDp() {
        FeedbackActivity feedbackActivity = this.f9964a;
        float fT = a.t(feedbackActivity);
        String str = kf.a.f10838a;
        int i9 = (int) ((fT / feedbackActivity.getResources().getDisplayMetrics().density) + 0.5f);
        LogUtil.d("HeaderInterface", "getStatusBarHeightDp: " + i9);
        return i9;
    }

    @JavascriptInterface
    public String getThemeColor() {
        int i9;
        LogUtil.d("HeaderInterface", "getThemeColor");
        CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
        if (!a.u() || feedbacka.f4902a == -1) {
            LogUtil.d("FeedbackHelper", "in LightMode, use themeColor: " + feedbacka.feedbackz);
            i9 = feedbacka.feedbackz;
        } else {
            LogUtil.d("FeedbackHelper", "in NightMode, use DarkThemeColor: " + feedbacka.f4902a);
            i9 = feedbacka.f4902a;
        }
        int i10 = (16711680 & i9) >> 16;
        int i11 = (65280 & i9) >> 8;
        int i12 = i9 & 255;
        if (i9 == -1) {
            return "0";
        }
        return i10 + "," + i11 + "," + i12;
    }

    @JavascriptInterface
    public String getToken() {
        LogUtil.d("HeaderInterface", "getToken");
        return feedbacka.feedbackt;
    }

    @JavascriptInterface
    public void goNoticePageDirect(boolean z10) {
        LogUtil.d("HeaderInterface", "goNoticePageDirect");
        this.f9964a.setGoNoticePageDirect(z10);
    }

    @JavascriptInterface
    public void h5Callback(int i9, String str, String str2) {
        LogUtil.d("HeaderInterface", "h5Callback: " + i9);
        if (i9 == 1) {
            LogUtil.d("HeaderInterface", "performH5CallbackForOnlineCodeTokenError, code=" + i9 + ", msg=" + str + ", data=" + str2);
            if (TextUtils.isEmpty(str2)) {
                this.f9964a.waitForToken();
            }
            c cVar = d;
            if (cVar != null) {
                cVar.callback(i9, str, str2);
                return;
            }
            return;
        }
        if (i9 == 2 || i9 == 3) {
            LogUtil.d("HeaderInterface", "performH5Callback, code=" + i9 + ", msg=" + str + ", data=" + str2);
            c cVar2 = d;
            if (cVar2 != null) {
                cVar2.callback(i9, str, str2);
                return;
            }
            return;
        }
        if (i9 == 4) {
            LogUtil.d("HeaderInterface", "performH5CallbackForSelfService, code=" + i9 + ", msg=" + str + ", data=" + str2);
            if (feedbacka.f4903b) {
                c cVar3 = d;
                if (cVar3 != null) {
                    cVar3.callback(i9, str, str2);
                    return;
                }
                return;
            }
            try {
                toNoticePage((String) new JSONObject(str2).get("link"));
                return;
            } catch (JSONException e3) {
                LogUtil.e("HeaderInterface", "performH5CallbackForSelfService", e3);
                return;
            }
        }
        if (i9 != 5) {
            c cVar4 = d;
            if (cVar4 != null) {
                cVar4.callback(i9, str, str2);
                return;
            }
            return;
        }
        LogUtil.d("HeaderInterface", "performH5CallbackForOnlineService, code=" + i9 + ", msg=" + str + ", data=" + str2);
        if (feedbacka.c) {
            c cVar5 = d;
            if (cVar5 != null) {
                cVar5.callback(i9, str, str2);
                return;
            }
            return;
        }
        try {
            toNoticePage((String) new JSONObject(str2).get("link"));
        } catch (JSONException e10) {
            LogUtil.e("HeaderInterface", "performH5CallbackForOnlineService", e10);
        }
    }

    @JavascriptInterface
    public void hideInputMethod() {
        LogUtil.d("HeaderInterface", "hideInputMethod");
        FeedbackActivity feedbackActivity = this.f9964a;
        InputMethodManager inputMethodManager = (InputMethodManager) feedbackActivity.getSystemService("input_method");
        View currentFocus = feedbackActivity.getCurrentFocus();
        if (currentFocus == null || inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    @JavascriptInterface
    public boolean isActivityEmbedded() {
        boolean zA;
        FeedbackActivity feedbackActivity = this.f9964a;
        try {
            zA = ActivityEmbeddingController.a(feedbackActivity).f2468a.a(feedbackActivity);
        } catch (Exception e3) {
            LogUtil.e("FbUtils", "isActivityEmbedded error: " + e3.getMessage(), e3);
            zA = false;
        }
        LogUtil.d("HeaderInterface", "isActivityEmbedded: " + zA);
        return zA;
    }

    @JavascriptInterface
    public boolean isCOUIMaterialEnabled() {
        LogUtil.d("HeaderInterface", "isCOUIMaterialEnabled");
        return kf.a.b(this.f9964a);
    }

    @JavascriptInterface
    public boolean isGestureNavMode() {
        LogUtil.d("HeaderInterface", "isGestureNavMode");
        return a.v(this.f9964a);
    }

    @JavascriptInterface
    public boolean isNeedMinusGestureBarHeight() {
        LogUtil.d("HeaderInterface", "isNeedMinusGestureBarHeight");
        return true;
    }

    @JavascriptInterface
    public boolean isTaskBarShowInApp() {
        LogUtil.d("HeaderInterface", "isTaskBarShowInApp");
        return Settings.System.getInt(this.f9964a.getContentResolver(), "enable_launcher_taskbar", 0) == 1;
    }

    @JavascriptInterface
    public void notifyRequestServer(String str) {
        LogUtil.d("HeaderInterface", "notifyRequestServer");
        if (TextUtils.isEmpty(str)) {
            LogUtil.w("HeaderInterface", "json is null");
            return;
        }
        try {
            g.a(new JSONObject(str));
        } catch (JSONException unused) {
            LogUtil.e("HeaderInterface", "json is invalid: " + str);
        }
    }

    @JavascriptInterface
    public void onHomePage(boolean z10) {
        LogUtil.d("HeaderInterface", "onHomePage->" + z10);
        try {
            this.f9964a.runOnUiThread(new d(this, 0, z10));
        } catch (Exception e3) {
            LogUtil.e("HeaderInterface", "exceptionInfo：" + e3);
        }
    }

    @JavascriptInterface
    public void onKeyBackPress() {
        LogUtil.d("HeaderInterface", "onKeyBackPress");
        try {
            this.f9964a.runOnUiThread(new db.d(this, 13));
        } catch (Exception e3) {
            LogUtil.e("HeaderInterface", "exceptionInfo：" + e3);
        }
    }

    @JavascriptInterface
    public void sendLog(String str) {
        Object objM48constructorimpl;
        LogUtil.d("HeaderInterface", "sendLog");
        String string = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                string = new JSONObject(str).getString("fid");
            } catch (Exception e3) {
                LogUtil.e("JsonParser", "exceptionInfo：" + e3);
            }
        }
        f9963e = string;
        if (!TextUtils.isEmpty(string)) {
            CustomerLogCallback customerLogCallback = feedbacka.feedbackv;
            if (customerLogCallback != null) {
                LogUtil.d("HeaderInterface", "customerLogCallback.startUploadCustomerLog()");
                customerLogCallback.startUploadCustomerLog();
            } else {
                new Thread(new ef.a(new sc.c(this.f9964a.getApplicationContext()), f9963e, 1)).start();
            }
        }
        boolean z10 = true;
        if (c != null) {
            LogUtil.d("HeaderInterface", "sendLog , sUploadListener.onUploaded");
            c.onUploaded(true);
        }
        if (!hg.c.b()) {
            LogUtil.d("LogKitUtil", "Not SupportLogKit");
            return;
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle = new Bundle();
                bundle.putString("eventName", "collectLitLog");
                String feedbackId = jSONObject.optString("fid");
                StringBuilder sb2 = new StringBuilder("feedbackId: ");
                j.f(feedbackId, "feedbackId");
                sb2.append(feedbackId.length() > 0);
                LogUtil.d("LogKitUtil", sb2.toString());
                if (feedbackId.length() > 0) {
                    bundle.putString("feedbackId", feedbackId);
                }
                String errorType = jSONObject.optString("errorType");
                StringBuilder sb3 = new StringBuilder("errorType: ");
                j.f(errorType, "errorType");
                sb3.append(errorType.length() > 0);
                LogUtil.d("LogKitUtil", sb3.toString());
                if (errorType.length() > 0) {
                    bundle.putString("errorTypeStr", errorType);
                }
                String description = jSONObject.optString(com.heytap.mcssdk.mode.Message.DESCRIPTION);
                StringBuilder sb4 = new StringBuilder("description: ");
                j.f(description, "description");
                sb4.append(description.length() > 0);
                LogUtil.d("LogKitUtil", sb4.toString());
                if (description.length() > 0) {
                    bundle.putString(com.heytap.mcssdk.mode.Message.DESCRIPTION, description);
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("attachmentList");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList<String> arrayList = new ArrayList<>();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i9 = 0; i9 < length; i9++) {
                        arrayList.add(jSONArrayOptJSONArray.optString(i9));
                    }
                    LogUtil.d("LogKitUtil", "attachments: " + arrayList.size());
                    bundle.putStringArrayList("attachmentList", arrayList);
                }
                String contactInfo = jSONObject.optString("contactInfo");
                StringBuilder sb5 = new StringBuilder();
                sb5.append("contactInfo: ");
                j.f(contactInfo, "contactInfo");
                if (contactInfo.length() <= 0) {
                    z10 = false;
                }
                sb5.append(z10);
                LogUtil.d("LogKitUtil", sb5.toString());
                if (contactInfo.length() > 0) {
                    bundle.putString("contactInfo", contactInfo);
                }
                hg.c.P(bundle);
                objM48constructorimpl = Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                objM48constructorimpl = Result.m48constructorimpl(d.a(th));
            }
            Throwable thM51exceptionOrNullimpl = Result.m51exceptionOrNullimpl(objM48constructorimpl);
            if (thM51exceptionOrNullimpl != null) {
                LogUtil.e("LogKitUtil", "sendLog error:" + thM51exceptionOrNullimpl.getMessage());
            }
            Result.m47boximpl(objM48constructorimpl);
        }
    }

    @JavascriptInterface
    public void setStatusAndNavColor(String str, String str2, String str3, String str4) {
        StringBuilder sbL = dc.a.l("h5 setStatusAndNavColor: ", str, ", ", str2, ", ");
        sbL.append(str3);
        sbL.append(", ");
        sbL.append(str4);
        LogUtil.d("HeaderInterface", sbL.toString());
        int color = Color.parseColor(str);
        int color2 = Color.parseColor(str2);
        int color3 = Color.parseColor(str3);
        int color4 = Color.parseColor(str4);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(color));
        arrayList.add(Integer.valueOf(color2));
        arrayList.add(Integer.valueOf(color3));
        arrayList.add(Integer.valueOf(color4));
        FeedbackActivity feedbackActivity = this.f9964a;
        feedbackActivity.runOnUiThread(new k(this, 13, feedbackActivity, arrayList));
    }

    @JavascriptInterface
    public void showInputMethod() {
        LogUtil.d("HeaderInterface", "showInputMethod");
        FeedbackActivity feedbackActivity = this.f9964a;
        InputMethodManager inputMethodManager = (InputMethodManager) feedbackActivity.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(feedbackActivity.getCurrentFocus(), 0);
        }
    }

    @JavascriptInterface
    public void showLoading() {
        FeedbackActivity feedbackActivity = this.f9964a;
        LogUtil.d("HeaderInterface", "showLoading");
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        feedbackActivity.getHandler().sendMessage(messageObtain);
    }

    @JavascriptInterface
    public void showToast(String str) {
        LogUtil.d("HeaderInterface", " showToast " + str);
        Context context = this.f9964a.getApplicationContext();
        j.g(context, "context");
        Toast toast = w.c;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), str, 0);
        w.c = toastMakeText;
        if (toastMakeText != null) {
            toastMakeText.show();
        }
    }

    @JavascriptInterface
    @SuppressLint({"UnsafeImplicitIntentLaunch"})
    public void toNoticePage(String str) {
        LogUtil.d("HeaderInterface", "toNoticePage -> " + str);
        FeedbackActivity feedbackActivity = this.f9964a;
        if (!TextUtils.isEmpty(str) && (str.startsWith("https") || str.startsWith("http") || str.startsWith("file://"))) {
            feedbackActivity.jumpToNoticePage(str);
            return;
        }
        try {
            feedbackActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e3) {
            LogUtil.e("HeaderInterface", "toNoticePage :" + e3);
        }
    }
}
