package com.platform.usercenter.account.ams.ipc;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.msp.v2.result.BaseAppError;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sf.b;
import sf.c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b \u0010!JK\u0010&\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\"2\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0$¢\u0006\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010+\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010,\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010)R\u0014\u0010-\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/ResultHelper;", "", "<init>", "()V", "Landroid/os/ResultReceiver;", "callback", "", CommandMessage.CODE, "", "msg", "Lkotlin/n;", "sendFailResult", "(Landroid/os/ResultReceiver;ILjava/lang/String;)V", "Landroid/os/Bundle;", "result", "sendSuccessResult", "(Landroid/os/ResultReceiver;Landroid/os/Bundle;)V", "getSuccessResult", "(Ljava/lang/String;)Landroid/os/Bundle;", "errorMsg", "getFailResult", "Landroid/content/Intent;", Constants.MessagerConstants.INTENT_KEY, "sendJumpAction", "(Landroid/os/ResultReceiver;Landroid/content/Intent;)V", "Lcom/platform/usercenter/account/ams/ipc/IAcSdkConfigInjector;", "configInjector", "setSdkConfigInjector", "(Lcom/platform/usercenter/account/ams/ipc/IAcSdkConfigInjector;)V", "sendResult", "(Landroid/os/ResultReceiver;ILandroid/os/Bundle;)V", ClientDataEntity.COL_DATA, "getJumpAction", "(Landroid/os/Bundle;)Landroid/content/Intent;", "Lkotlin/Function1;", BaseAppError.CODE_SUCCESS_INFO, "Lkotlin/Function2;", "error", "analyzeResult", "(ILandroid/os/Bundle;Lsf/b;Lsf/c;)V", "KEY_MSG", "Ljava/lang/String;", ResultHelper.KEY_RESULT, ResultHelper.KEY_INTENT, ResultHelper.KEY_RESULT_RECEIVER, ResultHelper.KEY_SDK_CONFIG, "sdkConfigInjector", "Lcom/platform/usercenter/account/ams/ipc/IAcSdkConfigInjector;", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ResultHelper {
    public static final ResultHelper INSTANCE = new ResultHelper();
    public static final String KEY_INTENT = "KEY_INTENT";
    public static final String KEY_MSG = "Message";
    public static final String KEY_RESULT = "KEY_RESULT";
    public static final String KEY_RESULT_RECEIVER = "KEY_RESULT_RECEIVER";
    public static final String KEY_SDK_CONFIG = "KEY_SDK_CONFIG";
    private static IAcSdkConfigInjector sdkConfigInjector;

    private ResultHelper() {
    }

    public static final Bundle getFailResult(String errorMsg) {
        j.g(errorMsg, "errorMsg");
        Bundle bundle = new Bundle();
        bundle.putString(KEY_MSG, errorMsg);
        return bundle;
    }

    public static final Bundle getSuccessResult(String result) {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_RESULT, result);
        return bundle;
    }

    public static final void sendFailResult(ResultReceiver callback, int code, String msg) {
        j.g(callback, "callback");
        j.g(msg, "msg");
        sendResult(callback, code, getFailResult(msg));
    }

    public static final void sendJumpAction(ResultReceiver callback, Intent intent) {
        j.g(callback, "callback");
        j.g(intent, "intent");
        String uri = intent.toUri(1);
        Bundle bundle = new Bundle();
        bundle.putString(KEY_INTENT, uri);
        sendResult(callback, InnerResponseConstant.CODE_START_ACTIVITY, bundle);
    }

    public static final void sendResult(ResultReceiver callback, int code, Bundle result) {
        String sdkConfigJson;
        j.g(callback, "callback");
        j.g(result, "result");
        IAcSdkConfigInjector iAcSdkConfigInjector = sdkConfigInjector;
        if (iAcSdkConfigInjector != null && (sdkConfigJson = iAcSdkConfigInjector.getSdkConfigJson()) != null && sdkConfigJson.length() != 0) {
            result.putString(KEY_SDK_CONFIG, sdkConfigJson);
        }
        callback.send(code, result);
    }

    public static final void sendSuccessResult(ResultReceiver callback, Bundle result) {
        j.g(callback, "callback");
        j.g(result, "result");
        sendResult(callback, ResponseEnum.SUCCESS.getCode(), result);
    }

    public static final void setSdkConfigInjector(IAcSdkConfigInjector configInjector) {
        j.g(configInjector, "configInjector");
        sdkConfigInjector = configInjector;
    }

    public final void analyzeResult(int code, Bundle result, b success, c error) {
        j.g(result, "result");
        j.g(success, "success");
        j.g(error, "error");
        if (code == ResponseEnum.SUCCESS.getCode()) {
            success.invoke(result);
            return;
        }
        String string = result.getString(KEY_MSG);
        if (string == null) {
            string = "none msg";
        }
        error.invoke(Integer.valueOf(code), string);
    }

    public final Intent getJumpAction(Bundle data) {
        j.g(data, "data");
        String string = data.getString(KEY_INTENT);
        if (string == null) {
            return null;
        }
        try {
            return Intent.parseUri(string, 1);
        } catch (Exception unused) {
            return null;
        }
    }
}
