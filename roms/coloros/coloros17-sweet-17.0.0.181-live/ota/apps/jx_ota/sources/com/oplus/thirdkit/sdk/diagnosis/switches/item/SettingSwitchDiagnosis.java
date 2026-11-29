package com.oplus.thirdkit.sdk.diagnosis.switches.item;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.view.e;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.DiagnosisResult;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.ErrorData;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import com.oplus.thirdkit.sdk.diagnosis.switches.DiagnosisUtil;
import com.oplus.thirdkit.sdk.diagnosis.switches.list.ConfigListHelper;
import com.oplus.thirdkit.sdk.diagnosis.switches.list.SwitchBean;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import com.oplus.thirdkit.sdk.util.OplusTrackHelper;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SettingSwitchDiagnosis implements BaseDiagnosis {
    private static final String BADGE_TYPE = "badge_type_global";
    private static final String BRAND_RLM = "realme";
    private static final String ITEM_DEEP_SLEEP = "170107";
    private static final String TAG = "SettingSwitchDiagnosis";
    private static final String ZEN_MODE = "zen_mode";
    private static SettingSwitchDiagnosis mSettingSwitchDiagnosis;
    private ConfigListHelper mHelper;

    public static synchronized SettingSwitchDiagnosis getInstance() {
        try {
            if (mSettingSwitchDiagnosis == null) {
                mSettingSwitchDiagnosis = new SettingSwitchDiagnosis();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mSettingSwitchDiagnosis;
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void detect(Context context, String str, DiagnosisResult diagnosisResult) {
        ErrorData errorData = new ErrorData();
        for (SwitchBean switchBean : this.mHelper.getConfigList()) {
            if (str.equals(switchBean.detectId)) {
                int intFormSettingsProvider = DiagnosisUtil.getIntFormSettingsProvider(context, switchBean.key, -1, switchBean.dbType);
                StringBuilder sb2 = new StringBuilder("detect: ");
                sb2.append(switchBean.detectId);
                sb2.append(" ,exceptValue = ");
                e.A(sb2, switchBean.exceptValue, " ,mode = ", intFormSettingsProvider, " ,defaultValue = ");
                sb2.append(switchBean.defaultValue);
                LogUtil.d(TAG, sb2.toString());
                if (intFormSettingsProvider == -1) {
                    errorData.setErrorNo(switchBean.defaultValue);
                    if (!BADGE_TYPE.equals(switchBean.key)) {
                        errorData.setRepairList(switchBean.repairId);
                        break;
                    }
                    break;
                }
                errorData.setErrorNo(intFormSettingsProvider > 0 ? Constants.ERROR_NO_SWITCH_OPEN : Constants.ERROR_NO_SWITCH_CLOSE);
                if ((BADGE_TYPE.equals(switchBean.key) && intFormSettingsProvider == 0) || (!BADGE_TYPE.equals(switchBean.key) && switchBean.exceptValue != intFormSettingsProvider)) {
                    errorData.setErrorNo(switchBean.suggest);
                    errorData.setRepairList(switchBean.repairId);
                    break;
                }
            }
        }
        OplusTrackHelper.getInstance().doUploadDetect(str, errorData);
        diagnosisResult.setErrors(Collections.singletonList(errorData));
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void init(Context context) throws Throwable {
        if (context != null) {
            ConfigListHelper configListHelper = new ConfigListHelper();
            this.mHelper = configListHelper;
            configListHelper.init(context);
        }
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public boolean isItemSupport(Context context, String str) {
        return ("170107".equals(str) && BRAND_RLM.equals(Build.BRAND)) ? false : true;
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void repair(Context context, String str, List<RepairResult> list) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        for (SwitchBean switchBean : this.mHelper.getConfigList()) {
            if (str.equals(switchBean.repairId)) {
                int intFormSettingsProvider = DiagnosisUtil.getIntFormSettingsProvider(context, switchBean.key, -1, switchBean.dbType);
                if ((!BADGE_TYPE.equals(switchBean.key) || intFormSettingsProvider != 0) && (BADGE_TYPE.equals(switchBean.key) || switchBean.exceptValue == intFormSettingsProvider)) {
                    break;
                }
                if (!ZEN_MODE.equals(switchBean.key)) {
                    DiagnosisUtil.putIntToSettingsProvider(context, switchBean.key, switchBean.exceptValue, switchBean.dbType);
                    int intFormSettingsProvider2 = DiagnosisUtil.getIntFormSettingsProvider(context, switchBean.key, -1, switchBean.dbType);
                    if (switchBean.exceptValue != intFormSettingsProvider2) {
                        repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
                    }
                    StringBuilder sb2 = new StringBuilder("repair: ");
                    sb2.append(switchBean.detectId);
                    sb2.append(" ,exceptValue = ");
                    e.A(sb2, switchBean.exceptValue, " ,mode = ", intFormSettingsProvider, " ,repairedMode = ");
                    sb2.append(intFormSettingsProvider2);
                    LogUtil.d(TAG, sb2.toString());
                    break;
                }
                NotificationManager.from(context).setZenMode(switchBean.exceptValue, null, TAG);
            }
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
    }
}
