package com.oplus.channel.server.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class ClientPackageUtils {
    private static final String CLIENT_SDK_VERSION = "cardwidget.support.client.version.code";
    public static final ClientPackageUtils INSTANCE = new ClientPackageUtils();
    public static final String TAG = "ClientPackageUtils";

    private ClientPackageUtils() {
    }

    @JvmStatic
    public static final String getClientSdkVersionCode(Context context, String packageName) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strValueOf = "0";
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(packageName, 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "packageManager.getApplic…ageManager.GET_META_DATA)");
            strValueOf = String.valueOf(applicationInfo.metaData.getInt(CLIENT_SDK_VERSION));
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            LogUtil.e(TAG, Intrinsics.stringPlus("getClientSdkVersionCode error : ", thA.getMessage()));
        }
        return strValueOf;
    }

    @JvmStatic
    public static final String getClientVersionCode(Context context, String packageName) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strValueOf = "0";
        try {
            strValueOf = String.valueOf(context.getPackageManager().getPackageInfo(packageName, 0).versionCode);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            LogUtil.e(TAG, Intrinsics.stringPlus("getClientVersionCode error : ", thA.getMessage()));
        }
        return strValueOf;
    }
}
