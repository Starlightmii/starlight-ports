package com.oplus.systemui.plugins.seedling.capsule.animation;

import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class L {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[StatusBarAnimationType.values().length];
        try {
            iArr[StatusBarAnimationType.EXPAND_OUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        a = iArr;
    }
}
