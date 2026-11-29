package com.oplus.systemui.plugins.r8;

import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.oh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0432oh {
    static {
        Logger.getLogger(AbstractC0432oh.class.getName());
    }

    public static C0404nh a(InputStream inputStream) {
        C0730z8 c0730z8 = new C0730z8(24);
        if (inputStream != null) {
            return new C0404nh(c0730z8, inputStream);
        }
        throw new IllegalArgumentException("in == null");
    }
}
