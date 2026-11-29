package com.oplus.thirdkit.sdk.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.IconDrawableFactory;
import android.util.Log;
import com.oplus.ota.opex.b;
import com.oplus.ota.shelf.j;
import com.oplus.thirdkit.sdk.R;
import com.oplus.thirdkit.sdk.diagnosis.data.AppInfoItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AppListUtils {
    private static final ArrayList<AppInfoItem> APP_INFO_LIST = new ArrayList<>();
    private static final String TAG = "AppInfoUtils";

    public static void clearLoadedAppsInfo() {
        APP_INFO_LIST.clear();
    }

    public static List<AppInfoItem> getAllApp(Context context) {
        if (context == null) {
            return new ArrayList();
        }
        ArrayList<AppInfoItem> arrayList = APP_INFO_LIST;
        if (arrayList.isEmpty()) {
            loadAppsInfo(context, getAppList(context));
        }
        return new ArrayList(arrayList);
    }

    public static String[] getAppList(Context context) {
        if (context == null) {
            return null;
        }
        return context.getResources().getStringArray(R.array.check_app_list_domestic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadAppsInfo$0(PackageManager packageManager, String str) {
        AppInfoItem appInfoItem;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            appInfoItem = new AppInfoItem(applicationInfo.packageName, applicationInfo.uid, applicationInfo.loadLabel(packageManager).toString(), applicationInfo.loadIcon(packageManager), Boolean.TRUE);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(TAG, "Failed looking up ApplicationInfo for " + str);
            appInfoItem = null;
        } catch (Resources.NotFoundException unused2) {
            Log.e(TAG, "Failed found resource for " + str);
            appInfoItem = null;
        }
        if (appInfoItem != null) {
            APP_INFO_LIST.add(appInfoItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadAppsInfo$1(Context context, IconDrawableFactory iconDrawableFactory, ApplicationInfo applicationInfo) {
        APP_INFO_LIST.add(new AppInfoItem(applicationInfo.packageName, applicationInfo.uid, Utils.getAppNameByPkgNameIncludeMultiApp(context, applicationInfo.packageName, applicationInfo.uid), iconDrawableFactory.getBadgedIcon(applicationInfo), Boolean.TRUE));
    }

    public static void loadAppsInfo(Context context, String[] strArr) {
        if (context == null || strArr == null || strArr.length == 0) {
            return;
        }
        APP_INFO_LIST.clear();
        Arrays.stream(strArr).iterator().forEachRemaining(new b(context.getPackageManager(), 7));
        Utils.getInstalledMultiApp(context, new ArrayList(Arrays.asList(strArr))).forEach(new j(1, context, IconDrawableFactory.newInstance(context)));
    }

    public static void preLoadAppsInfo(Context context) {
        if (context == null) {
            return;
        }
        loadAppsInfo(context, getAppList(context));
    }
}
