package com.oplus.systemui.plugins.shared.template.page.factory;

import com.oplus.systemui.plugins.shared.data.model.LiveAlertMiniCardStyle;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[LiveAlertMiniCardStyle.values().length];
        try {
            LiveAlertMiniCardStyle liveAlertMiniCardStyle = LiveAlertMiniCardStyle.b;
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        a = iArr;
    }
}
