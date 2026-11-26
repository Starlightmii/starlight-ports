package com.starlight.doubletapfix;

import android.content.Context;
import android.os.IBinder;
import android.os.VibrationEffect;
import android.os.Vibrator;

import java.lang.reflect.Method;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * Starlight SystemUI Fix — LSPosed module, SystemUI scope only.
 *
 * 1. Double-tap-to-sleep: on this ColorOS 17 port the launcher double-tap fix
 *    pins the GLOBAL flag {@code gesture_newdoubletap_support=0}. The keyguard
 *    and black-screen controllers decide which settings branch to use via
 *    {@code BlackScreenGestureUtil.isSupportNewDoubleTap()}, which reads that
 *    same global flag and requires {@code ==1}. The hook below forces the
 *    method to return {@code true} regardless of the flag, so the keyguard
 *    keeps the "new" double-tap branch while the launcher keeps {@code 0}.
 *
 * 2. Circle to Search: the ColorOS nav-bar handle calls
 *    {@code GestureHomeHandleEventController.onLongClick()}, which only
 *    dispatches to registered {@code HomeHandleTouchEvent} listeners. On this
 *    port the SpeedChassist business never registers itself (its
 *    {@code SpeedChassistMainObserver} static state is false at init), so the
 *    listener set is empty and a handle long-press does nothing. The second
 *    hook runs after {@code onLongClick()} and calls the framework
 *    {@code ContextualSearchManager.startContextualSearch(2, DEFAULT_CONFIG)}
 *    directly, bypassing the listener set. AssistRestore already supplies the
 *    system_server permission bypass (CONTROL_CONTEXTUAL_SEARCH).
 *
 * v1.2: reduce the handle long-press threshold from 800 ms to 450 ms and add a
 * short, subtle haptic tick when the CTS trigger is accepted.
 *
 * No UI changes are made; the module is inert unless enabled in LSPosed.
 */
public final class Hook implements IXposedHookLoadPackage {
    private static final String TAG = "StarlightDTF";

    private static final String UTIL =
            "com.oplus.systemui.keyguard.gesture.BlackScreenGestureUtil";
    private static final String HANDLE_CONTROLLER =
            "com.oplus.systemui.navigationbar.gesture.otherbusiness.GestureHomeHandleEventController";
    private static final String HANDLE_DETECTOR =
            "com.oplus.systemui.navigationbar.gesture.sidegesture.NavigationGestureDetector";

    private static final String CTS_IFACE =
            "android.app.contextualsearch.IContextualSearchManager";
    private static final String CTS_STUB =
            "android.app.contextualsearch.IContextualSearchManager$Stub";
    private static final String CTS_CONFIG =
            "android.app.contextualsearch.ContextualSearchConfig";

    private static final int LONG_PRESS_MS = 450;
    private static final int HAPTIC_MS = 18;
    private static final int HAPTIC_AMPLITUDE = 45;

