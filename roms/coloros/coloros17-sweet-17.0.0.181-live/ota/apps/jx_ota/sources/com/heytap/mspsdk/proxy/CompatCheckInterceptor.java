package com.heytap.mspsdk.proxy;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.view.e;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.core.MspCoreState;
import com.heytap.mspsdk.core.SdkRunTime;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.guide.IMspCoreInstaller;
import com.heytap.mspsdk.interceptor.Chain;
import com.heytap.mspsdk.interceptor.Interceptor;
import com.heytap.mspsdk.log.MspLog;

/* JADX INFO: loaded from: classes.dex */
public class CompatCheckInterceptor implements Interceptor<InvokeRequest, Object> {
    private static final String TAG = "CompatCheckInterceptor";

    private boolean checkGuideAbilityAndExec(MspCoreState mspCoreState, Pair<String, String> pair) {
        Class<?> cls;
        Exception e3;
        if (!mspCoreState.isMspAPK()) {
            MspLog.e(TAG, "MspCoreInstaller dos not exist");
            return false;
        }
        try {
            cls = Class.forName("com.heytap.mspsdk.guide.MspCoreInstaller");
            try {
                Object objInvoke = cls.getMethod("getInstance", null).invoke(cls, null);
                if (objInvoke instanceof IMspCoreInstaller) {
                    ((IMspCoreInstaller) objInvoke).showDownloadGuide(SdkRunTime.getInstance().getContext(), pair);
                } else {
                    MspLog.e(TAG, "object is not IMspCoreInstaller");
                }
            } catch (Exception e10) {
                e3 = e10;
                e3.printStackTrace();
                MspLog.e(TAG, e3);
            }
        } catch (Exception e11) {
            cls = null;
            e3 = e11;
        }
        if (cls != null) {
            return true;
        }
        MspLog.e(TAG, "MspCoreInstaller dos not exist");
        return false;
    }

    private void checkVersionCompat(Bundle bundle, MspCoreState mspCoreState) {
        Pair<String, String> pair;
        String string;
        int i9;
        int i10 = -1;
        if (bundle != null) {
            String string2 = bundle.getString(Constants.BUNDLE_KEY_MSP_SDK_RETENTION_TITLE);
            String string3 = bundle.getString(Constants.BUNDLE_KEY_MSP_SDK_RETENTION_CONTENT);
            pair = (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) ? null : new Pair<>(string2, string3);
            i10 = bundle.getInt(Constants.BUNDLE_KEY_SHOW_DOWNLOAD_MSP_GUIDE, -1);
        } else {
            pair = null;
        }
        if (!mspCoreState.isInstalled()) {
            MspLog.iIgnore(TAG, "msp app no exist, showDownloadGuide = " + i10);
            if (i10 == 1 && checkGuideAbilityAndExec(mspCoreState, pair)) {
                throw new MspSdkException(2000, MspSdkCode.EXCEPTION_MSG_2000_DOWN_APP);
            }
            if (i10 == 1) {
                throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK, MspSdkCode.EXCEPTION_MSG_2006_NO_EXIST_GUIDE_SDK);
            }
            throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2005_NOT_INSTALL_MSP, MspSdkCode.EXCEPTION_MSG_2005_NOT_INSTALL_MSP);
        }
        if (bundle != null) {
            i9 = bundle.getInt(Constants.BUNDLE_KEY_APP_MIN_VERSIONCODE);
            string = bundle.getString(Constants.BUNDLE_KEY_MSP_SDK_KIT_NAME);
        } else {
            string = null;
            i9 = 0;
        }
        if (bundle == null) {
            throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2004_IPC_BUNDLE_NULL, MspSdkCode.EXCEPTION_MSG_2004_IPC_BUNDLE_NULL);
        }
        if (i9 == 0) {
            throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2002_MISS_MSP_APP_MIN_VERSION, MspSdkCode.EXCEPTION_MSG_2002_MISS_MSP_APP_MIN_VERSION);
        }
        if (TextUtils.isEmpty(string)) {
            throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME, MspSdkCode.EXCEPTION_MSG_2003_MISS_SDK_KIT_NAME);
        }
        boolean zIsMspCoreAbove2Dot0 = mspCoreState.isMspCoreAbove2Dot0();
        boolean z10 = !zIsMspCoreAbove2Dot0;
        boolean z11 = i9 > mspCoreState.versionCode();
        if (!zIsMspCoreAbove2Dot0 || z11) {
            StringBuilder sbR = e.r(i9, "need download the newest app, [appMinVersionCode,versionCode] is [", ",");
            sbR.append(mspCoreState.versionCode());
            sbR.append("], showDownloadGuide = ");
            sbR.append(i10);
            sbR.append(", isMspCoreBelow2Dot0 = ");
            sbR.append(z10);
            sbR.append(", versionCodeIsNotMatched = ");
            sbR.append(z11);
            MspLog.iIgnore(TAG, sbR.toString());
            if (i10 == 1 && checkGuideAbilityAndExec(mspCoreState, pair)) {
                throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP, MspSdkCode.EXCEPTION_MSG_2001_DOWN_APP);
            }
            if (i10 == 1) {
                throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK, MspSdkCode.EXCEPTION_MSG_2006_NO_EXIST_GUIDE_SDK);
            }
            throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2005_NOT_INSTALL_MSP, MspSdkCode.EXCEPTION_MSG_2005_NOT_INSTALL_MSP);
        }
    }

    @Override // com.heytap.mspsdk.interceptor.Interceptor
    public Object intercept(Chain<InvokeRequest, Object> chain) {
        InvokeRequest invokeRequestRequest = chain.request();
        invokeRequestRequest.putTimeRecorder("compatStart");
        invokeRequestRequest.listener.onCheckMspVersionStart();
        checkVersionCompat(invokeRequestRequest.bundle, invokeRequestRequest.mspCoreState);
        invokeRequestRequest.listener.onCheckMspVersionEnd();
        invokeRequestRequest.putTimeRecorder("compatProceedStart");
        return chain.proceed(invokeRequestRequest);
    }
}
