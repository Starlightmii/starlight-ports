package com.heytap.webview.extension.theme;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.provider.Settings;
import android.webkit.WebView;
import com.heytap.webview.extension.protocol.ThemeConst;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.reflect.t;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0007*\u0001\u001f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0003R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/webview/extension/theme/H5ThemeHelper;", "", "<init>", "()V", "Landroid/webkit/WebView;", "webView", "", "needBackground", "Lkotlin/n;", "initTheme", "(Landroid/webkit/WebView;Z)V", "Landroid/content/res/Configuration;", "configuration", "isNightMode", "(Landroid/content/res/Configuration;)Z", "Landroid/app/Activity;", "activity", "night", "notifyThemeChanged", "(Landroid/app/Activity;Z)V", "(Landroid/app/Activity;Landroid/content/res/Configuration;)V", "Lcom/heytap/webview/extension/theme/ThemeObject;", "themeObject", "putThemeObserver", "(Lcom/heytap/webview/extension/theme/ThemeObject;)V", "registerDarkModeListener", "(Landroid/webkit/WebView;)V", "updateDarkMode", "Ljava/util/WeakHashMap;", "themeObjects", "Ljava/util/WeakHashMap;", "com/heytap/webview/extension/theme/H5ThemeHelper$darkModeListener$2$1", "darkModeListener$delegate", "Lkotlin/Lazy;", "getDarkModeListener", "()Lcom/heytap/webview/extension/theme/H5ThemeHelper$darkModeListener$2$1;", "darkModeListener", "lib_webtheme_release"}, k = 1, mv = {1, 4, 0})
public final class H5ThemeHelper {
    static final /* synthetic */ t[] $$delegatedProperties;
    public static final H5ThemeHelper INSTANCE;

    /* JADX INFO: renamed from: darkModeListener$delegate, reason: from kotlin metadata */
    private static final Lazy darkModeListener;
    private static final WeakHashMap<ThemeObject, Boolean> themeObjects;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(l.a(H5ThemeHelper.class), "darkModeListener", "getDarkModeListener()Lcom/heytap/webview/extension/theme/H5ThemeHelper$darkModeListener$2$1;");
        l.f10923a.getClass();
        $$delegatedProperties = new t[]{propertyReference1Impl};
        INSTANCE = new H5ThemeHelper();
        themeObjects = new WeakHashMap<>();
        darkModeListener = LazyKt.lazy(new a() { // from class: com.heytap.webview.extension.theme.H5ThemeHelper$darkModeListener$2
            /* JADX WARN: Type inference failed for: r1v1, types: [com.heytap.webview.extension.theme.H5ThemeHelper$darkModeListener$2$1] */
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final AnonymousClass1 mo43invoke() {
                return new ContentObserver(null) { // from class: com.heytap.webview.extension.theme.H5ThemeHelper$darkModeListener$2.1
                    @Override // android.database.ContentObserver
                    public void onChange(boolean selfChange) {
                        super.onChange(selfChange);
                        H5ThemeHelper.INSTANCE.updateDarkMode();
                    }
                };
            }
        });
    }

    private H5ThemeHelper() {
    }

    private final H5ThemeHelper$darkModeListener$2.AnonymousClass1 getDarkModeListener() {
        Lazy lazy = darkModeListener;
        t tVar = $$delegatedProperties[0];
        return (H5ThemeHelper$darkModeListener$2.AnonymousClass1) lazy.getValue();
    }

    public static final void initTheme(WebView webView, boolean needBackground) {
        j.h(webView, "webView");
        Context context = webView.getContext();
        j.c(context, "webView.context");
        Resources resources = context.getResources();
        j.c(resources, "webView.context.resources");
        Configuration configuration = resources.getConfiguration();
        j.c(configuration, "webView.context.resources.configuration");
        ThemeObject themeObject = new ThemeObject(webView, needBackground, isNightMode(configuration));
        webView.addJavascriptInterface(themeObject, ThemeConst.ObjectName.JS_INTERFACE_THEME);
        webView.setForceDarkAllowed(false);
        H5ThemeHelper h5ThemeHelper = INSTANCE;
        h5ThemeHelper.putThemeObserver(themeObject);
        h5ThemeHelper.registerDarkModeListener(webView);
    }

    public static final boolean isNightMode(Configuration configuration) {
        j.h(configuration, "configuration");
        return 32 == (configuration.uiMode & 48);
    }

    public static final void notifyThemeChanged(Activity activity, boolean night) {
        j.h(activity, "activity");
        for (ThemeObject themeObject : themeObjects.keySet()) {
            if (activity == themeObject.getContext()) {
                themeObject.onThemeChanged(night);
            }
        }
    }

    private final void putThemeObserver(ThemeObject themeObject) {
        themeObjects.put(themeObject, Boolean.TRUE);
    }

    private final void registerDarkModeListener(WebView webView) {
        Context context = webView.getContext();
        j.c(context, "webView.context");
        Context applicationContext = context.getApplicationContext();
        j.c(applicationContext, "webView.context.applicationContext");
        applicationContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor(ThemeObjectKt.KEY_BACKGROUNDMAXL), true, getDarkModeListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDarkMode() {
        Iterator<ThemeObject> it = themeObjects.keySet().iterator();
        while (it.hasNext()) {
            it.next().onDarkModeChanged();
        }
    }

    public static final void notifyThemeChanged(Activity activity, Configuration configuration) {
        j.h(activity, "activity");
        j.h(configuration, "configuration");
        notifyThemeChanged(activity, isNightMode(configuration));
    }
}