    private static Method sGetService;
    private static Method sAsInterface;
    private static Method sStartContextualSearch;
    private static Object sDefaultConfig;
    private static boolean sCtsResolved;

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.android.systemui".equals(lpparam.packageName)) {
            return;
        }
        XposedBridge.log(TAG + ": loaded in " + lpparam.processName);
        hookDoubleTap(lpparam);
        hookNavigationThreshold(lpparam);
        hookHandleLongPress(lpparam);
    }

    private void hookDoubleTap(XC_LoadPackage.LoadPackageParam lpparam) {
        try {
            XposedHelpers.findAndHookMethod(
                    UTIL, lpparam.classLoader,
                    "isSupportNewDoubleTap",
                    Context.class,
                    new XC_MethodHook() {
                        @Override
                        protected void beforeHookedMethod(MethodHookParam param) {
                            param.setResult(Boolean.TRUE);
                        }
                    });
            XposedBridge.log(TAG + ": hooked BlackScreenGestureUtil.isSupportNewDoubleTap -> true");
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": double-tap hook failed: " + t);
        }
    }

    /**
     * The ColorOS gesture detector hard-codes an 800 ms long-press threshold.
     * 450 ms still distinguishes a deliberate handle hold from a tap/swipe and
     * makes Circle to Search feel immediate.
     */
    private void hookNavigationThreshold(XC_LoadPackage.LoadPackageParam lpparam) {
        try {
            Class<?> detector = XposedHelpers.findClass(HANDLE_DETECTOR, lpparam.classLoader);
            Class<?> listener = XposedHelpers.findClass(
                    HANDLE_DETECTOR + "$SimpleOnGestureListener", lpparam.classLoader);
            XposedHelpers.findAndHookConstructor(
                    detector, Context.class, listener,
                    new XC_MethodHook() {
                        @Override
                        protected void afterHookedMethod(MethodHookParam param) {
                            try {
                                XposedHelpers.setIntField(
                                        param.thisObject, "mLongPressThreshold", LONG_PRESS_MS);
                            } catch (Throwable t) {
                                XposedBridge.log(TAG + ": threshold set failed: " + t);
                            }
                        }
                    });
            XposedBridge.log(TAG + ": NavigationGestureDetector long-press threshold -> "
                    + LONG_PRESS_MS + "ms");
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": threshold hook failed: " + t);
        }
    }

    private void hookHandleLongPress(final XC_LoadPackage.LoadPackageParam lpparam) {
        try {
            XposedHelpers.findAndHookMethod(
                    HANDLE_CONTROLLER, lpparam.classLoader,
                    "onLongClick",
                    new XC_MethodHook() {
                        @Override
                        protected void afterHookedMethod(MethodHookParam param) {
                            try {
                                boolean started = triggerCts(lpparam.classLoader);
                                boolean haptic = started && vibrate(lpparam.classLoader);
                                XposedBridge.log(TAG + ": handle long-press -> CTS started="
                                        + started + " haptic=" + haptic);
                            } catch (Throwable t) {
                                XposedBridge.log(TAG + ": CTS trigger failed: " + t);
                            }
                        }
                    });
            XposedBridge.log(TAG + ": hooked GestureHomeHandleEventController.onLongClick");
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": CTS hook failed: " + t);
        }
    }

    private static boolean vibrate(ClassLoader cl) {
        try {
            Class<?> activityThread = XposedHelpers.findClass("android.app.ActivityThread", cl);
            Object app = XposedHelpers.callStaticMethod(activityThread, "currentApplication");
            if (!(app instanceof Context)) {
                XposedBridge.log(TAG + ": haptic skipped: no app context");
                return false;
            }
            Vibrator vibrator = (Vibrator)
                    ((Context) app).getSystemService(Context.VIBRATOR_SERVICE);
            if (vibrator == null || !vibrator.hasVibrator()) {
                XposedBridge.log(TAG + ": haptic skipped: no vibrator");
                return false;
            }
            vibrator.vibrate(VibrationEffect.createOneShot(HAPTIC_MS, HAPTIC_AMPLITUDE));
            return true;
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": haptic failed: " + t);
            return false;
        }
    }

    private static synchronized boolean triggerCts(ClassLoader cl) throws Exception {
        if (!sCtsResolved) {
            resolveCts(cl);
        }
        Object binder = sGetService.invoke(null, "contextual_search");
        if (binder == null) {
            return false;
        }
        Object service = sAsInterface.invoke(null, binder);
        if (service == null) {
            return false;
        }
        if (sDefaultConfig != null && sStartContextualSearch.getParameterCount() == 2) {
            sStartContextualSearch.invoke(service, 2, sDefaultConfig);
        } else {
            sStartContextualSearch.invoke(service, 2);
        }
        return true;
    }

    private static void resolveCts(ClassLoader cl) throws Exception {
        Method getService = Class.forName("android.os.ServiceManager", false, cl)
                .getMethod("getService", String.class);
        Class<?> iface = Class.forName(CTS_IFACE, false, cl);
        Class<?> stub = Class.forName(CTS_STUB, false, cl);
        Method asInterface = stub.getMethod("asInterface", IBinder.class);

        Method start = null;
        Object config = null;
        try {
            Class<?> cfg = Class.forName(CTS_CONFIG, false, cl);
            Method withConfig = iface.getMethod("startContextualSearch", int.class, cfg);
            Object def = cfg.getField("DEFAULT_CONFIG").get(null);
            if (def != null) {
                start = withConfig;
                config = def;
            }
        } catch (Throwable ignored) {
            // Fall through to the one-argument overload below.
        }
        if (start == null) {
            start = iface.getMethod("startContextualSearch", int.class);
        }

        sGetService = getService;
        sAsInterface = asInterface;
        sStartContextualSearch = start;
        sDefaultConfig = config;
        sCtsResolved = true;
    }
}
