package com.accountservice;

import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.data.AcTokenHash;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static int a(Context context) {
        String strC = k.c(context);
        if (TextUtils.isEmpty(strC)) {
            AcLogUtil.e("AcAccountUtils", "isAccountChange ac pkg is old version, not support");
            return 0;
        }
        Bundle metaInfo = AcAppHelper.getMetaInfo(context, strC);
        if (metaInfo == null) {
            AcLogUtil.e("AcAccountUtils", "isAccountChange ac metadata is null");
            return 0;
        }
        if (TextUtils.isEmpty(metaInfo.getString(AcConstants.METADATA_LOGIN_REGISTER_SCENEID))) {
            AcLogUtil.e("AcAccountUtils", "isAccountChange uc version not support");
            return 0;
        }
        try {
            return Settings.System.getInt(context.getContentResolver(), RequestConstant.SETTING_KEY_ID_TOKEN_HASH);
        } catch (Exception e3) {
            StringBuilder sbA = g.a("getAccountIdTokenHash e: ");
            sbA.append(e3.getMessage());
            AcLogUtil.e("AcAccountUtils", sbA.toString());
            return 0;
        }
    }

    public static int b(Context context) {
        try {
            String strC = k.c(context);
            if (TextUtils.isEmpty(strC)) {
                AcLogUtil.e("AcAccountUtils", "ac pkg is old version, not support");
                return 0;
            }
            Bundle metaInfo = AcAppHelper.getMetaInfo(context, strC);
            if (metaInfo == null || AcConstants.METADATA_SUPPORT_SETTINGS_LOGIN.equals(metaInfo.getString(AcConstants.METADATA_SETTINGS_LOGIN_STATUS))) {
                return Settings.System.getInt(context.getContentResolver(), RequestConstant.SETTING_KEY_LOGIN);
            }
            AcLogUtil.e("AcAccountUtils", "isAccountLogin uc version not support");
            return 0;
        } catch (Throwable th) {
            AcLogUtil.e("AcAccountUtils", "get login status error: " + th);
            return 0;
        }
    }

    public static boolean c(Context context) {
        try {
            int iA = a(context);
            if (iA == 0) {
                AcLogUtil.i("AcAccountUtils", "isAccountChange ac version is not support");
                return false;
            }
            AcTokenHash acTokenHash = (AcTokenHash) AcRequestHelper.a(context, "settings_token_hash_file", "settings_token_hash_value", AcTokenHash.class, false);
            return (acTokenHash == null || acTokenHash.hash == iA) ? false : true;
        } catch (Exception e3) {
            StringBuilder sbA = g.a("isAccountChange e:");
            sbA.append(e3.getMessage());
            AcLogUtil.e("AcAccountUtils", sbA.toString());
            return false;
        }
    }
}
