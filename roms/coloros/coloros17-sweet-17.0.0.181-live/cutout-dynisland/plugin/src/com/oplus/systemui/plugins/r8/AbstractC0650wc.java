package com.oplus.systemui.plugins.r8;

import android.graphics.drawable.Icon;
import android.net.Uri;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0650wc {
    public static int a(Object obj) {
        return ((Icon) obj).getResId();
    }

    public static String b(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    public static int c(Object obj) {
        return ((Icon) obj).getType();
    }

    public static Uri d(Object obj) {
        return ((Icon) obj).getUri();
    }
}
