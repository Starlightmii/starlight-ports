package com.oplus.systemui.plugins.common.config;

import android.os.Build;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC0206ge a = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(6));
    public static final InterfaceC0206ge b = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(11));
    public static final InterfaceC0206ge c = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(12));
    public static final InterfaceC0206ge d = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(13));
    public static final InterfaceC0206ge e = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(14));
    public static final InterfaceC0206ge f = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(15));
    public static final InterfaceC0206ge g = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(16));
    public static final InterfaceC0206ge h = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(17));
    public static final InterfaceC0206ge i = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(7));
    public static final InterfaceC0206ge j = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(8));
    public static final InterfaceC0206ge k = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(9));
    public static final InterfaceC0206ge l = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(10));

    public static boolean a() {
        return (d() || ((Boolean) h.getValue()).booleanValue() || Build.VERSION.DEVICE_INITIAL_SDK_INT < 37) ? false : true;
    }

    public static boolean b() {
        return ((Boolean) f.getValue()).booleanValue();
    }

    public static boolean c() {
        return ((Boolean) b.getValue()).booleanValue();
    }

    public static boolean d() {
        return ((Boolean) a.getValue()).booleanValue();
    }
}
