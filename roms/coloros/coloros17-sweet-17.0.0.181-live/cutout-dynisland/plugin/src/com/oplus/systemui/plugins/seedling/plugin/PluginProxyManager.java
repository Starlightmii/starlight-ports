package com.oplus.systemui.plugins.seedling.plugin;

import android.util.ArrayMap;
import com.oplus.systemui.livealert.template.factory.b;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.notification.rule.c;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class PluginProxyManager {
    private static final String TAG = "PluginProxyManager";
    private final ArrayMap<Class<?>, Object> mProxyMap = new ArrayMap<>();
    public static final Companion Companion = new Companion(null);
    private static final InterfaceC0206ge instance$delegate = kotlin.a.a(LazyThreadSafetyMode.b, new c(2));

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PluginProxyManager getInstance() {
            return (PluginProxyManager) PluginProxyManager.instance$delegate.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PluginProxyManager instance_delegate$lambda$1() {
        return new PluginProxyManager();
    }

    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v5, types: [T] */
    public final <T> T getProxy(String cls) {
        ?? r4;
        Intrinsics.checkNotNullParameter(cls, "cls");
        o.t("Base", TAG, "getProxy cls" + cls);
        com.oplus.systemui.livealert.template.factory.a aVar = b.a;
        T t = (T) b.b;
        if (t != null) {
            return t;
        }
        synchronized (aVar) {
            boolean z = (T) b.b;
            r4 = z;
            if (!z) {
                b bVar = (T) new b();
                b.b = bVar;
                r4 = bVar;
            }
        }
        return (T) r4;
    }

    public final <T> void putProxy(Class<T> cls, T t) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        synchronized (this.mProxyMap) {
            this.mProxyMap.put(cls, t);
        }
    }
}
