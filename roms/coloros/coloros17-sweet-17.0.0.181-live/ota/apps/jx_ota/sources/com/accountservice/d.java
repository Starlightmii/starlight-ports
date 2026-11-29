package com.accountservice;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.ApkInfoHelper;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f2984a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f2985b;

    public static final int b(Context context) {
        kotlin.jvm.internal.j.g(context, "context");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(a(context), 0);
            kotlin.jvm.internal.j.f(packageInfo, "manager.getPackageInfo(pkg, 0)");
            return packageInfo.versionCode;
        } catch (Exception e3) {
            AcLogUtil.e("AcApkUtils", "getAccountPkgVersion failed! exception: " + e3);
            return 0;
        }
    }

    public final boolean a(Context context, String str) {
        kotlin.jvm.internal.j.g(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            kotlin.jvm.internal.j.d(str);
            packageManager.getPackageInfo(str, 1);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final String a(Context context) {
        String packageNameNewAccountUserCenterXor8;
        kotlin.jvm.internal.j.g(context, "context");
        String str = f2985b;
        if (str != null) {
            return str;
        }
        Context appContext = context.getApplicationContext();
        kotlin.jvm.internal.j.f(appContext, "appContext");
        String strC = k.c(appContext);
        if (strC != null) {
            f2985b = strC;
            return strC;
        }
        ProviderInfo providerInfoResolveContentProvider = appContext.getPackageManager().resolveContentProvider("com.usercenter.authorities.provider.open", PackageManager.ComponentInfoFlags.of(0L));
        String str2 = providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.packageName : null;
        if (str2 != null) {
            f2985b = str2;
            return str2;
        }
        if (ApkInfoHelper.hasAPK(appContext, AcConstants.getPackageNameNewUserCenterXor8())) {
            packageNameNewAccountUserCenterXor8 = AcConstants.getPackageNameNewUserCenterXor8();
            kotlin.jvm.internal.j.f(packageNameNewAccountUserCenterXor8, "getPackageNameNewUserCenterXor8()");
        } else if (ApkInfoHelper.hasAPK(appContext, AcConstants.getHTPackageName())) {
            packageNameNewAccountUserCenterXor8 = AcConstants.getHTPackageName();
            kotlin.jvm.internal.j.f(packageNameNewAccountUserCenterXor8, "getHTPackageName()");
        } else if (ApkInfoHelper.hasAPK(appContext, AcConstants.getGreenPackageName())) {
            packageNameNewAccountUserCenterXor8 = AcConstants.getGreenPackageName();
            kotlin.jvm.internal.j.f(packageNameNewAccountUserCenterXor8, "getGreenPackageName()");
        } else {
            String PACKAGE_NAME_OPS_ACCOUNT = AcConstants.PACKAGE_NAME_OPUSERCENTER;
            if (ApkInfoHelper.hasAPK(appContext, PACKAGE_NAME_OPS_ACCOUNT)) {
                kotlin.jvm.internal.j.f(PACKAGE_NAME_OPS_ACCOUNT, "PACKAGE_NAME_OPUSERCENTER");
            } else {
                PACKAGE_NAME_OPS_ACCOUNT = AcConstants.PACKAGE_NAME_OPS_ACCOUNT;
                if (ApkInfoHelper.hasAPK(appContext, PACKAGE_NAME_OPS_ACCOUNT)) {
                    kotlin.jvm.internal.j.f(PACKAGE_NAME_OPS_ACCOUNT, "PACKAGE_NAME_OPS_ACCOUNT");
                } else if (ApkInfoHelper.hasAPK(appContext, AcConstants.getPackageNameNewAccountUserCenterXor8())) {
                    packageNameNewAccountUserCenterXor8 = AcConstants.getPackageNameNewAccountUserCenterXor8();
                    kotlin.jvm.internal.j.f(packageNameNewAccountUserCenterXor8, "getPackageNameNewAccountUserCenterXor8()");
                } else {
                    packageNameNewAccountUserCenterXor8 = "";
                }
            }
            packageNameNewAccountUserCenterXor8 = PACKAGE_NAME_OPS_ACCOUNT;
        }
        f2985b = packageNameNewAccountUserCenterXor8;
        return packageNameNewAccountUserCenterXor8;
    }
}
