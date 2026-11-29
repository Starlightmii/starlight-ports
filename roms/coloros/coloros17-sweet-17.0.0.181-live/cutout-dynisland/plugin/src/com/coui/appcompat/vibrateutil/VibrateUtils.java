package com.coui.appcompat.vibrateutil;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;
import com.oplus.systemui.plugins.r8.AbstractC0452p9;
import com.oplus.systemui.plugins.r8.C0642w4;

/* JADX INFO: loaded from: classes.dex */
public class VibrateUtils {
    private static final boolean DEBUG = false;
    private static final String FEATURE_VIBRATOR_LUXUNVIBRATOR_SUPPORT = "oplus.software.vibrator_luxunvibrator";
    public static final int MIN_VIBRATOR_TIME = 25;
    public static final int STRENGTH_MAX_EDGE = 1200;
    public static final int STRENGTH_MAX_GRANULAR = 1600;
    public static final int STRENGTH_MAX_STEP = 2000;
    public static final int STRENGTH_MIN_EDGE = 800;
    public static final int STRENGTH_MIN_GRANULAR = 1200;
    public static final int STRENGTH_MIN_STEP = 200;
    public static final int STRENGTH_OFFSET = 400;
    private static final String TAG = "VibrateUtils";
    public static final int TYPE_GRANULAR_SHORT_MODERATE = 1;
    public static final int TYPE_GRANULAR_SHORT_WEAK = 1;
    public static final int TYPE_GRANULAR_SHORT_WEAKEST = 0;
    public static final int TYPE_STEPABLE_EDGE = 154;
    public static final int TYPE_STEPABLE_REGULATE = 152;
    public static final int VIBRATE_CRISP_LEVEL_CRISP = 0;
    public static final int VIBRATE_CRISP_MAX_FREQUENCY = 90;
    public static final int VIBRATE_CRISP_MAX_INTENSITY = 100;
    public static final int VIBRATE_CRISP_MIN_FREQUENCY = 75;
    public static final int VIBRATE_CRISP_MIN_INTENSITY = 50;
    public static final int VIBRATE_SOFT_LEVEL_CRISP = 1;
    public static final int VIBRATE_SOFT_MAX_FREQUENCY = 55;
    public static final int VIBRATE_SOFT_MAX_INTENSITY = 68;
    public static final int VIBRATE_SOFT_MIN_FREQUENCY = 48;
    public static final int VIBRATE_SOFT_MIN_INTENSITY = 52;
    private static long lastVibratorTime = -1;
    private static final ContentObserver mHapticObserver = new C0642w4(null, 6);
    private static Context sContext = null;
    private static boolean sHapticEnable = false;

    private static boolean filterVibrator() {
        if (lastVibratorTime == -1) {
            lastVibratorTime = SystemClock.elapsedRealtime();
            return false;
        }
        if (SystemClock.elapsedRealtime() - lastVibratorTime < 25) {
            return true;
        }
        lastVibratorTime = SystemClock.elapsedRealtime();
        return false;
    }

    private static AbstractC0452p9 getDynamicEffect(int i, int i2) {
        return null;
    }

    public static LinearmotorVibrator getLinearMotorVibrator(Context context) {
        try {
            if (OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_VIBRATOR_LUXUNVIBRATOR_SUPPORT)) {
                return (LinearmotorVibrator) context.getSystemService("linearmotor");
            }
            return null;
        } catch (Exception e) {
            Log.e(TAG, "get linear motor vibrator failed. error = " + e.getMessage());
            return null;
        }
    }

    private static int getVibratorStrengthWithLimit(int i, int i2, int i3, int i4) {
        int i5 = (int) ((((((double) i) * 1.0d) / ((double) i2)) * ((double) (i4 - i3))) + ((double) i3));
        return i3 < i4 ? Math.max(i3, Math.min(i5, i4)) : Math.max(i4, Math.min(i5, i3));
    }

    private static int getVibratorValueWithLimit(int i, int i2, int i3, int i4) {
        int i5 = (int) ((((((double) i) * 1.0d) / ((double) i2)) * ((double) (i4 - i3))) + ((double) i3));
        return i3 < i4 ? Math.max(i3, Math.min(i5, i4)) : Math.max(i4, Math.min(i5, i3));
    }

    public static boolean isLinearMotorVersion(Context context) {
        try {
            return OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.vibrator_lmvibrator");
        } catch (Throwable th) {
            Log.e(TAG, "get isLinearMotorVersion failed. error = " + th.getMessage());
            return false;
        }
    }

    public static void registerHapticObserver(Context context) {
        if (sContext != null || context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        sContext = applicationContext;
        ContentResolver contentResolver = applicationContext.getContentResolver();
        sHapticEnable = Settings.System.getInt(contentResolver, "haptic_feedback_enabled", 0) == 1;
        contentResolver.registerContentObserver(Settings.System.getUriFor("haptic_feedback_enabled"), false, mHapticObserver);
    }

    public static void setLinearMotorVibratorStrength(LinearmotorVibrator linearmotorVibrator, int i, int i2, int i3, int i4, int i5) {
        if (linearmotorVibrator == null || !sHapticEnable) {
            return;
        }
        int vibratorStrengthWithLimit = getVibratorStrengthWithLimit(i2, i3, i4, i5);
        if (i == 0) {
            vibratorStrengthWithLimit += STRENGTH_OFFSET;
        }
        linearmotorVibrator.vibrate(new WaveformEffect.Builder().setStrengthSettingEnabled(false).setEffectStrength(vibratorStrengthWithLimit).setEffectType(i).setAsynchronous(true).build());
    }

    public static void unRegisterHapticObserver() {
        Context context = sContext;
        if (context != null) {
            context.getContentResolver().unregisterContentObserver(mHapticObserver);
            sContext = null;
        }
    }

    public static void setLinearMotorVibratorStrength(LinearmotorVibrator linearmotorVibrator, int i, int i2, int i3, int i4, int i5, int i6, float f) {
        if (linearmotorVibrator == null || !sHapticEnable || filterVibrator()) {
            return;
        }
        try {
            getDynamicEffect(getVibratorValueWithLimit(i2, i3, i6 == 0 ? 75 : 48, i6 == 0 ? 90 : 55), Math.round(getVibratorValueWithLimit(i2, i3, i6 == 0 ? 50 : 52, i6 == 0 ? 100 : 68) * f));
        } catch (Exception e) {
            Log.e(TAG, "get haptic player failed. error = " + e.getMessage());
        }
        setLinearMotorVibratorStrength(linearmotorVibrator, i, i2, i3, i4, i5);
    }
}
