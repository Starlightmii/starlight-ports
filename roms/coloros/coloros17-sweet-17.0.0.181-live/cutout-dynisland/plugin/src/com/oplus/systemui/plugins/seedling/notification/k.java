package com.oplus.systemui.plugins.seedling.notification;

import com.oplus.systemui.plugins.livealert.lib.SourceType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class k {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[SourceType.values().length];
        try {
            SourceType sourceType = SourceType.SOURCE_SEEDLING;
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            SourceType sourceType2 = SourceType.SOURCE_SEEDLING;
            iArr[1] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            SourceType sourceType3 = SourceType.SOURCE_SEEDLING;
            iArr[2] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
