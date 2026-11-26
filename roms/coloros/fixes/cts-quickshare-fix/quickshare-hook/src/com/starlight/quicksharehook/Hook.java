package com.starlight.quicksharehook;

import android.content.Context;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodReplacement;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public class Hook implements IXposedHookLoadPackage {
    private static final String TAG = "StarlightQSHook";

    @Override
    public void handleLoadPackage(LoadPackageParam lp) {
        if (!"com.google.android.gms".equals(lp.packageName)) return;
        try {
            Class<?> mi = XposedHelpers.findClass(
                    "com.google.android.gms.nearby.sharing.ModuleInitializer", lp.classLoader);
            XposedHelpers.findAndHookMethod(mi, "a", Context.class, new XC_MethodReplacement() {
                @Override
                protected Object replaceHookedMethod(MethodHookParam param) {
                    XposedBridge.log(TAG + ": forced ModuleInitializer.a() = true");
                    return Boolean.TRUE;
                }
            });
            XposedBridge.log(TAG + ": hook installed");
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": hook failed: " + t);
        }
    }
}
