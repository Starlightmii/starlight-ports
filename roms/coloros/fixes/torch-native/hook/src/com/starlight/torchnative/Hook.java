package com.starlight.torchnative;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.reflect.Constructor;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

/**
 * Starlight Native Torch - ColorOS 17 SystemUI hook (v2.3).
 *
 * The qpnp-flash-v2 driver only programs the LED current inside
 * qpnp_flash_led_switch_set(); writing torch_N/brightness while the switch is
 * on only updates software state. A level change therefore needs a switch
 * re-arm, which the root daemon (KernelSU module, bin/torchd.sh) performs in
 * ~1 ms instead of the old init triggers' 13-26 ms (flicker).
 *
 * This hook:
 *  - forces mLevelAdjustSupport=true so the OPLUS strength slider exists;
 *  - maps the vertical swipe to MAX_LEVEL (20) steps instead of 4;
 *  - writes the level to /data/local/tmp/native_torch.level for the daemon;
 *  - adds a second slider ("Blink speed") at the bottom of the flashlight
 *    detail panel, writing /data/local/tmp/native_torch.blink.
 *
 * The daemon turns the level into a cubic-eased 25..500 mA current and blinks
 * the torch at 1.1 s .. 100 ms per period.
 */
public class Hook implements IXposedHookLoadPackage {
    private static final String TAG = "StarlightNativeTorch";
    private static final String TARGET_PKG = "com.android.systemui";
    private static final String CONTROLLER =
            "com.android.systemui.statusbar.policy.FlashlightControllerImpl";
    private static final String LEVEL_HELPER =
            "com.oplusos.systemui.common.flashlight.OplusFlashLightLevelHelper";
    private static final String DETAIL_VIEW =
            "com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView";

    private static final String PROP = "vendor.torch.set";
    private static final String LEVEL_FILE = "/data/local/tmp/native_torch.level";
    private static final String BLINK_FILE = "/data/local/tmp/native_torch.blink";

    private static final int MIN_LEVEL = 1;
    private static final int MAX_LEVEL = 20;

    private static final Object LOCK = new Object();
    private static int sLastLevel = -1;
    private static boolean sFallbackWarned = false;

