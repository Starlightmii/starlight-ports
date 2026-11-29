package com.platform.usercenter.tools.sim;

import android.content.Context;
import com.oplus.wrapper.telephony.SubscriptionManager;
import com.platform.usercenter.tools.UCBasicUtils;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.os.Version;
import com.platform.usercenter.tools.osdk.CompatUtils;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes2.dex */
class SubscriptionManagerUtils {
    private static final String TAG = "SubscriptionManagerUtils";

    public static long[] getSubId21(Context context, int i9) {
        if (CompatUtils.check(30, 1)) {
            try {
                return intConvertLong(SubscriptionManager.getSubId(i9));
            } catch (Exception e3) {
                UCLogUtil.e(UCBasicUtils.SDK_TAG, "SubscriptionManagerUtilsaddon：" + e3);
            }
        }
        try {
            Constructor<?> constructor = Class.forName("android.telephony.SubscriptionManager").getDeclaredConstructors()[0];
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            return (long[]) objNewInstance.getClass().getDeclaredMethod("getSubId", Integer.TYPE).invoke(objNewInstance, Integer.valueOf(i9));
        } catch (Exception e10) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + e10);
            return null;
        }
    }

    public static int[] getSubIdAfter21(Context context, int i9) {
        if (!Version.hasL_MR1()) {
            return null;
        }
        if (CompatUtils.check(30, 1)) {
            try {
                return SubscriptionManager.getSubId(i9);
            } catch (Throwable th) {
                UCLogUtil.e(UCBasicUtils.SDK_TAG, "SubscriptionManagerUtilsaddon：" + th);
            }
        }
        try {
            android.telephony.SubscriptionManager subscriptionManager = (android.telephony.SubscriptionManager) context.getSystemService("telephony_subscription_service");
            if (subscriptionManager != null && Version.hasL_MR1()) {
                return Version.hasQ() ? subscriptionManager.getSubscriptionIds(i9) : (int[]) subscriptionManager.getClass().getDeclaredMethod("getSubId", Integer.TYPE).invoke(subscriptionManager, Integer.valueOf(i9));
            }
            return null;
        } catch (Exception e3) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + e3);
            return null;
        }
    }

    private static long[] intConvertLong(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return new long[0];
        }
        long[] jArr = new long[iArr.length];
        for (int i9 = 0; i9 < iArr.length; i9++) {
            jArr[i9] = iArr[i9];
        }
        return jArr;
    }
}
