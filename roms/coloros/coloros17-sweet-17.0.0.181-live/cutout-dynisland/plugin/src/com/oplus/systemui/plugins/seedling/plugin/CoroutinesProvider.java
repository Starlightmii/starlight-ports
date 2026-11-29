package com.oplus.systemui.plugins.seedling.plugin;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Um;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class CoroutinesProvider {
    public static final CoroutinesProvider INSTANCE = new CoroutinesProvider();
    private static final String TAG = "CoroutinesProvider";
    private static boolean destroyed;
    private static InterfaceC0172f8 pluginMainScope;

    static {
        Um um = new Um();
        R8 r8 = R8.a;
        pluginMainScope = AbstractC0200g8.a(CoroutineContext.Element.DefaultImpls.plus(um, Nf.a.e));
    }

    private CoroutinesProvider() {
    }

    public final InterfaceC0172f8 getMainScope() {
        if (destroyed) {
            o.h("Base", TAG, "get destroyed provider", new IllegalStateException("provider destroyed"));
        }
        InterfaceC0172f8 interfaceC0172f8 = pluginMainScope;
        if (interfaceC0172f8 != null) {
            return interfaceC0172f8;
        }
        Um um = new Um();
        R8 r8 = R8.a;
        return AbstractC0200g8.a(CoroutineContext.Element.DefaultImpls.plus(um, Nf.a.e));
    }

    public final void onDestroy() {
        InterfaceC0172f8 interfaceC0172f8 = pluginMainScope;
        if (interfaceC0172f8 != null) {
            AbstractC0200g8.c(interfaceC0172f8);
        }
        pluginMainScope = null;
        destroyed = true;
    }
}
