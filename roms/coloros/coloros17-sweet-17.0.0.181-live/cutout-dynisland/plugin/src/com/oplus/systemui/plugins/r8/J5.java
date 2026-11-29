package com.oplus.systemui.plugins.r8;

import pantanal.app.bean.CardCategory;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class J5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[CardCategory.values().length];
        try {
            iArr[CardCategory.INSTANT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CardCategory.APP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CardCategory.APP_DRAGONFLY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
