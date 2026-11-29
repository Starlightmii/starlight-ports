package com.oplus.channel.server.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class PullAliveServiceAboutUtil {
    public static final PullAliveServiceAboutUtil INSTANCE = new PullAliveServiceAboutUtil();
    private static final String PULL_ALIVE_SERVICE_ACTION = "oplus.cardwidget.action.PULL_ALIVE_SERVICE";
    private static final String PULL_ALIVE_SERVICE_NAME = "com.oplus.channel.client.service.PullAliveService";
    private static final int SDK_VERSION_Q = 29;
    public static final String TAG = "PullAliveServiceAboutUtil";

    private PullAliveServiceAboutUtil() {
    }

    @JvmStatic
    public static final boolean isLessThanVersionQ() {
        return false;
    }

    @JvmStatic
    public static final boolean isPullAliveServiceInstalled(Context context, String packageName) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            Intent intent = new Intent(PULL_ALIVE_SERVICE_ACTION);
            ComponentName componentName = new ComponentName(packageName, "com.oplus.channel.client.service.PullAliveService");
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "context.packageManager.q…IntentServices(intent, 0)");
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null && Intrinsics.areEqual(componentName, new ComponentName(serviceInfo.packageName, serviceInfo.name))) {
                    return true;
                }
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            LogUtil.w(TAG, "isPullAliveServiceInstalled e = [" + ((Object) thA.getMessage()) + ']');
        }
        return false;
    }
}
