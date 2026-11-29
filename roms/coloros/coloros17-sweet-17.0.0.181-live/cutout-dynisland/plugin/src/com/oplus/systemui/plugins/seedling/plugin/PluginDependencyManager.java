package com.oplus.systemui.plugins.seedling.plugin;

import com.heytap.log.core.bean.c;
import com.oplus.systemui.plugins.baseservice.common.b;
import com.oplus.systemui.plugins.baseservice.common.g;
import com.oplus.systemui.plugins.baseservice.d;
import com.oplus.systemui.plugins.baseservice.e;
import com.oplus.systemui.plugins.baseservice.f;
import com.oplus.systemui.plugins.baseservice.i;
import com.oplus.systemui.plugins.seedling.state.q;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PluginDependencyManager {
    private final com.oplus.systemui.plugins.baseservice.common.a lifecycleOwnerImpl;
    private final e liveAlertDependencyProvider;

    public PluginDependencyManager(com.oplus.systemui.plugins.baseservice.common.a lifecycleOwnerImpl) {
        Intrinsics.checkNotNullParameter(lifecycleOwnerImpl, "lifecycleOwnerImpl");
        this.lifecycleOwnerImpl = lifecycleOwnerImpl;
        e eVar = new e();
        this.liveAlertDependencyProvider = eVar;
        eVar.a(com.oplus.systemui.plugins.baseservice.common.a.class, lifecycleOwnerImpl);
        b bVar = (b) lifecycleOwnerImpl;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(this, "observer");
        synchronized (bVar.b) {
            try {
                if (bVar.b.contains(this)) {
                    bVar.b.remove(this);
                    bVar.b.add(this);
                } else {
                    bVar.b.add(this);
                    int i = bVar.c;
                    if (i == 0) {
                        onDestroy(bVar);
                        Unit unit = Unit.a;
                    } else if (i != 1) {
                        if (i == 2) {
                            onCreate(bVar);
                            onBindStub(bVar);
                        }
                        Unit unit2 = Unit.a;
                    } else {
                        onCreate(bVar);
                        Unit unit3 = Unit.a;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onBindStub(com.oplus.systemui.plugins.baseservice.common.a owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    public void onCreate(com.oplus.systemui.plugins.baseservice.common.a owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.liveAlertDependencyProvider.a(LiveAlertStarterResolver.class, new LiveAlertStarterResolver());
        this.liveAlertDependencyProvider.a(f.class, new f());
        e eVar = this.liveAlertDependencyProvider;
        c cVar = com.oplus.systemui.plugins.baseservice.b.j;
        eVar.a(com.oplus.systemui.plugins.baseservice.b.class, cVar.o(((b) this.lifecycleOwnerImpl).a));
        this.liveAlertDependencyProvider.a(com.oplus.systemui.plugins.baseservice.b.class, cVar.o(((b) this.lifecycleOwnerImpl).a));
        this.liveAlertDependencyProvider.a(i.class, i.h.p(((b) this.lifecycleOwnerImpl).a));
        com.oplus.systemui.plugins.baseservice.launcher.c cVar2 = new com.oplus.systemui.plugins.baseservice.launcher.c();
        this.liveAlertDependencyProvider.a(com.oplus.systemui.plugins.baseservice.launcher.a.class, cVar2);
        this.liveAlertDependencyProvider.a(com.oplus.systemui.plugins.baseservice.launcher.b.class, cVar2);
        com.oplus.systemui.plugins.baseservice.config.a aVar = new com.oplus.systemui.plugins.baseservice.config.a();
        this.liveAlertDependencyProvider.a(com.oplus.systemui.plugins.baseservice.config.a.class, aVar);
        this.liveAlertDependencyProvider.a(com.oplus.systemui.plugins.baseservice.config.a.class, aVar);
        com.oplus.systemui.plugins.baseservice.notification.c cVar3 = new com.oplus.systemui.plugins.baseservice.notification.c();
        this.liveAlertDependencyProvider.a(com.oplus.systemui.plugins.baseservice.notification.b.class, cVar3);
        this.liveAlertDependencyProvider.a(com.oplus.systemui.plugins.baseservice.notification.a.class, cVar3);
        this.liveAlertDependencyProvider.a(d.class, q.i.D());
        this.liveAlertDependencyProvider.a(com.oplus.systemui.plugins.baseservice.common.d.class, new com.oplus.systemui.plugins.baseservice.common.d(0));
        this.liveAlertDependencyProvider.a(g.class, new g());
        com.oplus.systemui.plugins.baseservice.keyguard.d dVar = new com.oplus.systemui.plugins.baseservice.keyguard.d();
        this.liveAlertDependencyProvider.a(com.oplus.systemui.plugins.baseservice.keyguard.c.class, dVar);
        this.liveAlertDependencyProvider.a(com.oplus.systemui.plugins.baseservice.keyguard.b.class, dVar);
    }

    public void onDestroy(com.oplus.systemui.plugins.baseservice.common.a owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        b bVar = (b) this.lifecycleOwnerImpl;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(this, "observer");
        synchronized (bVar.b) {
            bVar.b.remove(this);
        }
    }
}
