package com.oplus.systemui.plugins.seedling.util;

import android.os.Handler;
import android.os.HandlerThread;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: loaded from: classes.dex */
public final class b extends HandlerThread {
    public static final Object c = kotlin.a.a(LazyThreadSafetyMode.b, new com.oplus.systemui.plugins.seedling.notification.rule.c(4));
    public final InterfaceC0206ge b;

    public b() {
        super("SeedlingBg", -19);
        this.b = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(5));
    }

    public final Handler a() {
        return (Handler) this.b.getValue();
    }
}
