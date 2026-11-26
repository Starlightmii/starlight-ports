package com.starlight.fallingstar;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * Starlight Galaxy — LSPosed module, SystemUI scope only.
 *
 * There is deliberately no toggle in the AOD settings: the effect is ON
 * whenever the module is enabled in LSPosed and SystemUI has been restarted.
 *
 * Partial-screen AOD only. ColorOS uses two very different containers:
 *   - AodRootLayout  -> classic / partial-screen AOD (what we target);
 *   - AodBlackLayout -> panoramic / full-screen AOD mask (NOT targeted).
 * We attach to the controller's root layout and skip it unless its runtime
 * class is AodRootLayout, so the effect never appears on the panoramic AOD.
 *
 * The view is activated in onDreamingCreated() and hidden again in
 * onDreamingStopped()/onDreamingDestroyed(), so no frames are produced outside
 * the AOD.
 */
public class Hook implements IXposedHookLoadPackage {
    private static final String TAG = "StarlightFS";
    private static final String TAG_STARS = "starlight_galaxy";
    private static final String PARTIAL_AOD_LAYOUT = "AodRootLayout";

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.android.systemui".equals(lpparam.packageName)) {
            return;
        }
        XposedBridge.log("StarlightFS: loaded in " + lpparam.processName);
        try {
            XposedHelpers.findAndHookMethod(
                    "com.oplus.systemui.aod.controller.BaseAodController",
                    lpparam.classLoader,
                    "onDreamingCreated",
                    new XC_MethodHook() {
                        @Override
                        protected void afterHookedMethod(MethodHookParam param) {
                            try {
                                attachStars(param.thisObject);
                            } catch (Throwable t) {
                                Log.e(TAG, "root install failed", t);
                                XposedBridge.log(t);
                            }
                        }
                    });

            XC_MethodHook stopHook = new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        setStarsActive(param.thisObject, false);
                    } catch (Throwable t) {
                        XposedBridge.log(t);
                    }
                }
            };
            XposedHelpers.findAndHookMethod(
                    "com.oplus.systemui.aod.controller.BaseAodController",
                    lpparam.classLoader, "onDreamingStopped", stopHook);
            XposedHelpers.findAndHookMethod(
                    "com.oplus.systemui.aod.controller.BaseAodController",
                    lpparam.classLoader, "onDreamingDestroyed", boolean.class, stopHook);
        } catch (Throwable t) {
            Log.e(TAG, "BaseAodController hook failed", t);
            XposedBridge.log(t);
        }
    }

    private static void attachStars(Object controller) {
        Object rootObj = XposedHelpers.callMethod(controller, "getRootLayout");
        if (!(rootObj instanceof ViewGroup)) {
            return;
        }
        ViewGroup root = (ViewGroup) rootObj;
        String cls = root.getClass().getName();
        if (!cls.contains(PARTIAL_AOD_LAYOUT)) {
            XposedBridge.log("StarlightFS: skip non-partial AOD container " + cls);
            return;
        }
        View stars = root.findViewWithTag(TAG_STARS);
        if (stars == null) {
            stars = new StarFieldView(root.getContext());
            stars.setTag(TAG_STARS);
            // index 0: above the window background, behind the clock/date/icons.
            root.addView(stars, 0, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT));
            Log.i(TAG, "galaxy added to " + cls);
            XposedBridge.log("StarlightFS: galaxy added to " + cls);
        }
        if (stars instanceof StarFieldView) {
            ((StarFieldView) stars).setActive(true);
        }
    }

    private static void setStarsActive(Object controller, boolean active) {
        Object rootObj = XposedHelpers.callMethod(controller, "getRootLayout");
        if (rootObj instanceof ViewGroup) {
            View stars = ((ViewGroup) rootObj).findViewWithTag(TAG_STARS);
            if (stars instanceof StarFieldView) {
                ((StarFieldView) stars).setActive(active);
            }
        }
    }
}
