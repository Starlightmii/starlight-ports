package com.heytap.mspsdk.proxy;

import android.os.Bundle;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.core.MspCoreState;
import com.heytap.mspsdk.event.EventListener;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.mspsdk.util.CommonBundleUtil;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class InvokeRequest {
    public final Object[] args;
    public Bundle bundle;
    public final EventListener listener;
    public final Method method;
    public final MspCoreState mspCoreState;
    public final Object target;

    public InvokeRequest(Object obj, Method method, Object[] objArr, MspCoreState mspCoreState, Bundle bundle, EventListener eventListener) {
        this.target = obj;
        this.method = method;
        this.args = objArr;
        this.mspCoreState = mspCoreState;
        this.listener = eventListener;
        this.bundle = CommonBundleUtil.genCommomBundle(obj, bundle);
    }

    private Bundle getTimeRecorderBundle() {
        Bundle bundle = this.bundle;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(Constants.BUNDLE_KEY_MSP_SDK_COMMON_BUNDLE);
        if (bundle2 == null) {
            MspLog.e("InvokeRequest", "commBundle is null");
            return null;
        }
        Bundle bundle3 = bundle2.getBundle(Constants.BUNDLE_KEY_MSP_SDK_IPC_TIME_RECORDER);
        if (bundle3 == null) {
            MspLog.e("InvokeRequest", "timeRecorderBundle is null");
        }
        return bundle3;
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    public void putTimeRecorder(String str) {
        try {
            Bundle timeRecorderBundle = getTimeRecorderBundle();
            if (timeRecorderBundle != null) {
                timeRecorderBundle.putLong(str, System.currentTimeMillis());
            } else {
                MspLog.e("InvokeRequest", "timeRecorderBundle is null");
            }
        } catch (Throwable th) {
            MspLog.e(th);
        }
    }
}
