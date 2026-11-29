package com.oplus.systemui.plugins.r8;

import java.sql.Date;
import java.sql.Timestamp;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ym, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0716ym {
    public static final boolean a;
    public static final C2 b;
    public static final C2 c;
    public static final C2 d;

    static {
        boolean z;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
        if (!z) {
            b = null;
            c = null;
            d = null;
        } else {
            new C0534s8(Date.class);
            new C0534s8(Timestamp.class);
            b = C0660wm.c;
            c = C0660wm.d;
            d = C0688xm.c;
        }
    }
}
