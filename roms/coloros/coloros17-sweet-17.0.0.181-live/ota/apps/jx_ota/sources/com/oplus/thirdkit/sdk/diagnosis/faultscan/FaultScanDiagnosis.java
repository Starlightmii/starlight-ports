package com.oplus.thirdkit.sdk.diagnosis.faultscan;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import com.oplus.thirdkit.sdk.ThirdkitSDK;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.DiagnosisResult;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import com.oplus.thirdkit.sdk.util.OplusTrackHelper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FaultScanDiagnosis implements BaseDiagnosis {
    private static final String BUNDLE_KEY_CALLBACK = "callback";
    private static final String BUNDLE_KEY_UPDATE_DATA = "updateData";
    private static final String CALL_METHOD_GET_FAULT_DATA_TO_POSTMAN = "getFaultDataToPostman";
    private static final String CALL_METHOD_SUPPORT = "isFaultScanSupport";
    private static final String TAG = "FaultScanDiagnosis";
    private static FaultScanDiagnosis mFaultScanDiagnosis;

    public static synchronized FaultScanDiagnosis getInstance() {
        try {
            if (mFaultScanDiagnosis == null) {
                mFaultScanDiagnosis = new FaultScanDiagnosis();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mFaultScanDiagnosis;
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void detect(Context context, String str, DiagnosisResult diagnosisResult) {
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void init(Context context) {
        OplusTrackHelper.getInstance().init(context);
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public boolean isItemSupport(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(BUNDLE_KEY_UPDATE_DATA, true);
        Bundle bundleExecuteBundle = ThirdkitSDK.executeBundle(context, CALL_METHOD_SUPPORT, bundle);
        if (bundleExecuteBundle == null) {
            LogUtil.i(TAG, "isItemSupport: bundle null");
            return false;
        }
        if (bundleExecuteBundle.getBoolean(CALL_METHOD_SUPPORT, false)) {
            return true;
        }
        LogUtil.i(TAG, "isItemSupport: result false");
        return false;
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void repair(Context context, String str, List<RepairResult> list) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        Intent intent = new Intent("com.oplus.thirdkit.FAULT_SCAN_ACTIVITY");
        intent.addFlags(268435456);
        intent.putExtra(BUNDLE_KEY_UPDATE_DATA, false);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e3) {
            LogUtil.e(TAG, "repair: ActivityNotFoundException " + e3.getMessage());
            repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, null);
        list.add(repairResult);
    }

    public void detect(Context context, String str, Binder binder) {
        if (Constants.FAULT_SCAN_DETECTION.equals(str)) {
            Bundle bundle = new Bundle();
            bundle.putBinder(BUNDLE_KEY_CALLBACK, binder);
            ThirdkitSDK.execute(context, CALL_METHOD_GET_FAULT_DATA_TO_POSTMAN, bundle);
            OplusTrackHelper.getInstance().doUploadDetect(str, null);
        }
    }
}
