package com.heytap.webview.extension.theme;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.heytap.webview.extension.protocol.ThemeConst;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.n;
import org.json.JSONException;
import org.json.JSONObject;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00048G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/webview/extension/theme/ThemeObject;", "", "Landroid/webkit/WebView;", "webView", "", "needBackground", "night", "<init>", "(Landroid/webkit/WebView;ZZ)V", "Lkotlin/n;", "notifyThemeChange", "(Landroid/webkit/WebView;Z)V", "", "getDarkConfiguration", "()Ljava/lang/String;", "onThemeChanged", "(Z)V", "onDarkModeChanged", "()V", "<set-?>", "isNight", "Z", "()Z", "Landroid/webkit/WebView;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "lib_webtheme_release"}, k = 1, mv = {1, 4, 0})
public final class ThemeObject {
    private boolean isNight;
    private final boolean needBackground;
    private final WebView webView;

    public ThemeObject(WebView webView, boolean z10, boolean z11) {
        j.h(webView, "webView");
        this.webView = webView;
        this.needBackground = z10;
        this.isNight = z11;
        if (z10) {
            if (z11) {
                webView.setBackgroundColor(-16777216);
            } else {
                webView.setBackgroundColor(-1);
            }
        }
    }

    private final void notifyThemeChange(WebView webView, boolean night) {
        if (night) {
            if (this.needBackground) {
                webView.setBackgroundColor(-16777216);
            }
            webView.evaluateJavascript(ThemeConst.Function.JS_TEMPLATE_NOTIFY_NIGHT_MODE, new ValueCallback<String>() { // from class: com.heytap.webview.extension.theme.ThemeObject.notifyThemeChange.1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str) {
                }
            });
        } else {
            if (this.needBackground) {
                webView.setBackgroundColor(-1);
            }
            webView.evaluateJavascript(ThemeConst.Function.JS_TEMPLATE_NOTIFY_DAY_MODE, new ValueCallback<String>() { // from class: com.heytap.webview.extension.theme.ThemeObject.notifyThemeChange.2
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str) {
                }
            });
        }
    }

    public final Context getContext() {
        Context context = this.webView.getContext();
        j.c(context, "webView.context");
        return context;
    }

    @JavascriptInterface
    public final String getDarkConfiguration() throws JSONException {
        float f3 = Settings.Global.getFloat(getContext().getContentResolver(), ThemeObjectKt.KEY_DIALOGBGMAXL, -1.0f);
        float f10 = Settings.Global.getFloat(getContext().getContentResolver(), ThemeObjectKt.KEY_BACKGROUNDMAXL, -1.0f);
        float f11 = Settings.Global.getFloat(getContext().getContentResolver(), ThemeObjectKt.KEY_FOREGROUNDMINL, -1.0f);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("darkModeBackground", Float.valueOf(f10));
        jSONObject.put("darkModeForeground", Float.valueOf(f11));
        jSONObject.put("dialogBackground", Float.valueOf(f3));
        String string = jSONObject.toString();
        j.c(string, "jsonObject.toString()");
        return string;
    }

    @JavascriptInterface
    /* JADX INFO: renamed from: isNight, reason: from getter */
    public final boolean getIsNight() {
        return this.isNight;
    }

    public final void onDarkModeChanged() {
        Context context = this.webView.getContext();
        j.c(context, "webView.context");
        Resources resources = context.getResources();
        j.c(resources, "webView.context.resources");
        Configuration configuration = resources.getConfiguration();
        j.c(configuration, "webView.context.resources.configuration");
        if (H5ThemeHelper.isNightMode(configuration)) {
            ThreadUtil.postToUIThread$default(ThreadUtil.INSTANCE, 0L, new a() { // from class: com.heytap.webview.extension.theme.ThemeObject.onDarkModeChanged.1
                {
                    super(0);
                }

                @Override // sf.a
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Object mo43invoke() {
                    m27invoke();
                    return n.f10928a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m27invoke() {
                    ThemeObject.this.webView.evaluateJavascript(ThemeConst.Function.JS_TEMPLATE_NOTIFY_DARK_LEVEL_MODE, new ValueCallback<String>() { // from class: com.heytap.webview.extension.theme.ThemeObject.onDarkModeChanged.1.1
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(String str) {
                        }
                    });
                }
            }, 1, null);
        }
    }

    public final void onThemeChanged(boolean night) {
        if (night != this.isNight) {
            this.isNight = night;
            notifyThemeChange(this.webView, night);
        }
    }
}
