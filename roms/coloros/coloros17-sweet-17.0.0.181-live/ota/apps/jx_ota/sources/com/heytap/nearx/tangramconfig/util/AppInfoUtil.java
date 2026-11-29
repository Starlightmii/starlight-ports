package com.heytap.nearx.tangramconfig.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.SystemClock;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.device.SystemPropertyReflect;
import com.heytap.nearx.tangramconfig.kit.client.MspKitConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u000eJ\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/heytap/nearx/tangramconfig/util/AppInfoUtil;", "", "()V", "FBE", "", "RO_CRYPTO_TYPE", "TAG", "getAppName", "context", "Landroid/content/Context;", "getAppPkgInfo", "Landroid/content/pm/PackageInfo;", "packageName", "getLogEnable", "", "getMspAppInfo", "getMspAppVersionCode", "", "getPackageName", "inBootTime", "isFBEVersion", "isMcsKitAvailable", "isServiceAvailable", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AppInfoUtil {
    private static final String FBE = "file";
    private static final String RO_CRYPTO_TYPE = "ro.crypto.type";
    public static final AppInfoUtil INSTANCE = new AppInfoUtil();
    private static final String TAG = "AppInfoUtil";

    private AppInfoUtil() {
    }

    public final String getAppName(Context context) {
        j.g(context, "context");
        try {
            CharSequence applicationLabel = context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
            j.e(applicationLabel, "null cannot be cast to non-null type kotlin.String");
            return (String) applicationLabel;
        } catch (Throwable th) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String str = TAG;
            String message = th.getMessage();
            if (message == null) {
                message = "getPackageNameError";
            }
            logUtils.w(str, message, th, new Object[0]);
            return "0";
        }
    }

    public final PackageInfo getAppPkgInfo(Context context, String packageName) {
        j.g(context, "context");
        j.g(packageName, "packageName");
        try {
            return context.getPackageManager().getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException e3) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String str = TAG;
            String message = e3.getMessage();
            if (message == null) {
                message = "getAppPkgInfo";
            }
            logUtils.w(str, message, e3, new Object[0]);
            return null;
        }
    }

    public final boolean getLogEnable() {
        SystemPropertyReflect systemPropertyReflect = SystemPropertyReflect.INSTANCE;
        return Boolean.parseBoolean(systemPropertyReflect.get("persist.sys.assert.panic", "false")) || Boolean.parseBoolean(systemPropertyReflect.get("persist.sys.assert.enable", "false"));
    }

    public final PackageInfo getMspAppInfo(Context context) {
        j.g(context, "context");
        return isMcsKitAvailable(context) ? getAppPkgInfo(context, Constants.MCS_APP_PACK_NAME) : getAppPkgInfo(context, "com.heytap.htms");
    }

    public final int getMspAppVersionCode(Context context) {
        j.g(context, "context");
        PackageInfo mspAppInfo = getMspAppInfo(context);
        if (mspAppInfo != null) {
            return mspAppInfo.versionCode;
        }
        return 0;
    }

    public final String getPackageName(Context context) {
        j.g(context, "context");
        String str = "0";
        try {
            String packageName = context.getPackageName();
            j.f(packageName, "context.packageName");
            try {
                LogUtils.w$default(LogUtils.INSTANCE, TAG, "------ packageName : ".concat(packageName), null, new Object[0], 4, null);
                return packageName;
            } catch (Throwable th) {
                th = th;
                str = packageName;
                LogUtils logUtils = LogUtils.INSTANCE;
                String str2 = TAG;
                String message = th.getMessage();
                if (message == null) {
                    message = "getPackageNameError";
                }
                logUtils.w(str2, message, th, new Object[0]);
                return str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean inBootTime() {
        return SystemClock.elapsedRealtime() < 600000;
    }

    public final boolean isFBEVersion() {
        return FBE.equals(SystemProperty.INSTANCE.get(RO_CRYPTO_TYPE));
    }

    public final boolean isMcsKitAvailable(Context context) {
        j.g(context, "context");
        return !isServiceAvailable(context, "com.heytap.htms") && isServiceAvailable(context, Constants.MCS_APP_PACK_NAME);
    }

    public final boolean isServiceAvailable(Context context, String packageName) {
        j.g(context, "context");
        j.g(packageName, "packageName");
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(packageName, MspKitConstants.TARGET_SERVICE_CLASS));
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            j.f(listQueryIntentServices, "context.packageManager.q…IntentServices(intent, 0)");
            return listQueryIntentServices.isEmpty() ^ true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
