package com.platform.usercenter.tools.device;

import android.content.Context;
import com.platform.usercenter.tools.log.UCLogUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class ClientIdUtils {
    private static final String DEFAULT_CLIENT_ID = "000000000000000";
    private static final String TAG = "ClientIdUtils";

    private ClientIdUtils() {
    }

    @Deprecated
    public static String getClientId(Context context) {
        if (context == null) {
            throw new NullPointerException(UCDeviceInfoUtil.CONTEXT_IS_NULL);
        }
        try {
            return UCDeviceInfoUtil.getDeviceId(context);
        } catch (Exception e3) {
            UCLogUtil.e(e3);
            return DEFAULT_CLIENT_ID;
        }
    }
}
