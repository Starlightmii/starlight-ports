package com.oplus.systemui.livealert.notification.common;

import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[EntryType.values().length];
        try {
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            EntryType entryType = EntryType.ENTRY_STATUS_BAR;
            iArr[1] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            EntryType entryType2 = EntryType.ENTRY_STATUS_BAR;
            iArr[2] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[ViewSize.values().length];
        try {
            iArr2[1] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            ViewSize viewSize = ViewSize.b;
            iArr2[2] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            ViewSize viewSize2 = ViewSize.b;
            iArr2[3] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            ViewSize viewSize3 = ViewSize.b;
            iArr2[4] = 4;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
