package com.oplus.drs.statistics;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class OTrackContext {
    public static final HashMap d = new HashMap();
    public static boolean e;
    public final String a;
    public final Context b;
    public OTrackConfig c;

    public OTrackContext(String str, Context context, OTrackConfig oTrackConfig) {
        this.a = str;
        this.b = context;
        if (oTrackConfig != null) {
            if (TextUtils.isEmpty(oTrackConfig.getPackageName())) {
                oTrackConfig.setPackageName(AbstractC0423o8.w(context));
            }
            if (TextUtils.isEmpty(oTrackConfig.getVersionName())) {
                oTrackConfig.setVersionName(AbstractC0423o8.z(context));
            }
            if (TextUtils.isEmpty(oTrackConfig.getAppName())) {
                oTrackConfig.setAppName(AbstractC0423o8.r(context));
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
            AbstractC0594uc.K("OTrackContext", "createDefaultConfig PackageManager.NameNotFoundException.");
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
        return e;
    }

    public static void setCatPassed(boolean z) {
        e = z;
    }

    public String getAppId() {
        return this.a;
    }

    public OTrackConfig getConfig() {
        if (OTrackConfig.DUMMY.equals(this.c)) {
            this.c = a(this.b);
        }
        return this.c;
    }

    public Context getContext() {
        return this.b;
    }
}
