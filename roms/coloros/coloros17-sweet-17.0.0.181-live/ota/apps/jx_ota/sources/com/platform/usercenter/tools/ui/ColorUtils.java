package com.platform.usercenter.tools.ui;

import android.graphics.Color;
import com.platform.usercenter.tools.UCBasicUtils;
import r.d;

/* JADX INFO: loaded from: classes2.dex */
public final class ColorUtils {
    private ColorUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static int getColor(int i9) {
        return d.a(UCBasicUtils.sContext, i9);
    }

    public static int getRandomColor() {
        return getRandomColor(true);
    }

    public static String int2ArgbString(int i9) {
        String hexString = Integer.toHexString(i9);
        while (hexString.length() < 6) {
            hexString = "0".concat(hexString);
        }
        while (hexString.length() < 8) {
            hexString = "f".concat(hexString);
        }
        return "#".concat(hexString);
    }

    public static String int2RgbString(int i9) {
        String hexString = Integer.toHexString(i9 & 16777215);
        while (hexString.length() < 6) {
            hexString = "0".concat(hexString);
        }
        return "#".concat(hexString);
    }

    public static int setAlphaComponent(int i9, float f3) {
        return (i9 & 16777215) | (((int) ((f3 * 255.0f) + 0.5f)) << 24);
    }

    public static int setBlueComponent(int i9, float f3) {
        return (i9 & (-256)) | ((int) ((f3 * 255.0f) + 0.5f));
    }

    public static int setGreenComponent(int i9, float f3) {
        return (i9 & (-65281)) | (((int) ((f3 * 255.0f) + 0.5f)) << 8);
    }

    public static int setRedComponent(int i9, float f3) {
        return (i9 & (-16711681)) | (((int) ((f3 * 255.0f) + 0.5f)) << 16);
    }

    public static int string2Int(String str) {
        return Color.parseColor(str);
    }

    public static int getRandomColor(boolean z10) {
        return (z10 ? ((int) (Math.random() * 256.0d)) << 24 : -16777216) | ((int) (Math.random() * 1.6777216E7d));
    }

    public static int setAlphaComponent(int i9, int i10) {
        return (i9 & 16777215) | (i10 << 24);
    }

    public static int setBlueComponent(int i9, int i10) {
        return (i9 & (-256)) | i10;
    }

    public static int setGreenComponent(int i9, int i10) {
        return (i9 & (-65281)) | (i10 << 8);
    }

    public static int setRedComponent(int i9, int i10) {
        return (i9 & (-16711681)) | (i10 << 16);
    }
}
