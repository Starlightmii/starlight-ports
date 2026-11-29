package com.oplus.systemui.plugins.seedling.data.interactor;

import com.oplus.systemui.plugins.baseservice.keyguard.LockNtfMode;
import com.oplus.systemui.plugins.livealert.lib.SourceType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[LockNtfMode.values().length];
        try {
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LockNtfMode lockNtfMode = LockNtfMode.b;
            iArr[1] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LockNtfMode lockNtfMode2 = LockNtfMode.b;
            iArr[2] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[SourceType.values().length];
        try {
            iArr2[0] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr2;
    }
}
