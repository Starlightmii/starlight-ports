package com.pantanal.server.content.upkmanage.entity;

import com.oplus.systemui.plugins.r8.C0189fp;
import com.oplus.systemui.plugins.r8.InterfaceC0631vl;

/* JADX INFO: loaded from: classes2.dex */
public final class UpkConfig {
    private static final String CAR = "car";
    public static final C0189fp Companion = new C0189fp();
    private static final String DESKTOP = "desktop";
    private static final String NOTIFICATION = "notification";
    private final Runtime runtime;

    public static final class Runtime {

        @InterfaceC0631vl("support-hardware")
        private final SupportHardware supportHardware;

        public static final class SupportHardware {
            private final Device[] device;

            public static final class Device {
                private final String type;

                @InterfaceC0631vl("use-template")
                private final String useTemplate;

                public final String getType() {
                    return this.type;
                }

                public final String getUseTemplate() {
                    return this.useTemplate;
                }
            }

            public final Device[] getDevice() {
                return this.device;
            }
        }

        public final SupportHardware getSupportHardware() {
            return this.supportHardware;
        }
    }

    public final Runtime getRuntime() {
        return this.runtime;
    }
}
