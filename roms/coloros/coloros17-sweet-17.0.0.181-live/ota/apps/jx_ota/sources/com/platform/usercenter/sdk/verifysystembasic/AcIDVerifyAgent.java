package com.platform.usercenter.sdk.verifysystembasic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Messenger;
import androidx.annotation.Keep;
import bf.b;
import com.accountservice.c;
import com.accountservice.d;
import com.accountservice.l;
import com.platform.usercenter.account.ams.apis.beans.AcCheckUpgradeRequest;
import com.platform.usercenter.account.ams.apis.beans.AcCheckUpgradeResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.data.AcAppInfo;
import com.platform.usercenter.common.net.newnet.AcIdSdkNetManager;
import com.platform.usercenter.common.net.newnet.data.AcIdSdkNetResponse;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.sdk.AcCheckUpgradeUtil;
import com.platform.usercenter.sdk.verifysystembasic.AcIDVerifyAgent;
import com.platform.usercenter.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.platform.usercenter.sdk.verifysystembasic.data.AcInnerVerifyResultData;
import com.platform.usercenter.sdk.verifysystembasic.data.AcOperateType;
import com.platform.usercenter.sdk.verifysystembasic.data.AcVerifyResultData;
import com.platform.usercenter.sdk.verifysystembasic.data.VerifyBusinessParamConfig;
import com.platform.usercenter.sdk.verifysystembasic.data.VerifyParam;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcIDVerifyAgent implements AcIVerifyAgent {
    private static final String TAG = "AcVerifyAgent";

    private static AcVerifyResultData getResultCode(ResponseEnum responseEnum, String str) {
        AcVerifyResultData acVerifyResultData = new AcVerifyResultData();
        acVerifyResultData.setCode(responseEnum.getCode());
        acVerifyResultData.setMsg(responseEnum.getRemark());
        acVerifyResultData.setBusinessId(str);
        return acVerifyResultData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startVerifyForResult$0(Method method, Activity activity, VerifyParam verifyParam, VerifySysCallBack verifySysCallBack, Context context, AcIdSdkNetResponse acIdSdkNetResponse) {
        if (method == null) {
            AcLogUtil.w(TAG, "startVerifyForResult, method is null, not get intent ui.");
            startAccountOrCallbackNotSupport(activity, verifyParam, verifySysCallBack, context);
            return;
        }
        if (acIdSdkNetResponse != null && acIdSdkNetResponse.getCode() == -417006) {
            verifySysCallBack.callBack(getResultCode(ResponseEnum.DEVICE_NETWORK_NO_AVAILABLE, verifyParam.getBusinessId()));
            AcLogUtil.e(TAG, "startVerifyForResult no network");
            return;
        }
        if (acIdSdkNetResponse == null || !acIdSdkNetResponse.isSuccess() || acIdSdkNetResponse.getData() == null) {
            AcLogUtil.w(TAG, "startVerifyForResult, response error.");
            startAccountOrCallbackNotSupport(activity, verifyParam, verifySysCallBack, context);
            return;
        }
        boolean zIsNeedUpgrade = ((AcCheckUpgradeResponse) acIdSdkNetResponse.getData()).isNeedUpgrade();
        boolean zIsContainValidData = ((AcCheckUpgradeResponse) acIdSdkNetResponse.getData()).isContainValidData();
        AcLogUtil.d(TAG, "startVerifyForResult, isNeedUpgrade = " + zIsNeedUpgrade + ", isContainValidData = " + zIsContainValidData);
        if (!zIsNeedUpgrade || !zIsContainValidData) {
            startAccountOrCallbackNotSupport(activity, verifyParam, verifySysCallBack, context);
        } else {
            AcCheckUpgradeUtil.intentToUpgradeGuideActivity(method, activity, (AcCheckUpgradeResponse) acIdSdkNetResponse.getData());
            verifySysCallBack.callBack(getResultCode(ResponseEnum.VERIFY_NEED_UPGRADE_GUIDE, verifyParam.getBusinessId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startVerifyForResult$1(final Context context, final VerifyParam verifyParam, final Activity activity, final VerifySysCallBack verifySysCallBack) {
        final Method methodFindIntentUpgradeGuideMethod = AcCheckUpgradeUtil.findIntentUpgradeGuideMethod();
        AcIdSdkNetManager acIdSdkNetManager = AcIdSdkNetManager.getInstance(context);
        final AcIdSdkNetResponse acIdSdkNetResponseRetrofitCallSync = acIdSdkNetManager.retrofitCallSync(((l) acIdSdkNetManager.getAcNetRequestService(l.class)).a(verifyParam.getAppId(), verifyParam.getMk(), new AcCheckUpgradeRequest(AcCheckUpgradeUtil.TYPE_NORMAL)));
        AcThreadPoolUtils.runOnMainThread(new Runnable() { // from class: bf.a
            @Override // java.lang.Runnable
            public final void run() {
                AcIDVerifyAgent.lambda$startVerifyForResult$0(methodFindIntentUpgradeGuideMethod, activity, verifyParam, verifySysCallBack, context, acIdSdkNetResponseRetrofitCallSync);
            }
        });
    }

    private static void startAccountOrCallbackNotSupport(Activity activity, VerifyParam param, VerifySysCallBack callBack, Context context) {
        String strA = d.a(context);
        Intent intent = new Intent(AcConstants.getVerifyActionStr());
        intent.setPackage(strA);
        c cVar = c.f2980a;
        j.g(context, "context");
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, 65536) : null;
        Integer numValueOf = listQueryIntentActivities != null ? Integer.valueOf(listQueryIntentActivities.size()) : null;
        j.d(numValueOf);
        if (numValueOf.intValue() <= 0 || !c.a(context, strA)) {
            callBack.callBack(getResultCode(ResponseEnum.VERIFY_APP_VERSION_NOT_SUPPORT, param.getBusinessId()));
            AcLogUtil.e(TAG, "not supprot verify");
            return;
        }
        AcLogUtil.i(TAG, "startAccountApk");
        j.g(activity, "activity");
        j.g(callBack, "callBack");
        j.g(param, "param");
        c.f2981b = callBack;
        c.c = param;
        intent.putExtra(AcConstants.getExtraNameAppInfoXor8(), AcAppInfo.toJson(AcAppInfo.getAppInfo(activity)));
        String str = AcConstants.KEY_VERIFY_PARAM;
        VerifyBusinessParamConfig verifyBusinessParamConfigCreate = new VerifyBusinessParamConfig.Builder().addUserToken(param.getUserToken()).bizk(param.getMk()).bizs(param.getMs()).businessId(param.getBusinessId()).appId(param.getAppId()).processToken(param.getProcessToken()).ssoId(param.getSsoId()).requestCode(param.getRequestCode()).operateType(param.getOperateType()).create();
        j.f(verifyBusinessParamConfigCreate, "Builder()\n            .a…pe)\n            .create()");
        intent.putExtra(str, verifyBusinessParamConfigCreate);
        intent.putExtra(AcConstants.KEY_MESSENGER, new Messenger(c.d));
        intent.putExtra(AcConstants.KEY_EXTRA_CALLBACK_SENSE, param.getExtraCallbackScene());
        try {
            activity.startActivity(intent);
        } catch (Exception e3) {
            AcLogUtil.e("ApkInfoUtil", "startAccountApk", e3);
            AcInnerVerifyResultData acInnerVerifyResultData = new AcInnerVerifyResultData(AcConstants.VERIFY_RESULT_CODE_FAILED, e3.getMessage(), null, 4, null);
            String businessId = param.getBusinessId();
            String requestCode = param.getRequestCode();
            callBack.callBack(AcOperateType.VERIFY_TYPE.equalsIgnoreCase(param.getOperateType()) ? new AcVerifyResultData(ResponseEnum.VERIFY_RESULT_CODE_FAILED.getCode(), acInnerVerifyResultData.getMsg(), null, businessId, requestCode) : new AcVerifyResultData(ResponseEnum.COMPLETE_RESULT_CODE_FAILED.getCode(), acInnerVerifyResultData.getMsg(), null, businessId, requestCode));
        }
    }

    @Override // com.platform.usercenter.sdk.verifysystembasic.AcIVerifyAgent
    public int getVersionCode() {
        return 10401;
    }

    @Override // com.platform.usercenter.sdk.verifysystembasic.AcIVerifyAgent
    public String getVersionName() {
        return "1.4.1";
    }

    @Override // com.platform.usercenter.sdk.verifysystembasic.AcIVerifyAgent
    public void startVerifyForResult(Activity activity, VerifyParam verifyParam, VerifySysCallBack verifySysCallBack) {
        AcLogUtil.i(TAG, "startOperateVerify");
        AcThreadPoolUtils.runOnWorkerThread(new b(activity.getApplicationContext(), verifyParam, activity, verifySysCallBack, 0));
    }
}
