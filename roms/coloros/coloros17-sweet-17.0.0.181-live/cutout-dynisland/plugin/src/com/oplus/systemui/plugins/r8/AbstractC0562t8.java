package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.t8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0562t8 {
    public static final F8 a;

    static {
        String property;
        kotlinx.coroutines.android.a aVar;
        F8 f8;
        int i = AbstractC0215gn.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            R8 r8 = R8.a;
            aVar = Nf.a;
            kotlinx.coroutines.android.a aVar2 = aVar.e;
            if (aVar == null) {
                f8 = aVar;
                f8 = kotlinx.coroutines.d.j;
            }
        } else {
            f8 = kotlinx.coroutines.d.j;
        }
        f8 = aVar;
        a = f8;
    }
}
