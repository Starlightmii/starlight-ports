package com.platform.usercenter.common.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.platform.account.net.utils.b;
import com.platform.account.net.utils.d;
import com.platform.account.net.utils.e;

/* JADX INFO: loaded from: classes2.dex */
public class AcDeviceUtil {
    public static final String DEFAULT_REGION = "CN";
    public static final String TAG = "UCDeviceInfoUtil";

    private static String getAfterSaleRegion() {
        String str = AcSystemPropertyUtils.get(AcSystemInfoXor8Provider.regionMarkGreenOldSystemName(), "CN");
        return AreaHostServiceKt.OC.equalsIgnoreCase(str) ? "CN" : str;
    }

    public static String getRegionMark() {
        String str = AcSystemPropertyUtils.get(AcSystemInfoXor8Provider.regionMarkGreenSystemName(), "CN");
        if (TextUtils.isEmpty(str)) {
            return getAfterSaleRegion();
        }
        return AreaHostServiceKt.OC.equalsIgnoreCase(str) ? "CN" : str;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    public static boolean isExp(Context context) {
        boolean z10;
        boolean z11;
        int iG = b.g();
        String strL = b.l();
        boolean zIsRedExpOS = isRedExpOS();
        boolean z12 = true;
        if (iG > 18) {
            z11 = !"CN".equalsIgnoreCase(strL);
            z10 = false;
        } else {
            if (iG > 9) {
                PackageManager packageManager = context.getPackageManager();
                String str = e.f8420a;
                if (packageManager.hasSystemFeature(b.c("gxxg&~mz{agf&mpx")) || zIsRedExpOS) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                String str2 = e.f8420a;
                if ("US".equalsIgnoreCase(d.b(b.c("zg&gxxg&~mz{agf"), "")) || zIsRedExpOS) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            z11 = false;
        }
        if (!zIsRedExpOS && !z10 && !z11) {
            z12 = false;
        }
        AcLogUtil.d("UCDeviceInfoUtil", "isExp = " + z12 + ", isRedExp = " + zIsRedExpOS + ", isGreenOrOrangeExp = " + z10 + ", isRegionExp = " + z11);
        return z12;
    }

    public static boolean isOverseaOp(Context context) {
        return isRed(context) && isExp(context) && com.platform.account.net.utils.a.a(context, b.c(AccountHelper.OP_ACCOUNT_PACKAGE_NAME_XOR8)) >= 82800;
    }

    public static boolean isRed(Context context) {
        return b.o(context);
    }

    private static boolean isRedExpOS() {
        return "OverSeas".equalsIgnoreCase(d.b("persist.sys.oem.region", ""));
    }
}
