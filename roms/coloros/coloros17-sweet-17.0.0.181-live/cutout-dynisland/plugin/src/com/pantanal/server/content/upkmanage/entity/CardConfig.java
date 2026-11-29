package com.pantanal.server.content.upkmanage.entity;

import com.oplus.systemui.plugins.r8.C0316kd;
import com.oplus.systemui.plugins.r8.InterfaceC0631vl;

/* JADX INFO: loaded from: classes2.dex */
public final class CardConfig {

    @InterfaceC0631vl("click")
    private final C0316kd clicks;
    private final C0316kd eventWhiteList;
    private final Host host;

    public static final class Host {
        private final String componentName;
        private final String packageName;

        public final String getComponentName() {
            return this.componentName;
        }

        public final String getPackageName() {
            return this.packageName;
        }
    }

    public final C0316kd getClicks() {
        return this.clicks;
    }

    public final C0316kd getEventWhiteList() {
        return this.eventWhiteList;
    }

    public final Host getHost() {
        return this.host;
    }
}
