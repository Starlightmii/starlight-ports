package com.oplus.thirdkit.sdk.diagnosis.switches.item;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.thirdkit.sdk.R;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.DiagnosisResult;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.ErrorData;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import com.oplus.thirdkit.sdk.diagnosis.switches.DiagnosisUtil;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import com.oplus.thirdkit.sdk.util.OplusTrackHelper;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class VideoBeautyDiagnosis implements BaseDiagnosis {
    private static final String AUTHORITY = "oplus.provider.settings.AppStateConfigProvider";
    private static final int BUNDLE_KEY_DEFAULT_VALUE = -1;
    private static final String BUNDLE_KEY_IS_OPEN = "isOpen";
    private static final String BUNDLE_KEY_PACKAGENAME = "packageName";
    private static final String EXTRA_RESULT = "result";
    private static final String KEY_IS_OPEN_DEFAULT = "-1";
    private static final String METHOD_GET_VIDEO_BEAUTY_STATUS = "get_video_beauty_config";
    private static final String METHOD_UPDATE_VIDEO_BEAUTY_STATUS = "update_video_beauty_config";
    private static final String SUGGEST = "t17060301";
    private static final String SWITCH_OPEN = "1";
    private static final String TAG = "VideoBeautyDiagnosis";
    private static final Uri VIDEO_BEAUTY_URI = Uri.parse("content://oplus.provider.settings.AppStateConfigProvider");
    private static VideoBeautyDiagnosis mVideoBeautyDiagnosis;
    private String mApp;

    public static synchronized VideoBeautyDiagnosis getInstance() {
        try {
            if (mVideoBeautyDiagnosis == null) {
                mVideoBeautyDiagnosis = new VideoBeautyDiagnosis();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mVideoBeautyDiagnosis;
    }

    private int getVideoBeautyConfig(Context context, String str) {
        Bundle bundleCall;
        Bundle bundle = new Bundle();
        bundle.putString(BUNDLE_KEY_PACKAGENAME, str);
        try {
            bundleCall = context.getContentResolver().call(VIDEO_BEAUTY_URI, METHOD_GET_VIDEO_BEAUTY_STATUS, "", bundle);
        } catch (IllegalArgumentException e3) {
            LogUtil.e(TAG, "getVideoBeautyConfig: " + e3.getMessage());
            bundleCall = null;
        }
        if (bundleCall == null) {
            return -1;
        }
        return Integer.parseInt(bundleCall.getString(BUNDLE_KEY_IS_OPEN, KEY_IS_OPEN_DEFAULT));
    }

    private int setVideoBeautyConfig(Context context, String str) {
        Bundle bundleCall;
        Bundle bundle = new Bundle();
        bundle.putString(BUNDLE_KEY_PACKAGENAME, str);
        bundle.putString(BUNDLE_KEY_IS_OPEN, SWITCH_OPEN);
        try {
            bundleCall = context.getContentResolver().call(VIDEO_BEAUTY_URI, METHOD_UPDATE_VIDEO_BEAUTY_STATUS, "", bundle);
        } catch (IllegalArgumentException e3) {
            LogUtil.e(TAG, "setVideoBeautyConfig: " + e3.getMessage());
            bundleCall = null;
        }
        if (bundleCall == null) {
            return -1;
        }
        return bundleCall.getInt(EXTRA_RESULT, -1);
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void detect(Context context, String str, DiagnosisResult diagnosisResult) {
        ErrorData errorData = new ErrorData(Constants.ERROR_NO_UNSUPPORTED);
        if (isItemSupport(context, str)) {
            int videoBeautyConfig = getVideoBeautyConfig(context, this.mApp);
            if (videoBeautyConfig == 0) {
                errorData.setErrorNo(SUGGEST);
                errorData.setRepairList(Constants.SWITCH_REPAIR_VIDEO_BEAUTY);
            } else if (videoBeautyConfig == 1) {
                errorData.setErrorNo(Constants.ERROR_NO_SWITCH_OPEN);
            } else {
                errorData.setErrorNo(Constants.ERROR_NO_UNSUPPORTED);
            }
            LogUtil.i(TAG, "detect: result = " + videoBeautyConfig);
        }
        OplusTrackHelper.getInstance().doUploadDetect(str, errorData);
        diagnosisResult.setErrors(Collections.singletonList(errorData));
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void init(Context context) {
        if (context != null) {
            this.mApp = context.getResources().getString(R.string.video_beauty_list);
        }
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public boolean isItemSupport(Context context, String str) {
        Bundle bundleCall;
        if (DiagnosisUtil.getPackageInfo(context, this.mApp) == null) {
            LogUtil.i(TAG, "package not found");
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString(BUNDLE_KEY_PACKAGENAME, this.mApp);
        try {
            bundleCall = context.getContentResolver().call(VIDEO_BEAUTY_URI, METHOD_GET_VIDEO_BEAUTY_STATUS, "", bundle);
        } catch (IllegalArgumentException e3) {
            LogUtil.e(TAG, "isItemSupport: " + e3.getMessage());
            bundleCall = null;
        }
        return bundleCall != null && bundleCall.containsKey(BUNDLE_KEY_IS_OPEN);
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void repair(Context context, String str, List<RepairResult> list) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        if (getVideoBeautyConfig(context, this.mApp) == 0) {
            int videoBeautyConfig = setVideoBeautyConfig(context, this.mApp);
            if (videoBeautyConfig != 1) {
                repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
            }
            LogUtil.i(TAG, "repair: result = " + videoBeautyConfig);
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
    }
}
