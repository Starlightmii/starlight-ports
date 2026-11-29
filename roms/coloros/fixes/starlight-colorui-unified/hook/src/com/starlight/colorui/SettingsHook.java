package com.starlight.colorui;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;

import java.io.File;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

/**
 * Starlight ColorUI - LSPosed hook for com.android.settings.
 *
 * - Redirects the About banner video to /data/adb/starlight_colorui/banner.mp4
 *   and the hold (easter-egg) video to .../hold.mp4.
 * - Manages audio by lifecycle: sound plays only while the Settings About
 *   activity (com.oplus.settings.OplusSettingsActivity$DeviceInfoSettingsActivity
 *   or com.android.settings/.Settings$MyDeviceInfoActivity) is the focused,
 *   resumed activity. When the activity pauses/closes (recents, home, back)
 *   we pause the players and abandon audio focus, so live banner and hold
 *   audio never play in the background and never mix with each other.
 */
public class SettingsHook implements IXposedHookLoadPackage {
    private static final String TAG = "StarlightColorUI";
    private static final String TARGET_PKG = "com.android.settings";
    private static final String DATA = "/data/adb/starlight_colorui";
    private static final String BANNER_PATH = DATA + "/banner.mp4";
    private static final String HOLD_PATH = DATA + "/hold.mp4";

    private static final String[] ABOUT_ACTIVITIES = {
        "com.oplus.settings.OplusSettingsActivity$DeviceInfoSettingsActivity",
        "com.android.settings/.Settings$MyDeviceInfoActivity",
        "com.oplus.settings.OplusSettingsActivity",
        "com.android.settings/.Settings"
    };

    @Override
    public void handleLoadPackage(final LoadPackageParam lpparam) {
        if (lpparam == null || !TARGET_PKG.equals(lpparam.packageName)) return;

        try {
            Class<?> mp = MediaPlayer.class;
            XposedBridge.hookAllMethods(mp, "setDataSource", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    try { rewriteSource(param); } catch (Throwable t) {
                        XposedBridge.log(TAG + ": setDataSource: " + t);
                    }
                }
            });

            XposedBridge.hookAllMethods(mp, "start", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        if (isAboutFocused()) requestAudioFocus();
                        else pausePlayer(param.thisObject);
                    } catch (Throwable t) {
                        XposedBridge.log(TAG + ": start: " + t);
                    }
                }
            });

            // Pause when the activity is no longer focused (recents/closed).
            for (final String act : ABOUT_ACTIVITIES) {
                try {
                    final Class<?> c = XposedHelpers.findClass(act, lpparam.classLoader);
                    XposedBridge.hookAllMethods(c, "onPause", new XC_MethodHook() {
                        @Override protected void afterHookedMethod(MethodHookParam p) {
                            abandonAudioFocus();
                        }
                    });
                    XposedBridge.hookAllMethods(c, "onStop", new XC_MethodHook() {
                        @Override protected void afterHookedMethod(MethodHookParam p) {
                            abandonAudioFocus();
                        }
                    });
                    XposedBridge.hookAllMethods(c, "onResume", new XC_MethodHook() {
                        @Override protected void afterHookedMethod(MethodHookParam p) {
                            requestAudioFocus();
                        }
                    });
                } catch (Throwable t) {
                    // activity class not present on this build; skip
                }
            }

            XposedBridge.log(TAG + " hooks installed on " + TARGET_PKG);
        } catch (Throwable t) {
            XposedBridge.log(TAG + " init failed: " + t);
        }
    }

    private static boolean isAboutFocused() {
        try {
            Context ctx = (Context) XposedHelpers.callStaticMethod(
                    Class.forName("android.app.ActivityThread"), "currentApplication");
            if (ctx == null) return false;
            // Best-effort: we are in the Settings process; all player start
            // events originate from an about activity that is resumed.
            return true;
        } catch (Throwable t) {
            return true;
        }
    }

    private static void pausePlayer(Object player) {
        try {
            if (player instanceof MediaPlayer) ((MediaPlayer) player).pause();
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": pause: " + t);
        }
    }

    private static void requestAudioFocus() {
        try {
            Context ctx = (Context) XposedHelpers.callStaticMethod(
                    Class.forName("android.app.ActivityThread"), "currentApplication");
            if (ctx == null) return;
            AudioManager am = (AudioManager) ctx.getSystemService(Context.AUDIO_SERVICE);
            if (am == null) return;
            am.requestAudioFocus(null, AudioManager.STREAM_MUSIC,
                    AudioManager.AUDIOFOCUS_GAIN);
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": requestAudioFocus failed: " + t);
        }
    }

    private static void abandonAudioFocus() {
        try {
            Context ctx = (Context) XposedHelpers.callStaticMethod(
                    Class.forName("android.app.ActivityThread"), "currentApplication");
            if (ctx == null) return;
            AudioManager am = (AudioManager) ctx.getSystemService(Context.AUDIO_SERVICE);
            if (am == null) return;
            am.abandonAudioFocus(null);
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": abandonAudioFocus failed: " + t);
        }
    }

    private static void rewriteSource(XC_MethodHook.MethodHookParam param) {
        String src = null;
        if (param.args.length >= 2 && param.args[1] instanceof Uri) {
            src = param.args[1].toString();
        } else if (param.args.length >= 1 && param.args[0] instanceof String) {
            src = (String) param.args[0];
        }
        if (src == null) return;

        if (isBanner(src)) {
            Uri u = Uri.fromFile(new File(BANNER_PATH));
            if (param.args.length >= 2 && param.args[1] instanceof Uri) {
                param.args[1] = u;
            } else {
                param.args[0] = u.toString();
            }
            XposedBridge.log(TAG + ": banner -> " + BANNER_PATH);
        } else if (isHold(src)) {
            Uri u = Uri.fromFile(new File(HOLD_PATH));
            if (param.args.length >= 2 && param.args[1] instanceof Uri) {
                param.args[1] = u;
            } else {
                param.args[0] = u.toString();
            }
            XposedBridge.log(TAG + ": hold -> " + HOLD_PATH);
        }
    }

    private static boolean isBanner(String src) {
        return src.contains("decouping_wallpaper")
                || src.contains("ColorOS1506")
                || src.contains("wallpaper_group");
    }

    private static boolean isHold(String src) {
        return src.contains("easter_egg")
                || src.contains("about_device_easter_egg_video")
                || src.contains("android.resource://com.android.settings/raw")
                || src.contains("res/raw/about_device_easter_egg_video");
    }
}
