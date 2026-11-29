package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.statemachine.event.AnimatorStatus;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[AnimatorStatus.values().length];
        try {
            AnimatorStatus animatorStatus = AnimatorStatus.b;
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            AnimatorStatus animatorStatus2 = AnimatorStatus.b;
            iArr[2] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
