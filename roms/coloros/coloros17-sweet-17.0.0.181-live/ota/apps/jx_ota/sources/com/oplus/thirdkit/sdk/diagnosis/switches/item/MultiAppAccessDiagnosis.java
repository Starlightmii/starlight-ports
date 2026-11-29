package com.oplus.thirdkit.sdk.diagnosis.switches.item;

import android.content.Context;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.DiagnosisResult;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.ErrorData;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import com.oplus.thirdkit.sdk.diagnosis.switches.DiagnosisUtil;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import com.oplus.thirdkit.sdk.util.OplusTrackHelper;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MultiAppAccessDiagnosis extends MultiAppDiagnosis {
    private static final String SUGGEST = "t17060201";
    private static final String TAG = "MultiAppAccessDiagnosis";
    private static MultiAppAccessDiagnosis mMultiAppAccessDiagnosis;

    public MultiAppAccessDiagnosis(Context context) {
        super(context);
    }

    public static synchronized MultiAppAccessDiagnosis getInstance(Context context) {
        try {
            if (mMultiAppAccessDiagnosis == null) {
                mMultiAppAccessDiagnosis = new MultiAppAccessDiagnosis(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return mMultiAppAccessDiagnosis;
    }

    private int getMultiAppAccessSwitch(String str) {
        int i9 = 0;
        try {
            int iIntValue = ((Integer) OplusMultiAppManager.getInstance().getClass().getDeclaredMethod("getMultiAppAccessMode", String.class).invoke(OplusMultiAppManager.getInstance(), str)).intValue();
            try {
                if (!DiagnosisUtil.isSdkCritical()) {
                    return iIntValue;
                }
                LogUtil.d(TAG, "over 38 and mode:" + iIntValue);
                if (iIntValue == -10000) {
                    return 0;
                }
                if (iIntValue == 0) {
                    return 1;
                }
                return iIntValue;
            } catch (Exception e3) {
                e = e3;
                i9 = iIntValue;
                LogUtil.e(TAG, "getMultiAppSwitch: " + e.getMessage());
                return i9;
            }
        } catch (Exception e10) {
            e = e10;
        }
    }

    private void setMultiAppAccessSwitch(String str) {
        try {
            OplusMultiAppManager.getInstance().getClass().getDeclaredMethod("setMultiAppAccessMode", String.class, Integer.TYPE).invoke(OplusMultiAppManager.getInstance(), str, Integer.valueOf(DiagnosisUtil.isSdkCritical() ? Constants.ALWAYS_ASK_ACCESS_16_1 : 0));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e3) {
            LogUtil.e(TAG, "setMultiAppSwitch: " + e3.getMessage());
        }
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.MultiAppDiagnosis, com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void detect(Context context, String str, DiagnosisResult diagnosisResult) {
        ErrorData errorData = new ErrorData(Constants.ERROR_NO_UNSUPPORTED);
        if (isItemSupport(context, str)) {
            errorData.setErrorNo(Constants.ERROR_NO_SWITCH_CLOSE);
            List<String> list = MultiAppDiagnosis.mAppsList;
            if (!list.isEmpty()) {
                DiagnosisUtil.sortListByOrderList(list, MultiAppDiagnosis.mUsageSortList);
                StringBuilder sb2 = new StringBuilder();
                errorData.setErrorNo(Constants.ERROR_NO_SWITCH_OPEN);
                boolean z10 = true;
                boolean z11 = false;
                for (String str2 : list) {
                    int multiAppAccessSwitch = getMultiAppAccessSwitch(str2);
                    if (multiAppAccessSwitch != 0) {
                        if (!z10) {
                            sb2.append("、");
                        }
                        sb2.append(DiagnosisUtil.loadLabel(context, str2));
                        z11 = true;
                        z10 = false;
                    }
                    LogUtil.d(TAG, "detect: " + str2 + " ,mode = " + multiAppAccessSwitch);
                }
                if (z11) {
                    errorData.setRepairList(Constants.SWITCH_REPAIR_MULTI_APP_ACCESS);
                    errorData.setErrorNo(SUGGEST);
                    errorData.setParams(new String[]{sb2.toString()});
                }
            }
        }
        OplusTrackHelper.getInstance().doUploadDetect(str, errorData);
        diagnosisResult.setErrors(Collections.singletonList(errorData));
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.MultiAppDiagnosis, com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public boolean isItemSupport(Context context, String str) {
        try {
            Class.forName("com.oplus.multiapp.OplusMultiAppManager");
            return !MultiAppDiagnosis.mAppsList.isEmpty();
        } catch (ClassNotFoundException e3) {
            LogUtil.e(TAG, "isItemSupport: " + e3.getMessage());
            return false;
        }
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.MultiAppDiagnosis, com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void repair(Context context, String str, List<RepairResult> list) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        List<String> list2 = MultiAppDiagnosis.mAppsList;
        if (!list2.isEmpty()) {
            boolean z10 = false;
            for (String str2 : list2) {
                int multiAppAccessSwitch = getMultiAppAccessSwitch(str2);
                if (multiAppAccessSwitch != 0) {
                    setMultiAppAccessSwitch(str2);
                }
                int multiAppAccessSwitch2 = getMultiAppAccessSwitch(str2);
                if (multiAppAccessSwitch2 != 0) {
                    z10 = true;
                }
                LogUtil.d(TAG, "repair: " + str2 + " ,mode = " + multiAppAccessSwitch + " ,repairedMode = " + multiAppAccessSwitch2);
            }
            if (z10) {
                repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
            }
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
    }
}
