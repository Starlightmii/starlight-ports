package com.pantanal.server.content.utils;

import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.F2;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class Constants {
    public static final Constants INSTANCE = new Constants();

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelType {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int NEW_CHANNEL = 2;
        public static final int OLD_CHANNEL = 1;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final Map<Integer, String> DES_CHANNEL_TYPE = kotlin.collections.a.J(new Pair(1, "old_channel"), new Pair(2, "new_channel"));
            public static final int NEW_CHANNEL = 2;
            public static final int OLD_CHANNEL = 1;

            private Companion() {
            }

            public final Map<Integer, String> getDES_CHANNEL_TYPE() {
                return DES_CHANNEL_TYPE;
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface EntranceType {
        public static final int ALL = 0;
        public static final int AOD = 4;
        public static final int ASSISTANT = 1;
        public static final int CAPSULE = 32;
        public static final String CAR_ENTRY_PREFIX = "car";
        public static final int CAR_LAUNCHER = 4096;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int HEADSET = 128;
        public static final int LAUNCHER = 2;
        public static final int LOCK_SCREEN = 64;
        public static final int NOTIFICATION = 16;
        public static final int SECONDARY_LAUNCHER = 1024;
        public static final int SECONDARY_LOCKSCREEN = 256;
        public static final int SECONDARY_NOTIFICATION = 512;
        public static final int STATUS_BAR = 8;
        public static final String TAG = "EntranceType";
        public static final int UNDEFINED = -1;

        public static final class Companion {
            public static final int ALL = 0;
            public static final int AOD = 4;
            public static final int ASSISTANT = 1;
            private static final int BASE_ENTRY_ONE = 1;
            public static final int CAPSULE = 32;
            public static final String CAR_ENTRY_PREFIX = "car";
            public static final int CAR_LAUNCHER = 4096;
            public static final int HEADSET = 128;
            public static final int LAUNCHER = 2;
            public static final int LOCK_SCREEN = 64;
            public static final int NOTIFICATION = 16;
            public static final int SECONDARY_LAUNCHER = 1024;
            public static final int SECONDARY_LOCKSCREEN = 256;
            public static final int SECONDARY_NOTIFICATION = 512;
            public static final int STATUS_BAR = 8;
            public static final String TAG = "EntranceType";
            public static final int UNDEFINED = -1;
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final Set<Integer> ASSISTANT_LAUNCHER = AbstractC0594uc.E(1, 2);
            private static final Set<Integer> NOTIFICATION_LOCK_SCREEN = AbstractC0594uc.E(16, 64);
            private static final int[] VALID_ENTRANCE = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 4096};
            private static final Map<Integer, String> DES_SUPPORT_ENTRANCE_MAP = kotlin.collections.a.J(new Pair(2, "launcher"), new Pair(1, "assistantscreen"), new Pair(4, "aod"), new Pair(8, "statusbar"), new Pair(16, "notification"), new Pair(32, "capsule"), new Pair(64, "lockscreen"), new Pair(128, "headset"), new Pair(256, "secondaryLockScreen"), new Pair(512, "secondaryNotification"), new Pair(1024, "secondarylauncher"), new Pair(4096, "cardesktop"));

            private Companion() {
            }

            public final Set<Integer> getASSISTANT_LAUNCHER() {
                return ASSISTANT_LAUNCHER;
            }

            public final Map<Integer, String> getDES_SUPPORT_ENTRANCE_MAP() {
                return DES_SUPPORT_ENTRANCE_MAP;
            }

            public final Set<Integer> getNOTIFICATION_LOCK_SCREEN() {
                return NOTIFICATION_LOCK_SCREEN;
            }

            public final int[] getVALID_ENTRANCE() {
                return VALID_ENTRANCE;
            }

            public final boolean isLite(int i) {
                return i == 64 || i == 16 || i == 4 || i == 8 || i == 128 || i == 256 || i == 512;
            }

            public final boolean isValid(int i) {
                return F2.P(VALID_ENTRANCE, i);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface EventCode {
        public static final int CLICK = 1;
        public static final int CLOSE_NOTICE = 6;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int EXPOSE = 2;
        public static final int FIRST_RECOMMEND = 5;
        public static final int LOAD_FAILED = 4;
        public static final int UNINTERESTED = 32;
        public static final int UNRECOMMENDED = 3;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int CLICK = 1;
            public static final int CLOSE_NOTICE = 6;
            public static final int EXPOSE = 2;
            public static final int FIRST_RECOMMEND = 5;
            public static final int LOAD_FAILED = 4;
            public static final int UNINTERESTED = 32;
            public static final int UNRECOMMENDED = 3;

            private Companion() {
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface IntentCategory {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int INTENT_FROM_CLOUD = 1;
        public static final int INTENT_FROM_DT_USER_HABIT = 2;
        public static final int INTENT_FROM_GUARANTEED = 3;
        public static final int INTENT_FROM_OPT_REC = 4;
        public static final int INTENT_FROM_RULE = 0;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int INTENT_FROM_CLOUD = 1;
            public static final int INTENT_FROM_DT_USER_HABIT = 2;
            public static final int INTENT_FROM_GUARANTEED = 3;
            public static final int INTENT_FROM_OPT_REC = 4;
            public static final int INTENT_FROM_RULE = 0;

            private Companion() {
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SeedlingType {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int IMMEDIATE = 2;
        public static final int LIVE_TYPE = 1;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int IMMEDIATE = 2;
            public static final int LIVE_TYPE = 1;

            private Companion() {
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ServiceCategory {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int NON_SYSTEM_SERVICE = 1;
        public static final int SYSTEM_SERVICE = 2;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final Map<Integer, String> DES_SERVICE_CATEGORY = kotlin.collections.a.J(new Pair(1, "non_system_service"), new Pair(2, "system_service"));
            public static final int NON_SYSTEM_SERVICE = 1;
            public static final int SYSTEM_SERVICE = 2;

            private Companion() {
            }

            public final Map<Integer, String> getDES_SERVICE_CATEGORY() {
                return DES_SERVICE_CATEGORY;
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ServiceType {
        public static final int APP = 2;
        public static final int CONTENT_OPERATION = 3;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int INSTANT = 1;
        public static final int OPERATION_WIDGET = 5;
        public static final int SEEDLING = 100;
        public static final int SERVICE = 4;

        public static final class Companion {
            public static final int APP = 2;
            public static final int CONTENT_OPERATION = 3;
            public static final int INSTANT = 1;
            public static final int OPERATION_WIDGET = 5;
            public static final int SEEDLING = 100;
            public static final int SERVICE = 4;
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final Map<Integer, String> DES_SERVICE_TYPE = kotlin.collections.a.J(new Pair(1, "instant"), new Pair(2, "assistant"), new Pair(3, "content_operation"), new Pair(4, "service"), new Pair(5, "widget"), new Pair(100, "seedling"));

            private Companion() {
            }

            public final Map<Integer, String> getDES_SERVICE_TYPE() {
                return DES_SERVICE_TYPE;
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Size {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int FOUR_PLUS_FOUR = 3;
        public static final int NOTIFICATION_LG = 9;
        public static final int NOTIFICATION_MD = 8;
        public static final int NOTIFICATION_SM = 7;
        public static final int N_PLUS_FOUR = 4;
        public static final int ONE_PLUS_TWO = 5;
        public static final int SIZE_DEFAULT = 1000;
        public static final int TWO_PLUS_FOUR = 2;
        public static final int TWO_PLUS_TWO = 1;
        public static final int WIDGET_ONE_PLUS_ONE = 6;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int FOUR_PLUS_FOUR = 3;
            public static final int NOTIFICATION_LG = 9;
            public static final int NOTIFICATION_MD = 8;
            public static final int NOTIFICATION_SM = 7;
            public static final int N_PLUS_FOUR = 4;
            public static final int ONE_PLUS_TWO = 5;
            public static final int SIZE_DEFAULT = 1000;
            public static final int TWO_PLUS_FOUR = 2;
            public static final int TWO_PLUS_TWO = 1;
            public static final int WIDGET_ONE_PLUS_ONE = 6;

            private Companion() {
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface UseTemplate {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int DEFAULT = 0;
        public static final int DESKTOP = 1;
        public static final int NOTIFICATION = 2;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int DEFAULT = 0;
            public static final int DESKTOP = 1;
            public static final int NOTIFICATION = 2;

            private Companion() {
            }
        }
    }

    private Constants() {
    }
}
