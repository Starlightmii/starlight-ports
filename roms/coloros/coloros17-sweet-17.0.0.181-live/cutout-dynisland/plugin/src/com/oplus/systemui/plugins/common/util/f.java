package com.oplus.systemui.plugins.common.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final boolean a(Context context, Intent intent) {
        Object objA;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ComponentName component = intent.getComponent();
        String packageName = component != null ? component.getPackageName() : null;
        PackageManager packageManager = context.getPackageManager();
        boolean z2 = false;
        if (packageName != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 4224);
                String[] strArr = packageInfo.requestedPermissions;
                if (strArr == null) {
                    z = false;
                    break;
                }
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    }
                    if (Intrinsics.areEqual(strArr[i], "com.oplus.systemui.permission.LIVE_ALERT_SERVICE")) {
                        z = true;
                        break;
                    }
                    i++;
                }
                try {
                    o.d("StatusBar", "PermissionUtil", "checkLiveAlertServicePermission servicePermission=" + z, null, 8);
                    if (z) {
                        z2 = z;
                    } else {
                        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                        Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
                        if (bundle != null && bundle.getInt("livealert.immersive.card") == 1) {
                            z2 = true;
                        }
                        o.d("StatusBar", "TAG", "checkLiveAlertServicePermission Metadata=" + z2, null, 8);
                    }
                    objA = Unit.a;
                } catch (Throwable th) {
                    th = th;
                    z2 = z;
                    objA = kotlin.b.a(th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.a(objA) != null) {
                o.j("StatusBar", "PermissionUtil", packageName.concat(" is not found"), 8);
            }
        }
        return z2;
    }
}
