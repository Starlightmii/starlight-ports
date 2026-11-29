package com.oplus.thirdkit.sdk.diagnosis.switches.item;

import android.content.Context;
import androidx.view.e;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.DiagnosisResult;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.ErrorData;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import com.oplus.thirdkit.sdk.diagnosis.switches.DiagnosisUtil;
import com.oplus.thirdkit.sdk.util.ActivityUtils;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import com.oplus.thirdkit.sdk.util.OplusTrackHelper;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GlobalNotificationDiagnosis implements BaseDiagnosis {
    private static final String KEY_BANNER_SWITCH = "global_banner_switch_status";
    private static final String KEY_DEEP_SLEEP_SWITCH = "deepsleep_switch_state";
    private static final String KEY_KEYGUARD_NOTIFICATION_VISIBILITY = "keyguard_notification_visibility";
    private static final String KEY_QS_NO_DISTURB = "qs_no_disturb";
    private static final String SUGGEST_DEEP_SLEEP_DIS_NET_TYPE = "t22150102";
    private static final String SUGGEST_NOTIFICATION = "t22150101";
    private static final String SUGGEST_QS_NO_DISTURB = "t22150104";
    private static final String TAG = "GlobalNotificationDiagnosis";
    private static final int VALUE_ENABLED = 1;
    private static final int VALUE_KEYGUARD_NOTIFICATION_VISIBILITY_DISABLE = 3;
    private static GlobalNotificationDiagnosis sGlobalNotificationDiagnosis;

    public static synchronized GlobalNotificationDiagnosis getInstance() {
        try {
            if (sGlobalNotificationDiagnosis == null) {
                sGlobalNotificationDiagnosis = new GlobalNotificationDiagnosis();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sGlobalNotificationDiagnosis;
    }

    private int getIntForSecureSwitchState(Context context, String str, int i9) {
        return DiagnosisUtil.getIntFormSettingsProvider(context, str, i9, 1);
    }

    private boolean isKeyguardVisDisabled(Context context) {
        return getIntForSecureSwitchState(context, KEY_KEYGUARD_NOTIFICATION_VISIBILITY, 1) == 3;
    }

    private boolean setSwitchState(Context context, String str, int i9, int i10, int i11) {
        if (i9 != DiagnosisUtil.getIntFormSettingsProvider(context, str, i10, i11)) {
            DiagnosisUtil.putIntToSettingsProvider(context, str, i9, i11);
        }
        return i9 == DiagnosisUtil.getIntFormSettingsProvider(context, str, i10, i11);
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void detect(Context context, String str, DiagnosisResult diagnosisResult) {
        ErrorData errorData = new ErrorData();
        str.getClass();
        byte b4 = -1;
        switch (str.hashCode()) {
            case 1479145829:
                if (str.equals(Constants.SWITCH_DETECTION_NOTIFICATION)) {
                    b4 = 0;
                }
                break;
            case 1479145830:
                if (str.equals(Constants.SWITCH_DETECTION_DEEP_SLEEP)) {
                    b4 = 1;
                }
                break;
            case 1479145832:
                if (str.equals(Constants.SWITCH_DETECTION_QS_NO_DISTURB)) {
                    b4 = 2;
                }
                break;
        }
        switch (b4) {
            case 0:
                if (isKeyguardVisDisabled(context) || getIntForSecureSwitchState(context, KEY_BANNER_SWITCH, 1) != 1) {
                    errorData.setErrorNo(SUGGEST_NOTIFICATION);
                    errorData.setRepairList(Constants.SWITCH_REPAIR_NOTIFICATION);
                }
                break;
            case 1:
                if (getIntForSecureSwitchState(context, KEY_DEEP_SLEEP_SWITCH, 1) == 1) {
                    errorData.setErrorNo(SUGGEST_DEEP_SLEEP_DIS_NET_TYPE);
                    errorData.setRepairList(Constants.SWITCH_REPAIR_DEEP_SLEEP);
                }
                break;
            case 2:
                if (getIntForSecureSwitchState(context, KEY_QS_NO_DISTURB, 0) == 1) {
                    errorData.setErrorNo(SUGGEST_QS_NO_DISTURB);
                    errorData.setRepairList(Constants.SWITCH_REPAIR_QS_NO_DISTURB);
                }
                break;
            default:
                LogUtil.w(TAG, "detect: unknown eventId:".concat(str));
                break;
        }
        StringBuilder sbV = e.v(" detect eventId:", str, ", result:");
        sbV.append(diagnosisResult.getDiagResult());
        LogUtil.d(TAG, sbV.toString());
        OplusTrackHelper.getInstance().doUploadDetect(str, errorData);
        diagnosisResult.setErrors(Collections.singletonList(errorData));
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void init(Context context) {
        LogUtil.d(TAG, "init");
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public boolean isItemSupport(Context context, String str) {
        return true;
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void repair(Context context, String str, List<RepairResult> list) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        str.getClass();
        byte b4 = -1;
        switch (str.hashCode()) {
            case 1512229:
                if (str.equals(Constants.SWITCH_REPAIR_NOTIFICATION)) {
                    b4 = 0;
                }
                break;
            case 1512230:
                if (str.equals(Constants.SWITCH_REPAIR_DEEP_SLEEP)) {
                    b4 = 1;
                }
                break;
            case 1512232:
                if (str.equals(Constants.SWITCH_REPAIR_QS_NO_DISTURB)) {
                    b4 = 2;
                }
                break;
        }
        switch (b4) {
            case 0:
                if (!ActivityUtils.showNotificationCenterMainActivity(context)) {
                    repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
                }
                break;
            case 1:
                if (!ActivityUtils.showDeepSleepActivity(context)) {
                    repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
                }
                break;
            case 2:
                if (!setSwitchState(context, KEY_QS_NO_DISTURB, 0, 0, 1)) {
                    repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
                }
                break;
            default:
                LogUtil.w(TAG, "repair: unknown eventId:".concat(str));
                break;
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
        LogUtil.d(TAG, "repair eventId=" + str + ", result=" + repairResult.getResult());
    }
}
