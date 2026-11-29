package com.platform.usercenter.tools.os;

import com.oplus.wrapper.os.SystemProperties;
import com.platform.usercenter.tools.UCBasicUtils;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.osdk.CompatUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class SystemPropertyUtils {
    private static final String TAG = "SystemPropertyUtils";
    private static volatile Method get;

    public static String get(String str, String str2) {
        if (CompatUtils.check(30, 1)) {
            try {
                return SystemProperties.get(str, str2);
            } catch (Throwable th) {
                UCLogUtil.e(UCBasicUtils.SDK_TAG, "SystemPropertyUtilsaddon：" + th);
            }
        }
        try {
            if (get == null) {
                synchronized (SystemPropertyUtils.class) {
                    try {
                        if (get == null) {
                            get = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return (String) get.invoke(null, str, str2);
        } catch (Throwable th3) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + th3);
            return str2;
        }
    }
}
