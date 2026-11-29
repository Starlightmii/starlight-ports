package com.platform.usercenter.tools.ui;

import android.content.ContentResolver;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import com.platform.usercenter.tools.UCBasicUtils;
import com.platform.usercenter.tools.log.UCLogUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class BrightnessUtils {
    private static final String TAG = "BrightnessUtils";

    private BrightnessUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static int getBrightness() {
        try {
            return Settings.System.getInt(UCBasicUtils.sContext.getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e3) {
            UCLogUtil.e(TAG, e3);
            return 0;
        }
    }

    public static int getWindowBrightness(Window window) {
        float f3 = window.getAttributes().screenBrightness;
        return f3 < 0.0f ? getBrightness() : (int) (f3 * 255.0f);
    }

    public static boolean isAutoBrightnessEnabled() {
        try {
            return Settings.System.getInt(UCBasicUtils.sContext.getContentResolver(), "screen_brightness_mode") == 1;
        } catch (Settings.SettingNotFoundException e3) {
            UCLogUtil.e(TAG, e3);
            return false;
        }
    }

    public static boolean setAutoBrightnessEnabled(boolean z10) {
        return Settings.System.putInt(UCBasicUtils.sContext.getContentResolver(), "screen_brightness_mode", z10 ? 1 : 0);
    }

    public static boolean setBrightness(int i9) {
        ContentResolver contentResolver = UCBasicUtils.sContext.getContentResolver();
        boolean zPutInt = Settings.System.putInt(contentResolver, "screen_brightness", i9);
        contentResolver.notifyChange(Settings.System.getUriFor("screen_brightness"), null);
        return zPutInt;
    }

    public static void setWindowBrightness(Window window, int i9) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = i9 / 255.0f;
        window.setAttributes(attributes);
    }
}
