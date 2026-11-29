package com.oplus.systemui.plugins.r8;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0648wa {
    public static File[] a(Context context) {
        return context.getExternalMediaDirs();
    }
}
