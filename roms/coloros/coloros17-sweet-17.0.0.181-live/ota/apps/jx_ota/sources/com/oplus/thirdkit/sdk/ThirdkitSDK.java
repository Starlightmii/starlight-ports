package com.oplus.thirdkit.sdk;

import android.content.Context;
import android.os.Bundle;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import com.oplus.thirdkit.sdk.util.Utils;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdkitSDK {
    private static final String TAG = "ThirdkitSDK";

    private static Bundle call(Context context, String str, Bundle bundle) {
        try {
            return context.getContentResolver().call(Constants.AUTHORITY_EXTRA_URI, str, "", bundle);
        } catch (Exception e3) {
            LogUtil.e(TAG, "callExtra has error = " + e3);
            return null;
        }
    }

    public static int execute(Context context, String str, Bundle bundle) {
        if (context == null || bundle == null) {
            LogUtil.e(TAG, " execute has error!");
            return 1;
        }
        try {
            context.getContentResolver().call(Constants.AUTHORITY_URI, str, "", bundle);
            return 0;
        } catch (Exception e3) {
            LogUtil.e(TAG, "execute has error = " + e3.getMessage());
            return 1;
        }
    }

    public static Bundle executeBundle(Context context, String str, Bundle bundle) {
        if (context == null || bundle == null) {
            LogUtil.e(TAG, " call has error!");
            return null;
        }
        try {
            return context.getContentResolver().call(Constants.AUTHORITY_URI, str, "", bundle);
        } catch (Exception e3) {
            LogUtil.e(TAG, "call has error = " + e3.getMessage());
            return call(context, str, bundle);
        }
    }

    public static int executeWithSort(Context context, String str, Bundle bundle) {
        if (context == null || bundle == null) {
            LogUtil.e(TAG, " executeWithSort has error!");
            return 1;
        }
        bundle.putStringArrayList("usageList", Utils.getAppSortByUsage(context));
        try {
            context.getContentResolver().call(Constants.AUTHORITY_URI, str, "", bundle);
            return 0;
        } catch (Exception e3) {
            LogUtil.e(TAG, "execute has error = " + e3.getMessage());
            return 1;
        }
    }
}
