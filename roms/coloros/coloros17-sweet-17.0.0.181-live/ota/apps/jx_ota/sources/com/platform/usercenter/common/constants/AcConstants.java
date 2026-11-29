package com.platform.usercenter.common.constants;

import androidx.annotation.Keep;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.platform.usercenter.common.util.AcCommonXor8Provider;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcConstants {
    public static final String ID_SDK_TYPE = "ID_SDK";
    public static final String KEY_EXTRA_CALLBACK_SENSE = "KEY_EXTRA_CALLBACK_SENSE";
    public static final String OP_BRAND = "5836b6c1f251363d1ebc8e1c2e1fb9b9";
    private static final String PROVIDER_USERCENTER_ACCOUNT_LOGOUT_XOR8 = "kge&gxxg&}{mzkmf|mz&ikkg}f|Wdgog}|";
    public static final String SP_COMMON = "sdkCommonSp";
    public static final String SP_KEY_SDK_CONFIG = "SP_KEY_SDK_CONFIG";
    public static final String SP_LOGGED = "spLogged";
    public static final String PACKAGE_NAME_OPUSERCENTER = getPackageNameOPUsercenterXor8();
    public static final String PACKAGE_NAME_OPS_ACCOUNT = getPackageNameOPSUserCenterXor8();
    public static final String ACTION_USERCENTER_ACCOUNT_LOGOUT = AcCommonXor8Provider.getNormalStrByDecryptXOR8("kge&`mq|ix&}{mzkmf|mz&ikkg}f|Wdgog}|");
    public static String VERIFY_RESULT_CODE_SUCCESS = "VERIFY_RESULT_CODE_SUCCESS";
    public static String VERIFY_RESULT_CODE_FAILED = "VERIFY_RESULT_CODE_FAILED";
    public static String VERIFY_RESULT_CODE_CANCEL = "VERIFY_RESULT_CODE_CANCEL";
    public static String TEENAGE_VERIFY_RESULT_CODE_SUCCESS = "TEENAGE_VERIFY_RESULT_CODE_SUCCESS";
    public static String TEENAGE_VERIFY_RESULT_CODE_FAILED = "TEENAGE_VERIFY_RESULT_CODE_FAILED";
    public static String TEENAGE_VERIFY_RESULT_CODE_CANCEL = "TEENAGE_VERIFY_RESULT_CODE_CANCEL";
    public static String COMPLETE_RESULT_CODE_SUCCESS = "COMPLETE_RESULT_CODE_SUCCESS";
    public static String COMPLETE_RESULT_CODE_FAILED = "COMPLETE_RESULT_CODE_FAILED";
    public static String COMPLETE_RESULT_CODE_CANCEL = "COMPLETE_RESULT_CODE_CANCEL";
    public static String COMPLETE_RESULT_CODE_EXIST = "COMPLETE_RESULT_CODE_EXIST";
    public static String KEY_VERIFY_PARAM = "key_verify_param";
    public static String KEY_MESSENGER = "key_messenger";
    public static String KEY_REQUEST_INTENT_EXTRA_VERIFY_RESULT = "KEY_REQUEST_INTENT_EXTRA_VERIFY_RESULT";
    public static String METADATA_SETTINGS_LOGIN_STATUS = "is_support_settings_login_status";
    public static String METADATA_SUPPORT_SETTINGS_LOGIN = "support";
    public static String METADATA_LOGIN_REGISTER_SCENEID = "account.client.login.register.sceneid";
    public static String KEY_SCENE_PARAM = "KEY_SCENE_PARAM";
    public static String KEY_PACKAGE_PARAM = "KEY_PACKAGE_PARAM";

    public static String getExtraNameAppInfoXor8() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8("mp|ziWik|agfWixxafngWcmq");
    }

    public static String getGreenPackageName() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8("kge&gxxg&}{mzkmf|mz");
    }

    public static String getHTPackageName() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8("kge&`mq|ix&}{mzkmf|mz");
    }

    public static String getPackageNameNewAccountUserCenterXor8() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8("kge&gxd}{&ikkg}f|");
    }

    public static String getPackageNameNewUserCenterXor8() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8("kge&gxd}{&~ax");
    }

    public static String getPackageNameOPSUserCenterXor8() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8(AccountHelper.OP_ACCOUNT_PACKAGE_NAME_XOR8);
    }

    public static String getPackageNameOPUsercenterXor8() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8("kge&`mq|ix&~ax");
    }

    public static String getProviderNameAppCodXor8() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8("ixxKglm");
    }

    public static String getProviderSecreXor8() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8("{mkzmCmq");
    }

    public static String getProviderUsercenterAccountLogoutXor8() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8(PROVIDER_USERCENTER_ACCOUNT_LOGOUT_XOR8);
    }

    public static String getTeenageActionStr() {
        return "com.platform.usercenter.activity.teenageauth";
    }

    public static String getVerifyActionStr() {
        return AcCommonXor8Provider.getNormalStrByDecryptXOR8("kge&xdi|ngze&}{mzkmf|mz&{inm&kgf|iafmz");
    }
}
