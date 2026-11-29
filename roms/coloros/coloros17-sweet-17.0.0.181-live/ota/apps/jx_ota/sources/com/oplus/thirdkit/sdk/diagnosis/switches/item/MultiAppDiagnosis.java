package com.oplus.thirdkit.sdk.diagnosis.switches.item;

import android.content.Context;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.thirdkit.sdk.R;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.DiagnosisResult;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.ErrorData;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import com.oplus.thirdkit.sdk.diagnosis.switches.DiagnosisUtil;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import com.oplus.thirdkit.sdk.util.OplusTrackHelper;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MultiAppDiagnosis implements BaseDiagnosis {
    private static final String SUGGEST = "t17060101";
    private static final String TAG = "MultiAppDiagnosis";
    private static MultiAppDiagnosis mMultiAppDiagnosis;
    private int SWITCH_OPEN = 1;
    protected static final List<String> mAppsList = new LinkedList();
    protected static final List<String> mUsageSortList = new LinkedList();

    public MultiAppDiagnosis(Context context) {
        if (context != null) {
            List<String> list = mUsageSortList;
            list.clear();
            list.addAll(DiagnosisUtil.getAppsSortByUsage(context));
        }
    }

    public static synchronized MultiAppDiagnosis getInstance(Context context) {
        try {
            if (mMultiAppDiagnosis == null) {
                mMultiAppDiagnosis = new MultiAppDiagnosis(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return mMultiAppDiagnosis;
    }

    private List<String> getMultiAppClosedList(Context context) {
        LinkedList linkedList = new LinkedList();
        for (String str : context.getResources().getStringArray(R.array.multi_app_list)) {
            if (DiagnosisUtil.getPackageInfo(context, str) != null && !mAppsList.contains(str)) {
                linkedList.add(str);
                LogUtil.d(TAG, "getMultiAppClosedList add pkg = " + str);
            }
        }
        DiagnosisUtil.sortListByOrderList(linkedList, mUsageSortList);
        return linkedList;
    }

    private void setMultiAppStatus(String str) {
        OplusMultiAppManager.getInstance().setMultiAppStatus(str, this.SWITCH_OPEN);
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void detect(Context context, String str, DiagnosisResult diagnosisResult) {
        ErrorData errorData = new ErrorData(Constants.ERROR_NO_UNSUPPORTED);
        if (isItemSupport(context, str)) {
            List<String> multiAppClosedList = getMultiAppClosedList(context);
            errorData.setErrorNo(Constants.ERROR_NO_SWITCH_OPEN);
            if (!multiAppClosedList.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                boolean z10 = true;
                for (String str2 : multiAppClosedList) {
                    if (!z10) {
                        sb2.append("、");
                    }
                    sb2.append(DiagnosisUtil.loadLabel(context, str2));
                    LogUtil.d(TAG, "detect: " + str2);
                    z10 = false;
                }
                errorData.setErrorNo(SUGGEST);
                errorData.setParams(new String[]{sb2.toString()});
                errorData.setRepairList(Constants.SWITCH_REPAIR_MULTI_APP);
            }
        }
        OplusTrackHelper.getInstance().doUploadDetect(str, errorData);
        diagnosisResult.setErrors(Collections.singletonList(errorData));
    }

    public List<String> getCreatedMultiApp(Context context) {
        return OplusMultiAppManager.getInstance().getMultiAppList(0);
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void init(Context context) {
        if (context != null) {
            List<String> list = mAppsList;
            list.clear();
            list.addAll(getCreatedMultiApp(context));
        }
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public boolean isItemSupport(Context context, String str) {
        try {
            Class.forName("com.oplus.multiapp.OplusMultiAppManager");
            for (String str2 : context.getResources().getStringArray(R.array.multi_app_list)) {
                if (DiagnosisUtil.getPackageInfo(context, str2) != null) {
                    LogUtil.i(TAG, "isItemSupport: pkg exist");
                    return true;
                }
            }
            return false;
        } catch (ClassNotFoundException e3) {
            LogUtil.e(TAG, "isItemSupport: " + e3.getMessage());
            return false;
        }
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void repair(Context context, String str, List<RepairResult> list) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        List<String> multiAppClosedList = getMultiAppClosedList(context);
        if (!multiAppClosedList.isEmpty()) {
            boolean z10 = false;
            for (String str2 : multiAppClosedList) {
                setMultiAppStatus(str2);
                if (!getCreatedMultiApp(context).contains(str2)) {
                    z10 = true;
                }
                LogUtil.d(TAG, "repair: " + str2);
            }
            if (z10) {
                repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
            }
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
    }
}
