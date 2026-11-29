package com.oplus.drs.statistics;

import a.a;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.util.HashMap;
import u4.d;

/* JADX INFO: loaded from: classes.dex */
public class OTrackContext {
    public static final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f7749e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f7751b;
    public OTrackConfig c;

    public OTrackContext(String str, Context context, OTrackConfig oTrackConfig) {
        this.f7750a = str;
        this.f7751b = context;
        if (oTrackConfig != null) {
            if (TextUtils.isEmpty(oTrackConfig.getPackageName())) {
                oTrackConfig.setPackageName(d.C(context));
            }
            if (TextUtils.isEmpty(oTrackConfig.getVersionName())) {
                oTrackConfig.setVersionName(d.N(context));
            }
            if (TextUtils.isEmpty(oTrackConfig.getAppName())) {
                oTrackConfig.setAppName(d.w(context));
            }
        } else {
            oTrackConfig = a(context);
        }
        this.c = oTrackConfig;
    }

    public static OTrackConfig a(Context context) {
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            a.T("OTrackContext", "createDefaultConfig PackageManager.NameNotFoundException.");
            packageInfo = null;
        }
        return packageInfo == null ? OTrackConfig.DUMMY : new OTrackConfig.Builder().setPackageName(packageInfo.packageName).setVersionName(packageInfo.versionName).setAppName(packageInfo.applicationInfo.loadLabel(packageManager).toString()).build();
    }

    public static synchronized OTrackContext createIfNeed(String str, Context context, OTrackConfig oTrackConfig) {
        OTrackContext oTrackContext;
        oTrackContext = get(str);
        if (oTrackContext == null) {
            oTrackContext = new OTrackContext(str, context, oTrackConfig);
            d.put(str, oTrackContext);
        }
        return oTrackContext;
    }

    public static synchronized OTrackContext get(String str) {
        return (OTrackContext) d.get(str);
    }

    public static boolean isCatPassed() {
        return f7749e;
    }

    public static void setCatPassed(boolean z10) {
        f7749e = z10;
    }

    public String getAppId() {
        return this.f7750a;
    }

    public OTrackConfig getConfig() {
        if (OTrackConfig.DUMMY.equals(this.c)) {
            this.c = a(this.f7751b);
        }
        return this.c;
    }

    public Context getContext() {
        return this.f7751b;
    }
}
