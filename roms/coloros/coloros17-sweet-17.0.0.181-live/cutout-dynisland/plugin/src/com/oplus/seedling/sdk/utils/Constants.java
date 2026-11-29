package com.oplus.seedling.sdk.utils;

import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.F2;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: loaded from: classes2.dex */
public final class Constants {
    public static final String DECISION_CARD_CONFIG = "decision_card_config";
    public static final int IMPORTANCE_1_SHOW_IN_LAUNCHER_ASSISTANT = 1;
    public static final int IMPORTANCE_2_RESERVED = 2;
    public static final int IMPORTANCE_3_NORMAL = 3;
    public static final int IMPORTANCE_4_IMPOTANT = 4;
    public static final int IMPORTANCE_5_VERY_IMPORTTANT = 5;
    public static final Constants INSTANCE = new Constants();
    public static final String PACKAGE_NAME_UMS = "com.oplus.pantanal.ums";

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelType {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int NEW_CHANNEL = 2;
        public static final int OLD_CHANNEL = 1;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final Map<Integer, String> DES_CHANNEL_TYPE = a.J(new Pair(1, "old_channel"), new Pair(2, "new_channel"));
            public static final int NEW_CHANNEL = 2;
            public static final int OLD_CHANNEL = 1;

            private Companion() {
            }

            public final Map<Integer, String> getDES_CHANNEL_TYPE() {
                return DES_CHANNEL_TYPE;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface EntranceType {
        public static final int ALL = 0;
        public static final int AOD = 4;
        public static final int ASSISTANT = 1;
        public static final int CALENDAR = 8192;
        public static final int CAPSULE = 32;
        public static final int CAR_LAUNCHER = 4096;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int FULL_SEARCH = 32768;
        public static final int HEADSET = 128;
        public static final int LAUNCHER = 2;
        public static final int LOCK_SCREEN = 64;
        public static final int NOTIFICATION = 16;
        public static final int PERSISTENT_CONTAINER = 131072;
        public static final int POI = 262144;
        public static final int SECONDARY_LOCKSCREEN = 256;
        public static final int SECONDARY_NOTIFICATION = 512;
        public static final int SECONDARY_SECONDARY_LAUNCHER = 1024;
        public static final int SEEDING_HOST_APP = 1073741824;
        public static final int SPEECH_ASSISTANT = 16384;
        public static final int STATUS_BAR = 8;
        public static final String TAG = "EntranceType";
        public static final int UMS_AI_FLOW = 65536;
        public static final int UNDEFINED = -1;
        public static final int WATCH = 2048;

        public static final class Companion {
            public static final int ALL = 0;
            public static final int AOD = 4;
            public static final int ASSISTANT = 1;
            private static final int BASE_ENTRY_ONE = 1;
            public static final int CALENDAR = 8192;
            public static final int CAPSULE = 32;
            public static final int CAR_LAUNCHER = 4096;
            public static final int FULL_SEARCH = 32768;
            public static final int HEADSET = 128;
            public static final int LAUNCHER = 2;
            public static final int LOCK_SCREEN = 64;
            public static final int NOTIFICATION = 16;
            public static final int PERSISTENT_CONTAINER = 131072;
            public static final int POI = 262144;
            public static final int SECONDARY_LOCKSCREEN = 256;
            public static final int SECONDARY_NOTIFICATION = 512;
            public static final int SECONDARY_SECONDARY_LAUNCHER = 1024;
            public static final int SEEDING_HOST_APP = 1073741824;
            public static final int SPEECH_ASSISTANT = 16384;
            public static final int STATUS_BAR = 8;
            public static final String TAG = "EntranceType";
            public static final int UMS_AI_FLOW = 65536;
            public static final int UNDEFINED = -1;
            public static final int WATCH = 2048;
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final Set<Integer> ASSISTANT_LAUNCHER = AbstractC0594uc.E(1, 2);
            private static final Set<Integer> NOTIFICATION_LOCK_SCREEN = AbstractC0594uc.E(16, 64);
            private static final int[] VALID_ENTRANCE = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 2048, 4096, 8192, 16384, 32768, 65536, 131072, 262144, 1073741824};
            private static final Map<Integer, String> DES_SUPPORT_ENTRANCE_MAP = a.J(new Pair(2, "launcher"), new Pair(1, "assistantscreen"), new Pair(4, "aod"), new Pair(8, "statusbar"), new Pair(16, "notification"), new Pair(32, "capsule"), new Pair(64, "lockscreen"), new Pair(128, "headset"), new Pair(256, "secondaryLockScreen"), new Pair(512, "secondaryNotification"), new Pair(2048, "watch"), new Pair(4096, "car launcher"), new Pair(8192, "calendar"), new Pair(16384, "speech_assistant"), new Pair(32768, "full_search"), new Pair(131072, "persistent_container"), new Pair(65536, "ums_ai_flow"), new Pair(262144, "poi"), new Pair(1073741824, "seedling_host_app"));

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

            public final boolean isValid(int i) {
                return F2.P(VALID_ENTRANCE, i);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
        public static final int CARD_CONFIG_ERROR = 2006;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int HOST_USE_ERROR = 2003;
        public static final int INTERRUPT_BY_ENTRANCE = 2007;
        public static final int SERVICE_ID_ERROR = 2004;
        public static final int TASK_IS_CANCELED = 2005;
        public static final int UPK_COPY_ERROR = 2001;
        public static final int UPK_LOAD_ERROR = 2002;
        public static final int WAIT_CARD_DATA_TIME_OUT = 2008;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int CARD_CONFIG_ERROR = 2006;
            public static final int HOST_USE_ERROR = 2003;
            public static final int INTERRUPT_BY_ENTRANCE = 2007;
            public static final int SERVICE_ID_ERROR = 2004;
            public static final int TASK_IS_CANCELED = 2005;
            public static final int UPK_COPY_ERROR = 2001;
            public static final int UPK_LOAD_ERROR = 2002;
            public static final int WAIT_CARD_DATA_TIME_OUT = 2008;

            private Companion() {
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface EventCode {
        public static final int CLICK = 1;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int EXPOSE = 2;
        public static final int FIRST_RECOMMEND = 5;
        public static final int INTENT_REMOVE_ORDER_VIEW = 8;
        public static final int INTENT_SERVICE_CLOSE = 10;
        public static final int INTENT_SERVICE_CLOSE_ONCE = 6;
        public static final int LOAD_FAILED = 4;
        public static final int REPLACE_EXTEND_TIME = 7;
        public static final int SCENE_SERVICE_COMPOSE_FAILED = 9;
        public static final int UNRECOMMENDED = 3;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int CLICK = 1;
            public static final int EXPOSE = 2;
            public static final int FIRST_RECOMMEND = 5;
            public static final int INTENT_REMOVE_ORDER_VIEW = 8;
            public static final int INTENT_SERVICE_CLOSE = 10;
            public static final int INTENT_SERVICE_CLOSE_ONCE = 6;
            public static final int LOAD_FAILED = 4;
            public static final int REPLACE_EXTEND_TIME = 7;
            public static final int SCENE_SERVICE_COMPOSE_FAILED = 9;
            public static final int UNRECOMMENDED = 3;

            private Companion() {
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GroupPriority {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int T0 = 1;
        public static final int T1 = 2;
        public static final int T2 = 3;
        public static final int T3 = 4;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int T0 = 1;
            public static final int T1 = 2;
            public static final int T2 = 3;
            public static final int T3 = 4;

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
        public static final int INTENT_FROM_RULE = 0;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int INTENT_FROM_CLOUD = 1;
            public static final int INTENT_FROM_DT_USER_HABIT = 2;
            public static final int INTENT_FROM_GUARANTEED = 3;
            public static final int INTENT_FROM_RULE = 0;

            private Companion() {
            }
        }
    }

    public static final class LiteUleView {
        public static final String CARD_MODE_WIDGET_1_1 = "widget_1*1";
        public static final LiteUleView INSTANCE = new LiteUleView();
        public static final String NOTIFICATION_LG = "notification_lg";
        public static final String NOTIFICATION_MD = "notification_md";
        public static final String NOTIFICATION_SM = "notification_sm";

        private LiteUleView() {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RemoteSize {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String DEFAULT = "default";
        public static final String NOTIFICATION_LG = "notification_lg";
        public static final String NOTIFICATION_MD = "notification_md";
        public static final String NOTIFICATION_SM = "notification_sm";
        public static final String ONE_PLUS_TWO = "1*2";
        public static final String TWO_PLUS_FOUR = "2*4";
        public static final String TWO_PLUS_TWO = "2*2";

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String DEFAULT = "default";
            public static final String NOTIFICATION_LG = "notification_lg";
            public static final String NOTIFICATION_MD = "notification_md";
            public static final String NOTIFICATION_SM = "notification_sm";
            public static final String ONE_PLUS_TWO = "1*2";
            public static final String TWO_PLUS_FOUR = "2*4";
            public static final String TWO_PLUS_TWO = "2*2";

            private Companion() {
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SeedlingType {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int IMMEDIATE = 2;
        public static final int LIVE = 1;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int IMMEDIATE = 2;
            public static final int LIVE = 1;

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
            private static final Map<Integer, String> DES_SERVICE_CATEGORY = a.J(new Pair(1, "non_system_service"), new Pair(2, "system_service"));
            public static final int NON_SYSTEM_SERVICE = 1;
            public static final int SYSTEM_SERVICE = 2;

            private Companion() {
            }

            public final Map<Integer, String> getDES_SERVICE_CATEGORY() {
                return DES_SERVICE_CATEGORY;
            }
        }
    }

    public static final class ServiceInfoConstants {
        public static final ServiceInfoConstants INSTANCE = new ServiceInfoConstants();
        public static final int NOT_SUPPORT_STRONG_REMIND = 1;
        public static final int SUPPORT_STRONG_REMIND = 2;

        private ServiceInfoConstants() {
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
            private static final Map<Integer, String> DES_SERVICE_TYPE = a.J(new Pair(1, "instant"), new Pair(2, "assistant"), new Pair(3, "content_operation"), new Pair(4, "service"), new Pair(5, "widget"), new Pair(100, "seedling"));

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
        public static final int NOT_DEFINE = 0;
        public static final int N_PLUS_FOUR = 4;
        public static final int ONE_PLUS_ONE = 10;
        public static final int ONE_PLUS_TWO = 5;
        public static final int SIZE_DEFAULT = 1000;
        public static final int TWO_PLUS_FOUR = 2;
        public static final int TWO_PLUS_TWO = 1;
        public static final int WIDGET_ONE_PLUS_ONE = 6;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final Map<Integer, String> ALL_VALID_SIZE_MAP;
            public static final int FOUR_PLUS_FOUR = 3;
            public static final int NOTIFICATION_LG = 9;
            public static final int NOTIFICATION_MD = 8;
            public static final int NOTIFICATION_SM = 7;
            public static final int NOT_DEFINE = 0;
            public static final int N_PLUS_FOUR = 4;
            public static final int ONE_PLUS_ONE = 10;
            public static final int ONE_PLUS_TWO = 5;
            public static final int SIZE_DEFAULT = 1000;
            private static final Map<Integer, String> SIZE_TO_LITE;
            private static final Map<Integer, String> SIZE_TO_STANDARD;
            public static final int TWO_PLUS_FOUR = 2;
            public static final int TWO_PLUS_TWO = 1;
            public static final int WIDGET_ONE_PLUS_ONE = 6;

            static {
                Map<Integer, String> mapJ = a.J(new Pair(5, "1*2"), new Pair(1, "2*2"), new Pair(2, "2*4"), new Pair(3, StandardUleView.CARD_MODE_4_4));
                SIZE_TO_STANDARD = mapJ;
                Map<Integer, String> mapJ2 = a.J(new Pair(6, LiteUleView.CARD_MODE_WIDGET_1_1), new Pair(7, "notification_sm"), new Pair(8, "notification_md"), new Pair(9, "notification_lg"));
                SIZE_TO_LITE = mapJ2;
                ALL_VALID_SIZE_MAP = a.L(mapJ2, mapJ);
            }

            private Companion() {
            }

            public final Map<Integer, String> getALL_VALID_SIZE_MAP() {
                return ALL_VALID_SIZE_MAP;
            }

            public final Map<Integer, String> getSIZE_TO_LITE() {
                return SIZE_TO_LITE;
            }

            public final Map<Integer, String> getSIZE_TO_STANDARD() {
                return SIZE_TO_STANDARD;
            }
        }
    }

    public static final class StandardUleView {
        public static final String CARD_MODE_1_2 = "1*2";
        public static final String CARD_MODE_2_2 = "2*2";
        public static final String CARD_MODE_2_4 = "2*4";
        public static final String CARD_MODE_4_4 = "4*4";
        public static final StandardUleView INSTANCE = new StandardUleView();

        private StandardUleView() {
        }
    }

    public static final class UseTemplate {
        public static final int DEFAULT = 0;
        public static final int DESKTOP = 1;
        public static final UseTemplate INSTANCE = new UseTemplate();
        public static final int NOTIFICATION = 2;

        private UseTemplate() {
        }
    }

    private Constants() {
    }
}
