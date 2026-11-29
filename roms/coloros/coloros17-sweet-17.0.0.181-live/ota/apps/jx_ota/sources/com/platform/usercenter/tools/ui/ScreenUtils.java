package com.platform.usercenter.tools.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import com.allawn.cryptography.keymanager.KeyRegisterManager;
import com.platform.usercenter.tools.UCBasicUtils;
import com.platform.usercenter.tools.log.UCLogUtil;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public final class ScreenUtils {
    private static final String TAG = "ScreenUtils";

    private ScreenUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static float getScreenDensity() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static int getScreenDensityDpi() {
        return Resources.getSystem().getDisplayMetrics().densityDpi;
    }

    public static int getScreenRotation(Activity activity) {
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return KeyRegisterManager.DEFAULT_VALID_DAYS;
    }

    public static int getSleepDuration() {
        try {
            return Settings.System.getInt(UCBasicUtils.sContext.getApplicationContext().getContentResolver(), "screen_off_timeout");
        } catch (Settings.SettingNotFoundException e3) {
            UCLogUtil.e(TAG, e3);
            return -123;
        }
    }

    public static boolean isFullScreen(Activity activity) {
        return (activity.getWindow().getAttributes().flags & Segment.SHARE_MINIMUM) == 1024;
    }

    public static boolean isLandscape() {
        return UCBasicUtils.sContext.getApplicationContext().getResources().getConfiguration().orientation == 2;
    }

    public static boolean isPortrait() {
        return UCBasicUtils.sContext.getApplicationContext().getResources().getConfiguration().orientation == 1;
    }

    public static boolean isScreenLock() {
        KeyguardManager keyguardManager = (KeyguardManager) UCBasicUtils.sContext.getApplicationContext().getSystemService("keyguard");
        if (keyguardManager == null) {
            return false;
        }
        return keyguardManager.inKeyguardRestrictedInputMode();
    }

    public static Bitmap screenShot(Activity activity) {
        return screenShot(activity, false);
    }

    public static void setAllowScreenShot(Activity activity) {
        activity.getWindow().clearFlags(Segment.SIZE);
    }

    public static void setDisableScreenShot(Activity activity) {
        activity.getWindow().addFlags(Segment.SIZE);
    }

    public static void setFullScreen(Activity activity) {
        activity.getWindow().addFlags(Segment.SHARE_MINIMUM);
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public static void setLandscape(Activity activity) {
        activity.setRequestedOrientation(0);
    }

    public static void setNonFullScreen(Activity activity) {
        activity.getWindow().clearFlags(Segment.SHARE_MINIMUM);
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public static void setPortrait(Activity activity) {
        activity.setRequestedOrientation(1);
    }

    public static void setSleepDuration(int i9) {
        Settings.System.putInt(UCBasicUtils.sContext.getApplicationContext().getContentResolver(), "screen_off_timeout", i9);
    }

    public static void toggleFullScreen(Activity activity) {
        boolean zIsFullScreen = isFullScreen(activity);
        Window window = activity.getWindow();
        if (zIsFullScreen) {
            window.clearFlags(Segment.SHARE_MINIMUM);
        } else {
            window.addFlags(Segment.SHARE_MINIMUM);
        }
    }

    public static Bitmap screenShot(Activity activity, boolean z10) {
        Bitmap bitmapCreateBitmap;
        View decorView = activity.getWindow().getDecorView();
        boolean zIsDrawingCacheEnabled = decorView.isDrawingCacheEnabled();
        boolean zWillNotCacheDrawing = decorView.willNotCacheDrawing();
        decorView.setDrawingCacheEnabled(true);
        decorView.setWillNotCacheDrawing(false);
        Bitmap drawingCache = decorView.getDrawingCache();
        if (drawingCache == null) {
            decorView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            decorView.layout(0, 0, decorView.getMeasuredWidth(), decorView.getMeasuredHeight());
            decorView.buildDrawingCache();
            drawingCache = Bitmap.createBitmap(decorView.getDrawingCache());
        }
        if (drawingCache == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        if (z10) {
            Resources resources = activity.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
            bitmapCreateBitmap = Bitmap.createBitmap(drawingCache, 0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels - dimensionPixelSize);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(drawingCache, 0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        decorView.destroyDrawingCache();
        decorView.setWillNotCacheDrawing(zWillNotCacheDrawing);
        decorView.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
        return bitmapCreateBitmap;
    }
}
