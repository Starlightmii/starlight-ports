package com.oplus.thirdkit.sdk.diagnosis;

import android.content.Context;
import android.os.Binder;
import com.oplus.thirdkit.sdk.R;
import com.oplus.thirdkit.sdk.diagnosis.data.AppInfoItem;
import com.oplus.thirdkit.sdk.diagnosis.faultscan.FaultScanDiagnosis;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.DiagnosisResult;
import com.oplus.thirdkit.sdk.diagnosis.resultBean.RepairResult;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.AppNotificationDiagnosis;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.BaseDiagnosis;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.GlobalNotificationDiagnosis;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.MultiAppAccessDiagnosis;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.MultiAppDiagnosis;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.NotificationEnableDiagnosis;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.SettingSwitchDiagnosis;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.VideoBeautyDiagnosis;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import com.oplus.thirdkit.sdk.util.OplusTrackHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DiagnosisManager {
    private static final String TAG = "DetectionSwitch";

    public static void detect(Context context, List<DiagnosisResult> list, String str) {
        handleDetection(context, list, str, null);
    }

    public static void detectByCallback(Context context, String str, Binder binder) {
        if (context == null) {
            LogUtil.e(TAG, "detectByCallback: context null error");
            return;
        }
        FaultScanDiagnosis faultScanDiagnosis = FaultScanDiagnosis.getInstance();
        if (faultScanDiagnosis != null) {
            faultScanDiagnosis.detect(context, str, binder);
        }
    }

    private static boolean executeDetection(Context context, String str, DiagnosisResult diagnosisResult, List<AppInfoItem> list) {
        BaseDiagnosis item = getItem(context, str);
        if (item == null) {
            LogUtil.i(TAG, "no diagnosis item found for eventId: " + str);
            return false;
        }
        if (list != null) {
            item.detect(context, str, diagnosisResult, list);
            return true;
        }
        item.detect(context, str, diagnosisResult);
        return true;
    }

    public static List<String> getAllSupportItem(Context context) {
        if (context == null) {
            LogUtil.i(TAG, "getAllSupportItem: context null");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(R.array.switch_diagnosis_list);
        if (stringArray != null && stringArray.length > 0) {
            for (String str : stringArray) {
                if (isItemSupport(context, str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    private static BaseDiagnosis getItem(Context context, String str) {
        BaseDiagnosis globalNotificationDiagnosis;
        OplusTrackHelper.getInstance().init(context);
        str.getClass();
        switch (str) {
            case "1501":
            case "1502":
            case "1504":
            case "221501":
            case "221502":
            case "221504":
                globalNotificationDiagnosis = GlobalNotificationDiagnosis.getInstance();
                break;
            case "1503":
            case "1702":
            case "1703":
            case "1704":
            case "1705":
            case "1706":
            case "170105":
            case "170106":
            case "170107":
            case "170108":
            case "170502":
            case "221503":
                globalNotificationDiagnosis = SettingSwitchDiagnosis.getInstance();
                break;
            case "1505":
            case "1506":
            case "1507":
            case "1508":
            case "1509":
            case "221505":
            case "221506":
            case "221507":
            case "221508":
            case "221509":
                globalNotificationDiagnosis = AppNotificationDiagnosis.getInstance(context);
                break;
            case "1701":
            case "170101":
                globalNotificationDiagnosis = NotificationEnableDiagnosis.getInstance(context);
                break;
            case "1707":
            case "170601":
                globalNotificationDiagnosis = MultiAppDiagnosis.getInstance(context);
                break;
            case "1708":
            case "170602":
                globalNotificationDiagnosis = MultiAppAccessDiagnosis.getInstance(context);
                break;
            case "1709":
            case "170603":
                globalNotificationDiagnosis = VideoBeautyDiagnosis.getInstance();
                break;
            case "1710":
            case "020205":
                globalNotificationDiagnosis = FaultScanDiagnosis.getInstance();
                break;
            default:
                LogUtil.i(TAG, "getDiagnosisItem: error eventId ".concat(str));
                globalNotificationDiagnosis = null;
                break;
        }
        if (globalNotificationDiagnosis != null) {
            LogUtil.i(TAG, "init item".concat(globalNotificationDiagnosis.getClass().getSimpleName()));
            globalNotificationDiagnosis.init(context);
        }
        return globalNotificationDiagnosis;
    }

    private static void handleDetection(Context context, List<DiagnosisResult> list, String str, List<AppInfoItem> list2) {
        if (context != null && list != null && str != null) {
            DiagnosisResult diagnosisResult = new DiagnosisResult(str);
            if (executeDetection(context, str, diagnosisResult, list2)) {
                diagnosisResult.setDiagResult(Constants.SWITCH_DIAG_RESULT);
            }
            list.add(diagnosisResult);
            return;
        }
        LogUtil.i(TAG, "invalid parameters: context=" + context + ", detectResult=" + list + ", eventId=" + str);
    }

    public static boolean isItemSupport(Context context, String str) {
        if (context == null) {
            LogUtil.i(TAG, "isItemSupport context null");
            return false;
        }
        BaseDiagnosis item = getItem(context, str);
        if (item != null) {
            return item.isItemSupport(context, str);
        }
        return false;
    }

    public static void repair(Context context, List<RepairResult> list, String str) {
        if (context == null) {
            LogUtil.i(TAG, "repair context null");
            return;
        }
        BaseDiagnosis item = getItem(context, str);
        if (item != null) {
            item.repair(context, str, list);
        }
    }

    public static void detect(Context context, List<DiagnosisResult> list, String str, List<AppInfoItem> list2) {
        handleDetection(context, list, str, list2);
    }

    public static void repair(Context context, List<RepairResult> list, String str, AppInfoItem appInfoItem) {
        if (context == null) {
            LogUtil.i(TAG, "repair context null");
            return;
        }
        BaseDiagnosis item = getItem(context, str);
        if (item != null) {
            item.repair(context, str, list, appInfoItem);
        }
    }
}
