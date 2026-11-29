package com.oplus.thirdkit.sdk.diagnosis.switches.item;

import android.app.INotificationManager;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.RemoteException;
import android.os.ServiceManager;
import com.oplus.thirdkit.sdk.R;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.DiagnosisResult;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.ErrorData;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import com.oplus.thirdkit.sdk.diagnosis.switches.DiagnosisUtil;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import com.oplus.thirdkit.sdk.util.OplusTrackHelper;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationEnableDiagnosis implements BaseDiagnosis {
    private static final String TAG = "NotificationDiagnosis";
    private static NotificationEnableDiagnosis mNotificationEnableDiagnosis;
    private String SUGGEST = "t17010102";
    private static final INotificationManager inm = INotificationManager.Stub.asInterface(ServiceManager.getService("notification"));
    private static final List<Item> mAppsList = new LinkedList();
    private static final List<String> mUsageSortList = new LinkedList();
    private static final List<String> mIgnoreList = new LinkedList();

    public class Item {
        public String label;
        public String packageName;
        public int uid;

        public Item(String str, String str2, int i9) {
            this.packageName = str;
            this.label = str2;
            this.uid = i9;
        }
    }

    public NotificationEnableDiagnosis(Context context) {
        if (context != null) {
            List<String> list = mUsageSortList;
            list.clear();
            list.addAll(DiagnosisUtil.getAppsSortByUsage(context));
        }
    }

    private boolean canModifySwitch(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 4096);
            if (packageInfo == null) {
                return false;
            }
            String[] strArr = packageInfo.requestedPermissions;
            LogUtil.d(TAG, "permissions = " + Arrays.toString(strArr));
            return containsTar(strArr, "android.permission.POST_NOTIFICATIONS");
        } catch (PackageManager.NameNotFoundException e3) {
            throw new RuntimeException(e3);
        }
    }

    private boolean canShowBannerFlag(NotificationChannel notificationChannel) {
        if (notificationChannel != null) {
            return ((Boolean) DiagnosisUtil.reflectCallChannelExt(notificationChannel, "canShowBanner", "mOplusNotificationChannelExt", Boolean.FALSE, null, null)).booleanValue();
        }
        return false;
    }

    private boolean containsTar(String[] strArr, String str) {
        if (strArr == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return true;
            }
        }
        return false;
    }

    private NotificationChannel getChannel(INotificationManager iNotificationManager, String str, int i9, String str2, String str3) {
        try {
            return iNotificationManager.getNotificationChannelForPackage(str, i9, str2, str3, false);
        } catch (RemoteException | SecurityException e3) {
            LogUtil.e(TAG, "getChannel e:" + e3.getMessage());
            return null;
        }
    }

    public static synchronized NotificationEnableDiagnosis getInstance(Context context) {
        try {
            if (mNotificationEnableDiagnosis == null) {
                mNotificationEnableDiagnosis = new NotificationEnableDiagnosis(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return mNotificationEnableDiagnosis;
    }

    private List<Item> initAppsList(Context context) {
        boolean zAreNotificationsEnabledForPackage;
        LinkedList linkedList = new LinkedList();
        List<ResolveInfo> allLauncherApps = DiagnosisUtil.getAllLauncherApps(context, context.getPackageManager());
        List<String> list = mIgnoreList;
        list.clear();
        list.addAll(Arrays.asList(context.getResources().getStringArray(R.array.notification_ignore_list)));
        for (ResolveInfo resolveInfo : allLauncherApps) {
            ApplicationInfo applicationInfo = resolveInfo.activityInfo.applicationInfo;
            String str = applicationInfo.packageName;
            if (DiagnosisUtil.isSystemApp(applicationInfo)) {
                LogUtil.d(TAG, "initAppsList: isSystemApp : " + str);
            } else if (mIgnoreList.contains(str)) {
                LogUtil.d(TAG, "initAppsList: ignore pkg : " + str);
            } else {
                int i9 = resolveInfo.activityInfo.applicationInfo.uid;
                try {
                    zAreNotificationsEnabledForPackage = inm.areNotificationsEnabledForPackage(str, i9);
                } catch (RemoteException e3) {
                    LogUtil.e(TAG, "getAppsSwitchClosed error: " + e3.getMessage());
                    zAreNotificationsEnabledForPackage = true;
                }
                if (!zAreNotificationsEnabledForPackage && canModifySwitch(context, str) && DiagnosisUtil.getAppTargetSdkVersion(context, str) >= 26) {
                    linkedList.add(new Item(str, DiagnosisUtil.loadLabel(context, resolveInfo), i9));
                    LogUtil.d(TAG, "initAppsList: enabled " + str);
                }
            }
        }
        return linkedList;
    }

    private void setChannelState(INotificationManager iNotificationManager, String str, int i9, NotificationChannel notificationChannel, boolean z10, boolean z11) {
        int i10;
        if (notificationChannel != null) {
            if (z10) {
                i10 = canShowBannerFlag(notificationChannel) ? 4 : 3;
            } else {
                i10 = 0;
            }
            notificationChannel.setImportance(i10);
            notificationChannel.lockFields(4);
        }
        if (z11) {
            updateChannel(iNotificationManager, str, i9, notificationChannel);
        }
    }

    private void updateChannel(INotificationManager iNotificationManager, String str, int i9, NotificationChannel notificationChannel) {
        try {
            iNotificationManager.updateNotificationChannelForPackage(str, i9, notificationChannel);
        } catch (RemoteException e3) {
            LogUtil.e(TAG, "Error calling NoMan" + e3.getMessage());
        }
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void detect(Context context, String str, DiagnosisResult diagnosisResult) {
        ErrorData errorData = new ErrorData(Constants.ERROR_NO_UNSUPPORTED);
        if (isItemSupport(context, str)) {
            errorData.setErrorNo(Constants.ERROR_NO_SWITCH_OPEN);
            List<Item> list = mAppsList;
            DiagnosisUtil.sortItemListByOrder(list, mUsageSortList);
            if (!list.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                boolean z10 = true;
                for (Item item : list) {
                    if (!z10) {
                        sb2.append("、");
                    }
                    sb2.append(item.label);
                    LogUtil.d(TAG, "detect: " + item.packageName);
                    z10 = false;
                }
                errorData.setErrorNo(this.SUGGEST);
                errorData.setParams(new String[]{sb2.toString()});
                errorData.setRepairList(Constants.SWITCH_REPAIR_NOTIFICATION_APP);
            }
        }
        OplusTrackHelper.getInstance().doUploadDetect(str, errorData);
        diagnosisResult.setErrors(Collections.singletonList(errorData));
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void init(Context context) {
        if (context != null) {
            List<Item> list = mAppsList;
            list.clear();
            list.addAll(initAppsList(context));
        }
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public boolean isItemSupport(Context context, String str) {
        return inm != null;
    }

    @Override // com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis
    public void repair(Context context, String str, List<RepairResult> list) {
        RepairResult repairResult = new RepairResult(str, Constants.REPAIR_RESULT_SUCCESS);
        List<Item> list2 = mAppsList;
        if (!list2.isEmpty()) {
            boolean z10 = false;
            for (Item item : list2) {
                try {
                    INotificationManager iNotificationManager = inm;
                    iNotificationManager.setNotificationsEnabledForPackage(item.packageName, item.uid, true);
                    NotificationChannel channel = getChannel(iNotificationManager, item.packageName, item.uid, "miscellaneous", null);
                    if (channel != null) {
                        setChannelState(iNotificationManager, item.packageName, item.uid, channel, true, true);
                    }
                    if (!iNotificationManager.areNotificationsEnabledForPackage(item.packageName, item.uid)) {
                        z10 = true;
                    }
                    LogUtil.d(TAG, "repair: " + item.packageName);
                } catch (RemoteException e3) {
                    LogUtil.e(TAG, "startRepair has error = " + e3.getMessage());
                }
            }
            if (z10) {
                repairResult.setResult(Constants.REPAIR_RESULT_FAILED);
            }
        }
        OplusTrackHelper.getInstance().doUploadRepair(str, repairResult);
        list.add(repairResult);
    }
}
