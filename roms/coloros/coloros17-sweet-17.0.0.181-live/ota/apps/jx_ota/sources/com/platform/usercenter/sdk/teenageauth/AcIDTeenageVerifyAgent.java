package com.platform.usercenter.sdk.teenageauth;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Messenger;
import androidx.annotation.Keep;
import com.accountservice.b;
import com.accountservice.d;
import com.accountservice.l;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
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
import com.platform.usercenter.sdk.teenageauth.AcIDTeenageVerifyAgent;
import com.platform.usercenter.sdk.verifysystembasic.data.AcInnerVerifyResultData;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcIDTeenageVerifyAgent implements AcITeenageVerifyAgent {
    private static final String TAG = "AcTeenageVerifyAgent";

    private static AcApiResponse getCallBackResponse(ResponseEnum responseEnum) {
        return new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startTeenageVerifyForResult$0(Method method, Context context, String str, String str2, AcCallback acCallback, Context context2, AcIdSdkNetResponse acIdSdkNetResponse) {
        if (method == null) {
            AcLogUtil.w(TAG, "startTeenageVerifyForResult, method is null, not get intent ui.");
            startAccountOrCallbackNotSupport(context, str, str2, acCallback, context2);
            return;
        }
        if (acIdSdkNetResponse != null && acIdSdkNetResponse.getCode() == -417006) {
            acCallback.call(getCallBackResponse(ResponseEnum.DEVICE_NETWORK_NO_AVAILABLE));
            AcLogUtil.e(TAG, "startTeenageVerifyForResult no network");
            return;
        }
        if (acIdSdkNetResponse == null || !acIdSdkNetResponse.isSuccess() || acIdSdkNetResponse.getData() == null) {
            AcLogUtil.w(TAG, "startTeenageVerifyForResult, response error.");
            startAccountOrCallbackNotSupport(context, str, str2, acCallback, context2);
            return;
        }
        boolean zIsNeedUpgrade = ((AcCheckUpgradeResponse) acIdSdkNetResponse.getData()).isNeedUpgrade();
        boolean zIsContainValidData = ((AcCheckUpgradeResponse) acIdSdkNetResponse.getData()).isContainValidData();
        AcLogUtil.d(TAG, "startTeenageVerifyForResult, isNeedUpgrade = " + zIsNeedUpgrade + ", isContainValidData = " + zIsContainValidData);
        if (!zIsNeedUpgrade || !zIsContainValidData) {
            startAccountOrCallbackNotSupport(context, str, str2, acCallback, context2);
        } else {
            AcCheckUpgradeUtil.intentToUpgradeGuideActivity(method, context, (AcCheckUpgradeResponse) acIdSdkNetResponse.getData());
            acCallback.call(getCallBackResponse(ResponseEnum.TEENATE_VERIFY_NEED_UPGRADE_GUIDE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startTeenageVerifyForResult$1(final Context context, final Context context2, final String str, final String str2, final AcCallback acCallback) {
        final Method methodFindIntentUpgradeGuideMethod = AcCheckUpgradeUtil.findIntentUpgradeGuideMethod();
        AcIdSdkNetManager acIdSdkNetManager = AcIdSdkNetManager.getInstance(context);
        final AcIdSdkNetResponse acIdSdkNetResponseRetrofitCallSync = acIdSdkNetManager.retrofitCallSync(((l) acIdSdkNetManager.getAcNetRequestService(l.class)).a("", "", new AcCheckUpgradeRequest(AcCheckUpgradeUtil.TYPE_CHILD)));
        AcThreadPoolUtils.runOnMainThread(new Runnable() { // from class: af.a
            @Override // java.lang.Runnable
            public final void run() {
                AcIDTeenageVerifyAgent.lambda$startTeenageVerifyForResult$0(methodFindIntentUpgradeGuideMethod, context2, str, str2, acCallback, context, acIdSdkNetResponseRetrofitCallSync);
            }
        });
    }

    private static void startAccountOrCallbackNotSupport(Context activity, String app, String scene, AcCallback<AcApiResponse<AcTeenagerVerifyResult>> teenageCallback, Context context) {
        String strA = d.a(context);
        Intent intent = new Intent(AcConstants.getTeenageActionStr());
        intent.setPackage(strA);
        b bVar = b.f2976a;
        j.g(context, "context");
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, 65536) : null;
        Integer numValueOf = listQueryIntentActivities != null ? Integer.valueOf(listQueryIntentActivities.size()) : null;
        j.d(numValueOf);
        if (numValueOf.intValue() <= 0 || !b.a(context, strA)) {
            teenageCallback.call(getCallBackResponse(ResponseEnum.TEENATE_APP_VERSION_NOT_SUPPORT));
            AcLogUtil.e(TAG, "not supprot teenage verify");
            return;
        }
        AcLogUtil.i(TAG, "startTeenageVerifyForResult apk");
        j.g(activity, "activity");
        j.g(scene, "scene");
        j.g(app, "app");
        j.g(teenageCallback, "teenageCallback");
        b.f2977b = teenageCallback;
        intent.putExtra(AcConstants.KEY_MESSENGER, new Messenger(b.c));
        intent.putExtra(AcConstants.KEY_SCENE_PARAM, scene);
        intent.putExtra(AcConstants.KEY_PACKAGE_PARAM, app);
        intent.putExtra(AcConstants.getExtraNameAppInfoXor8(), AcAppInfo.toJson(AcAppInfo.getAppInfo(activity)));
        if (!(activity instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            activity.startActivity(intent);
        } catch (Exception e3) {
            AcLogUtil.e("ApkInfoUtil", "startAccountApkForTeenage", e3);
            teenageCallback.call(new AcApiResponse<>(ResponseEnum.TEENATE_VERIFY_RESULT_CODE_FAILED.getCode(), new AcInnerVerifyResultData(AcConstants.TEENAGE_VERIFY_RESULT_CODE_FAILED, e3.getMessage(), null, 4, null).getMsg(), new AcTeenagerVerifyResult("")));
        }
    }

    @Override // com.platform.usercenter.sdk.teenageauth.AcITeenageVerifyAgent
    public int getVersionCode() {
        return 10401;
    }

    @Override // com.platform.usercenter.sdk.teenageauth.AcITeenageVerifyAgent
    public String getVersionName() {
        return "1.4.1";
    }

    @Override // com.platform.usercenter.sdk.teenageauth.AcITeenageVerifyAgent
    public void startTeenageVerifyForResult(Context context, String str, String str2, AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback) {
        AcLogUtil.i(TAG, "startOperateVerify");
        AcThreadPoolUtils.runOnWorkerThread(new af.b(context.getApplicationContext(), context, str, str2, acCallback, 0));
    }
}