    @Override
    public void handleLoadPackage(LoadPackageParam lpparam) {
        if (lpparam == null || !TARGET_PKG.equals(lpparam.packageName)) return;
        ClassLoader cl = lpparam.classLoader;
        try {
            Class<?> c = XposedHelpers.findClass(CONTROLLER, cl);

            // Expose the OPLUS tile long-press slider (HAL reports strength 1).
            XposedBridge.hookAllMethods(c, "getCameraId", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        XposedHelpers.setBooleanField(param.thisObject,
                                "mLevelAdjustSupport", true);
                    } catch (Throwable t) {
                        XposedBridge.log(TAG + ": mLevelAdjustSupport: " + t);
                    }
                }
            });

            // Slider level -> root daemon -> smooth LED current change.
            XposedBridge.hookAllMethods(c, "setLevel", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    int level;
                    try {
                        level = ((Integer) param.args[0]).intValue();
                    } catch (Throwable t) {
                        return; // let the original camera path run
                    }
                    if (level < MIN_LEVEL) level = MIN_LEVEL;
                    if (level > MAX_LEVEL) level = MAX_LEVEL;
                    try {
                        sendLevel(level);
                    } catch (Throwable t) {
                        XposedBridge.log(TAG + ": setLevel(" + level + "): " + t);
                    }
                    param.setResult(null);
                }
            });

            // Torch on (tile or first slider touch): the OPLUS first-touch path
            // enables the torch but does not call setLevel(); re-apply the
            // remembered level once the camera reports the torch on.
            XposedBridge.hookAllMethods(c, "setFlashlight", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        if (param.args.length < 2) return; // 1-arg wrapper
                        if (!((Boolean) param.args[0]).booleanValue()) {
                            // Any off path (tile, panel, camera) stops a blink
                            // loop and releases the switch.
                            writeIntFile(BLINK_FILE, 0);
                            sendLevel(0);
                            return;
                        }
                        final Object ctl = param.thisObject;
                        new Thread(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    Thread.sleep(250);
                                } catch (InterruptedException ignored) {
                                }
                                try {
                                    Class<?> k = ctl.getClass();
                                    if (!k.getField("mFlashlightEnabled")
                                            .getBoolean(ctl)) return;
                                    int lvl = k.getField("mMemoryFlashlightLevel")
                                            .getInt(ctl);
                                    if (lvl >= MIN_LEVEL) sendLevel(lvl);
                                } catch (Throwable t) {
                                    XposedBridge.log(TAG + ": torch-on level: " + t);
                                }
                            }
                        }, "starlight-torch-on").start();
                    } catch (Throwable t) {
                        XposedBridge.log(TAG + ": setFlashlight: " + t);
                    }
                }
            });

            // Torch off (tile/camera) must also stop a running blink loop.
            XposedBridge.hookAllMethods(c, "setFlashlightWithUsageTrack",
                    new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    try {
                        if (!((Boolean) param.args[0]).booleanValue()) {
                            writeIntFile(BLINK_FILE, 0);
                            sendLevel(0);
                        }
                    } catch (Throwable t) {
                        XposedBridge.log(TAG + ": setFlashlightWithUsageTrack: " + t);
                    }
                }
            });

            // 20-step mapping instead of the stock 4 (the swipe stays smooth).
            Class<?> helper = XposedHelpers.findClass(LEVEL_HELPER, cl);
            XposedBridge.hookAllMethods(helper, "mapToLevel$default", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    float v;
                    try {
                        v = ((Number) param.args[1]).floatValue();
                    } catch (Throwable t) {
                        return;
                    }
                    if (v <= 0f) {
                        param.setResult(0);
                        return;
                    }
                    if (v > 1f) v = 1f;
                    int level = MIN_LEVEL + Math.round(v * (MAX_LEVEL - MIN_LEVEL));
                    if (level < MIN_LEVEL) level = MIN_LEVEL;
                    if (level > MAX_LEVEL) level = MAX_LEVEL;
                    param.setResult(level);
                }
            });
            XposedBridge.hookAllMethods(helper, "getMaxFlashLightLevel",
                    new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    param.setResult(MAX_LEVEL);
                }
            });
            XposedBridge.hookAllMethods(helper, "mapFromLevel", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        int level = ((Integer) param.args[0]).intValue();
                        if (level < MIN_LEVEL) level = MIN_LEVEL;
                        if (level > MAX_LEVEL) level = MAX_LEVEL;
                        float progress = (level - MIN_LEVEL)
                                / (float) (MAX_LEVEL - MIN_LEVEL);
                        Object orig = param.getResult();
                        Constructor<?> ctor = orig.getClass()
                                .getConstructor(Object.class, Object.class);
                        // stock Pair is (horizontal, vertical); vertical drives level
                        param.setResult(ctor.newInstance(Float.valueOf(1f),
                                Float.valueOf(progress)));
                    } catch (Throwable t) {
                        XposedBridge.log(TAG + ": mapFromLevel: " + t);
                    }
                }
            });

            // Second slider: blink speed, at the bottom of the detail panel.
            Class<?> detail = XposedHelpers.findClass(DETAIL_VIEW, cl);
            XposedBridge.hookAllMethods(detail, "inflateSecondaryLayout",
                    new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        addBlinkSlider((ViewGroup) param.thisObject);
                    } catch (Throwable t) {
                        XposedBridge.log(TAG + ": blink slider: " + t);
                    }
                }
            });

            XposedBridge.log(TAG + " v2.3 hooks installed on " + CONTROLLER
                    + " (levels 1.." + MAX_LEVEL + ", blink slider)");
        } catch (Throwable t) {
            XposedBridge.log(TAG + " init failed: " + t);
        }
    }

    private static void sendLevel(int level) {
        synchronized (LOCK) {
            if (level == sLastLevel) return;
            try {
                FileOutputStream out = new FileOutputStream(LEVEL_FILE);
                try {
                    out.write((Integer.toString(level) + "\n").getBytes("US-ASCII"));
                } finally {
                    out.close();
                }
                sLastLevel = level;
                Log.i(TAG, "level=" + level + " -> " + LEVEL_FILE);
                return;
            } catch (Throwable t) {
                if (!sFallbackWarned) {
                    sFallbackWarned = true;
                    XposedBridge.log(TAG + ": " + LEVEL_FILE + " not writable, using "
                            + PROP + ": " + t);
                }
            }
        }
        try {
            Class<?> sp = Class.forName("android.os.SystemProperties");
            sp.getMethod("set", String.class, String.class)
                    .invoke(null, PROP, Integer.toString(level));
            Log.i(TAG, "level=" + level + " via property fallback");
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": property fallback failed: " + t);
        }
    }

    private static void addBlinkSlider(ViewGroup root) {
        if (root == null || root.findViewWithTag("starlight_blink") != null) return;
        Context ctx = root.getContext();

        LinearLayout row = new LinearLayout(ctx);
        row.setTag("starlight_blink");
        row.setOrientation(LinearLayout.VERTICAL);
        int padH = dp(ctx, 14);
        int padV = dp(ctx, 6);
        row.setPadding(padH, padV, padH, padV);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(0x40000000);
        bg.setCornerRadius(dp(ctx, 16));
        row.setBackground(bg);

        final TextView label = new TextView(ctx);
        label.setTextColor(0xFFFFFFFF);
        label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        row.addView(label, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));

        final SeekBar bar = new SeekBar(ctx);
        bar.setMax(100);
        int cur = readIntFile(BLINK_FILE);
        if (cur < 0) cur = 0;
        if (cur > 100) cur = 100;
        bar.setProgress(cur);
        label.setText(blinkLabel(cur));
        bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int value, boolean fromUser) {
                if (!fromUser) return;
                label.setText(blinkLabel(value));
                writeIntFile(BLINK_FILE, value);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
        row.addView(bar, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));

        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.BOTTOM);
        lp.bottomMargin = dp(ctx, 24);
        lp.leftMargin = dp(ctx, 30);
        lp.rightMargin = dp(ctx, 30);
        root.addView(row, lp);
    }

    private static String blinkLabel(int value) {
        if (value <= 0) return "Blink speed: off";
        int period = 1100 - 1060 * value / 100;
        return "Blink speed: " + value + "% (" + period + " ms)";
    }

    private static int dp(Context ctx, int value) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP,
                value, ctx.getResources().getDisplayMetrics()));
    }

    private static int readIntFile(String path) {
        FileInputStream in = null;
        try {
            in = new FileInputStream(path);
            byte[] buf = new byte[16];
            int n = in.read(buf);
            if (n <= 0) return 0;
            return Integer.parseInt(new String(buf, 0, n, "US-ASCII").trim());
        } catch (Throwable t) {
            return 0;
        } finally {
            if (in != null) try { in.close(); } catch (Throwable ignored) { }
        }
    }

    private static void writeIntFile(String path, int value) {
        FileOutputStream out = null;
        try {
            out = new FileOutputStream(path);
            out.write((Integer.toString(value) + "\n").getBytes("US-ASCII"));
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": write " + path + ": " + t);
        } finally {
            if (out != null) try { out.close(); } catch (Throwable ignored) { }
        }
    }
}
