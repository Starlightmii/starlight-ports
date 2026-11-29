package com.heytap.mspsdk.util;

import android.os.Bundle;
import com.heytap.mspsdk.BuildConfig;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.core.SdkRunTime;
import com.opos.process.bridge.client.BaseActivityClient;
import com.opos.process.bridge.client.BaseProviderClient;
import com.opos.process.bridge.client.BaseServiceClient;

/* JADX INFO: loaded from: classes.dex */
public class CommonBundleUtil {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Bundle genBundle(T t4) {
        if (t4 instanceof BaseProviderClient) {
            return ((BaseProviderClient) t4).getData();
        }
        if (t4 instanceof BaseServiceClient) {
            return ((BaseServiceClient) t4).getData();
        }
        return t4 instanceof BaseActivityClient ? ((BaseActivityClient) t4).getData() : new Bundle();
    }

    public static <T> Bundle genCommomBundle(T t4, Bundle bundle) {
        if (bundle == null) {
            bundle = genBundle(t4);
        }
        bundle.putBundle(Constants.BUNDLE_KEY_MSP_SDK_COMMON_BUNDLE, genCommonBundle(bundle.getString(Constants.BUNDLE_KEY_MSP_SDK_KIT_NAME)));
        return bundle;
    }

    private static Bundle genCommonBundle(String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(Constants.BUNDLE_KEY_MSP_SDK_VERSION_CODE, BuildConfig.VERSION_CODE);
        bundle.putString(Constants.BUNDLE_KEY_MSP_SDK_VERSION_NAME, BuildConfig.VERSION_NAME);
        bundle.putString(Constants.BUNDLE_KEY_MSP_SDK_CALLING_PKG, SdkRunTime.getInstance().getContext().getPackageName());
        bundle.putString(Constants.BUNDLE_KEY_MSP_SDK_KIT_NAME, str);
        bundle.putBundle(Constants.BUNDLE_KEY_MSP_SDK_IPC_TIME_RECORDER, new Bundle());
        return bundle;
    }
}
