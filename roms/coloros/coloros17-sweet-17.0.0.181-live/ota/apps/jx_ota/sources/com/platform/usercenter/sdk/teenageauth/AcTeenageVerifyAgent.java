package com.platform.usercenter.sdk.teenageauth;

import android.content.Context;
import androidx.annotation.Keep;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.common.constants.AcBaseConstants;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRefInvokeUtil;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcTeenageVerifyAgent {
    private static final String TAG = "AcTeenageVerifyAgent";
    private static volatile AcITeenageVerifyAgent sIDTeenageAgent;
    private static volatile AcITeenageVerifyAgent sOpenTeenageAgent;

    private static synchronized AcITeenageVerifyAgent getAgent(boolean z10) {
        try {
            AcLogUtil.e(TAG, "getOAuthAgent isOpen " + z10);
            if (z10) {
                if (sOpenTeenageAgent == null) {
                    sOpenTeenageAgent = (AcITeenageVerifyAgent) AcRefInvokeUtil.createObject(AcBaseConstants.OPEN_SDK_TEENAGE_VERIFY_AGENT_CLASS_NAME, AcITeenageVerifyAgent.class);
                }
                return sOpenTeenageAgent;
            }
            if (sIDTeenageAgent == null) {
                sIDTeenageAgent = (AcITeenageVerifyAgent) AcRefInvokeUtil.createObject(AcBaseConstants.ID_SDK_TEENAGE_VERIFY_AGENT_CLASS_NAME, AcITeenageVerifyAgent.class);
            }
            return sIDTeenageAgent;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void startTeenageVerifyForResult(Context context, String str, String str2, AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback) {
        startTeenageVerifyForResult(context, str, str2, acCallback, false);
    }

    public static void startTeenageVerifyForResult(Context context, String str, String str2, AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback, boolean z10) {
        AcLogUtil.i(TAG, "startOperateVerify");
        AcAppHelper.init(context);
        AcITeenageVerifyAgent agent = getAgent(z10);
        AcAppHelper.setSdkVersionData(agent.getVersionName(), agent.getVersionCode());
        agent.startTeenageVerifyForResult(context, str, str2, acCallback);
    }
}
