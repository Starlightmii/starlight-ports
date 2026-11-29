package com.oplus.thirdkit.sdk.diagnosis.switches.item;

import android.app.INotificationManager;
import android.app.OplusNotificationManager;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.net.NetworkPolicyManager;
import android.net.OplusNetworkingControlManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.text.TextUtils;
import androidx.view.e;
import com.google.gson.b;
import com.oplus.app.OPlusAccessControlManager;
import com.oplus.thirdkit.sdk.diagnosis.data.AppInfoData;
import com.oplus.thirdkit.sdk.diagnosis.data.AppInfoItem;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.DiagnosisResult;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.ErrorData;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import com.oplus.thirdkit.sdk.util.ActivityUtils;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import com.oplus.thirdkit.sdk.util.OplusTrackHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AppNotificationDiagnosis implements BaseDiagnosis {
    private static final String PKG_WECHAT = "com.tencent.mm";
    private static final int POLICY_ALLOW_MOBILEDATA_REJECT_WIFI = 2;
    private static final int POLICY_NONE = 0;
    private static final int POLICY_REJECT_ALL = 4;
    private static final int POLICY_REJECT_MOBILEDATA_ALLOW_WIFI = 1;
    private static final String SUGGEST_APP_BATTERY_USAGE = "t22150107";
    private static final String SUGGEST_APP_DATA_SAVING = "t22150109";
    private static final String SUGGEST_APP_DATA_USAGE = "t22150108";
    private static final String SUGGEST_APP_HIDE = "t22150106";
    private static final String SUGGEST_APP_NOTIFICATION_ENABLE = "t22150105";
    private static final String TAG = "AppNotificationDiagnosis";
    private static final Uri URI_POWER_CONTROL = Uri.parse("content://com.oplus.powermanager");
    private static AppNotificationDiagnosis sAppNotificationDiagnosis;
    private INotificationManager mInm = null;
    private NetworkPolicyManager mPolicyManager;

    private AppNotificationDiagnosis(Context context) {
    }

    private void appBatteryUsageStateDetect(List<AppInfoItem> list, Context context, DiagnosisResult diagnosisResult) throws Throwable {
        StringBuilder sb2;
        ArrayList arrayList = new ArrayList();
        ContentProviderClient contentProviderClient = null;
        try {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uri = URI_POWER_CONTROL;
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    try {
                        Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(uri.getAuthority(), "getPowerControlList", null, null);
                        ArrayList<String> stringArrayList = bundleCall.getStringArrayList("allow_list");
                        ArrayList<String> stringArrayList2 = bundleCall.getStringArrayList("prohibit_list");
                        for (AppInfoItem appInfoItem : list) {
                            if (appInfoItem != null) {
                                boolean z10 = false;
                                boolean z11 = (!PKG_WECHAT.equals(appInfoItem.getPkg()) || stringArrayList == null || stringArrayList.contains(appInfoItem.getPkg())) ? false : true;
                                if (stringArrayList2 != null && stringArrayList2.contains(appInfoItem.getPkg())) {
                                    z10 = true;
                                }
                                if (z11 || z10) {
                                    ErrorData errorData = new ErrorData();
                                    errorData.setErrorNo(SUGGEST_APP_BATTERY_USAGE);
                                    errorData.setRepairList(Constants.SWITCH_REPAIR_APP_BATTERY_USAGE);
                                    errorData.setErrorType(new b().j(new AppInfoData(appInfoItem.getPkg(), appInfoItem.getUid(), appInfoItem.getAppName())));
                                    arrayList.add(errorData);
                                }
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                        LogUtil.e(TAG, "appBatteryUsageStateDetect: " + e.getMessage());
                        if (contentProviderClient != null) {
                            try {
                                contentProviderClient.close();
                            } catch (Exception e10) {
                                e = e10;
                                sb2 = new StringBuilder("appBatteryUsageStateDetect: e=");
                                sb2.append(e.getMessage());
                                LogUtil.e(TAG, sb2.toString());
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                        if (contentProviderClient != null) {
                            try {
                                contentProviderClient.close();
                            } catch (Exception e11) {
                                LogUtil.e(TAG, "appBatteryUsageStateDetect: e=" + e11.getMessage());
                            }
                        }
                        throw th;
                    }
                }
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    try {
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    } catch (Exception e12) {
                        e = e12;
                        sb2 = new StringBuilder("appBatteryUsageStateDetect: e=");
                        sb2.append(e.getMessage());
                        LogUtil.e(TAG, sb2.toString());
                    }
                }
            } catch (Exception e13) {
                e = e13;
            }
            diagnosisResult.setErrors(arrayList);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void appBatteryUsageStateRepair(Context context, String str, List<RepairResult> list, AppInfoItem appInfoItem) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        if (!ActivityUtils.startPowerUse(context, appInfoItem.getPkg(), appInfoItem.getAppName())) {
            repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
    }

    private void appDataSavingStateDetect(List<AppInfoItem> list, Context context, DiagnosisResult diagnosisResult) {
        ArrayList arrayList = new ArrayList();
        if (this.mPolicyManager == null) {
            this.mPolicyManager = (NetworkPolicyManager) context.getSystemService(NetworkPolicyManager.class);
        }
        NetworkPolicyManager networkPolicyManager = this.mPolicyManager;
        if (networkPolicyManager == null) {
            diagnosisResult.setErrors(arrayList);
            return;
        }
        if (!networkPolicyManager.getRestrictBackground()) {
            diagnosisResult.setErrors(arrayList);
            return;
        }
        for (AppInfoItem appInfoItem : list) {
            if (appInfoItem != null && !TextUtils.isEmpty(appInfoItem.getPkg()) && (this.mPolicyManager.getUidPolicy(appInfoItem.getUid()) & 4) == 0) {
                ErrorData errorData = new ErrorData();
                errorData.setErrorNo(SUGGEST_APP_DATA_SAVING);
                errorData.setRepairList(Constants.SWITCH_REPAIR_APP_DATA_SAVING);
                errorData.setErrorType(new b().j(new AppInfoData(appInfoItem.getPkg(), appInfoItem.getUid(), appInfoItem.getAppName())));
                arrayList.add(errorData);
            }
        }
        diagnosisResult.setErrors(arrayList);
    }

    private void appDataSavingStateRepair(Context context, String str, List<RepairResult> list, AppInfoItem appInfoItem) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        if (!ActivityUtils.showDataUsageActivity(context, appInfoItem.getPkg(), appInfoItem.getUid())) {
            repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
    }

    private void appDataUsageStateDetect(List<AppInfoItem> list, Context context, DiagnosisResult diagnosisResult) {
        OplusNetworkingControlManager oplusNetworkingControlManager = OplusNetworkingControlManager.getOplusNetworkingControlManager();
        ArrayList arrayList = new ArrayList();
        for (AppInfoItem appInfoItem : list) {
            if (appInfoItem != null) {
                String pkg = appInfoItem.getPkg();
                try {
                    if ((oplusNetworkingControlManager.getUidPolicy(appInfoItem.getUid()) & 7) != 0 || isBackgroundNetworkReject(appInfoItem, context)) {
                        ErrorData errorData = new ErrorData();
                        errorData.setErrorNo(SUGGEST_APP_DATA_USAGE);
                        errorData.setRepairList(Constants.SWITCH_REPAIR_APP_DATA_USAGE);
                        errorData.setErrorType(new b().j(new AppInfoData(appInfoItem.getPkg(), appInfoItem.getUid(), appInfoItem.getAppName())));
                        arrayList.add(errorData);
                    }
                } catch (Exception e3) {
                    StringBuilder sbV = e.v("appDataUsageStateDetect: ", pkg, ", e:");
                    sbV.append(e3.getMessage());
                    LogUtil.e(TAG, sbV.toString());
                }
            }
        }
        diagnosisResult.setErrors(arrayList);
    }

    private void appDataUsageStateRepair(Context context, String str, List<RepairResult> list, AppInfoItem appInfoItem) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        if (!ActivityUtils.showDataUsageActivity(context, appInfoItem.getPkg(), appInfoItem.getUid())) {
            repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
    }

    private void appHideStateDetect(List<AppInfoItem> list, Context context, DiagnosisResult diagnosisResult) {
        Map accessControlAppsInfo = OPlusAccessControlManager.getInstance().getAccessControlAppsInfo("type_hide", OPlusAccessControlManager.USER_CURRENT);
        ArrayList arrayList = new ArrayList();
        for (AppInfoItem appInfoItem : list) {
            if (appInfoItem != null && !TextUtils.isEmpty(appInfoItem.getPkg())) {
                String pkg = appInfoItem.getPkg();
                if (accessControlAppsInfo != null && accessControlAppsInfo.containsKey(pkg)) {
                    ErrorData errorData = new ErrorData();
                    errorData.setErrorNo(SUGGEST_APP_HIDE);
                    errorData.setRepairList(Constants.SWITCH_REPAIR_APP_HIDE);
                    errorData.setErrorType(new b().j(new AppInfoData(appInfoItem.getPkg(), appInfoItem.getUid(), appInfoItem.getAppName())));
                    arrayList.add(errorData);
                }
            }
        }
        diagnosisResult.setErrors(arrayList);
    }

    private void appHideStateRepair(Context context, String str, List<RepairResult> list, AppInfoItem appInfoItem) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        if (!ActivityUtils.showAppHideActivity(context)) {
            repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
    }

    private void appNotificationEnableDetect(List<AppInfoItem> list, Context context, DiagnosisResult diagnosisResult) {
        OplusNotificationManager oplusNotificationManager = new OplusNotificationManager();
        ArrayList arrayList = new ArrayList();
        for (AppInfoItem appInfoItem : list) {
            if (appInfoItem != null) {
                try {
                    String pkg = appInfoItem.getPkg();
                    int uid = appInfoItem.getUid();
                    INotificationManager iNotificationManager = this.mInm;
                    boolean z10 = iNotificationManager != null && iNotificationManager.areNotificationsEnabledForPackage(pkg, uid);
                    boolean z11 = oplusNotificationManager.getAppVisibility(pkg, uid) != -1;
                    if (!z10 || !z11) {
                        ErrorData errorData = new ErrorData();
                        errorData.setErrorNo(SUGGEST_APP_NOTIFICATION_ENABLE);
                        errorData.setRepairList(Constants.SWITCH_REPAIR_APP_NOTIFICATION);
                        errorData.setErrorType(new b().j(new AppInfoData(appInfoItem.getPkg(), appInfoItem.getUid(), appInfoItem.getAppName())));
                        arrayList.add(errorData);
                    }
                } catch (RemoteException e3) {
                    LogUtil.e(TAG, "appNotificationEnableDetect:" + appInfoItem.getPkg() + ", e=" + e3.getMessage());
                } catch (Exception e10) {
                    LogUtil.e(TAG, "appNotificationEnableDetect:" + appInfoItem.getPkg() + ", e=" + e10.getMessage());
                }
            }
        }
        diagnosisResult.setErrors(arrayList);
    }

    private void appNotificationEnableRepair(Context context, String str, List<RepairResult> list, AppInfoItem appInfoItem) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        if (!ActivityUtils.showNotificationCenterAppInfoActivity(context, appInfoItem.getPkg(), appInfoItem.getUid())) {
            repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
    }

    public static synchronized AppNotificationDiagnosis getInstance(Context context) {
        try {
            if (sAppNotificationDiagnosis == null) {
                sAppNotificationDiagnosis = new AppNotificationDiagnosis(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sAppNotificationDiagnosis;
    }

    private boolean isBackgroundNetworkReject(AppInfoItem appInfoItem, Context context) {
        if (this.mPolicyManager == null) {
            this.mPolicyManager = (NetworkPolicyManager) context.getSystemService(NetworkPolicyManager.class);
        }
        NetworkPolicyManager networkPolicyManager = this.mPolicyManager;
        return (networkPolicyManager == null || (networkPolicyManager.getUidPolicy(appInfoItem.getUid()) & 1) == 0) ? false : true;
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void detect(Context context, String str, DiagnosisResult diagnosisResult) {
        LogUtil.d(TAG, "detect: for eventId:" + str);
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void init(Context context) {
        this.mInm = INotificationManager.Stub.asInterface(ServiceManager.getService("notification"));
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public boolean isItemSupport(Context context, String str) {
        return true;
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void repair(Context context, String str, List<RepairResult> list) {
        LogUtil.d(TAG, "repair: eventId:" + str);
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void detect(Context context, String str, DiagnosisResult diagnosisResult, List<AppInfoItem> list) throws Throwable {
        if (context == null || list == null) {
            LogUtil.e(TAG, "detect: context or data is null for eventId:" + str);
            return;
        }
        str.getClass();
        switch (str) {
            case "221505":
                appNotificationEnableDetect(list, context, diagnosisResult);
                break;
            case "221506":
                appHideStateDetect(list, context, diagnosisResult);
                break;
            case "221507":
                appBatteryUsageStateDetect(list, context, diagnosisResult);
                break;
            case "221508":
                appDataUsageStateDetect(list, context, diagnosisResult);
                break;
            case "221509":
                appDataSavingStateDetect(list, context, diagnosisResult);
                break;
            default:
                LogUtil.e(TAG, "detect: unknown detect:".concat(str));
                break;
        }
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void repair(Context context, String str, List<RepairResult> list, AppInfoItem appInfoItem) {
        LogUtil.d(TAG, "repair with app info, eventId:" + str);
        if (context == null || appInfoItem == null) {
            LogUtil.e(TAG, "repair: context or appInfo is null for eventId:" + str);
            return;
        }
        str.getClass();
        switch (str) {
            case "1505":
                appNotificationEnableRepair(context, str, list, appInfoItem);
                break;
            case "1506":
                appHideStateRepair(context, str, list, appInfoItem);
                break;
            case "1507":
                appBatteryUsageStateRepair(context, str, list, appInfoItem);
                break;
            case "1508":
                appDataUsageStateRepair(context, str, list, appInfoItem);
                break;
            case "1509":
                appDataSavingStateRepair(context, str, list, appInfoItem);
                break;
            default:
                LogUtil.e(TAG, "repair: unknown repairId:".concat(str));
                break;
        }
    }
}
