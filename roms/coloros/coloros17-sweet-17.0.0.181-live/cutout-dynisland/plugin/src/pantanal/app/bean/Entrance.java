package pantanal.app.bean;

import com.heytap.log.a;
import com.oplus.systemui.livealert.seedling.source.SeedlingServerProvider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import pantanal.annotaions.EntranceType;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
public enum Entrance {
    UNKNOWN(-1, -1, "", ""),
    ASSISTANT(1, 0, "com.oplus.card.server.provider", "card_service"),
    LAUNCHER(2, 1, "com.oplus.card.server.launcher.provider", "card_service_launcher"),
    LOCK_SCREEN(64, 5, SeedlingServerProvider.PROVIDER_AUTHORITY, "seedling_client_lockscreen"),
    CAPSULE(32, 6, "", "seedling_client_capsule"),
    STATUS_BAR(8, 20, SeedlingServerProvider.PROVIDER_AUTHORITY, "seedling_client_statusbar"),
    NOTIFICATION(16, 30, SeedlingServerProvider.PROVIDER_AUTHORITY, "seedling_client_notification"),
    AOD(4, 40, SeedlingServerProvider.PROVIDER_AUTHORITY, "seedling_client_aod"),
    HEADSET(128, 50, "com.oplus.card.server.headset.provider", "seedling_client_headset"),
    SECONDARY_LOCKSCREEN(256, 60, "com.oplus.card.server.secondaryhome.provider", "seedling_client_secondary_lockscreen"),
    SECONDARY_NOTIFICATION(512, 70, "com.oplus.card.server.secondaryhome.provider", "seedling_client_secondary_notification"),
    CAR_LAUNCHER(4096, 80, "com.oplus.card.server.carlauncher.provider", "seedling_client_car_launcher"),
    WATCH(2048, 90, "com.oplus.card.server.health.provider", "seedling_client_health"),
    CALENDAR(8192, EntranceTypeKt.ENTRANCE_HOST_ID_CALENDAR, "com.oplus.card.server.calendar.provider", "seedling_client_calendar"),
    SPEECH_ASSITANT(16384, EntranceTypeKt.ENTRANCE_HOST_ID_SPEECH_ASSISTANT, "com.oplus.card.server.speech.assistant.provider", "seedling_client_speech_assistant"),
    FULL_SEARCH(32768, EntranceTypeKt.ENTRANCE_HOST_ID_FULL_SEARCH, "com.oplus.card.server.full.search.provider", "seedling_client_full_search"),
    PERSISTENT_CONTAINER(131072, 4, "com.oplus.card.server.provider", "card_service"),
    UMS_AI_FLOW(65536, EntranceTypeKt.ENTRANCE_HOST_ID_UMS_AI_FLOW, "com.oplus.card.ums.server.aiflow.provider", "seedling_client_ums_ai_flow"),
    POI(262144, EntranceTypeKt.ENTRANCE_HOST_ID_POI, "com.oplus.card.server.poi.provider", "seedling_client_poi"),
    SEEDLING_HOST_APP(1073741824, 100, "com.oplus.card.server.hostapp.provider", "seedling_client_host_app");

    public static final Companion Companion = new Companion(null);
    public static final String TAG = "Entrance";
    private final String clientName;
    private final int entranceType;
    private final int host;
    private final String providerAuthority;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        public final Entrance findByType(int i) {
            for (Entrance entrance : Entrance.values()) {
                if (entrance.getEntranceType() == i) {
                    if (entrance == null) {
                        return Entrance.UNKNOWN;
                    }
                    return entrance;
                }
            }
            entrance = null;
            if (entrance == null) {
                return Entrance.UNKNOWN;
            }
            return entrance;
        }

        private Companion() {
        }
    }

    Entrance(int i, int i2, String str, String str2) {
        this.entranceType = i;
        this.host = i2;
        this.providerAuthority = str;
        this.clientName = str2;
    }

    public final String getClientName() {
        return this.clientName;
    }

    public final String getEntranceName() {
        String str = EntranceType.Companion.getDES_SUPPORT_ENTRANCE_MAP().get(Integer.valueOf(this.entranceType));
        return str == null ? "unknown" : str;
    }

    public final int getEntranceType() {
        return this.entranceType;
    }

    public final int getHost() {
        return this.host;
    }

    public final String getProviderAuthority() {
        return this.providerAuthority;
    }

    public final String getShortName() {
        int i = this.entranceType;
        if (i == 1) {
            return "AST";
        }
        if (i == 2) {
            return "Lnch";
        }
        switch (i) {
            case 4:
            case 8:
            case 16:
                return "SysUi";
            case 64:
                return "Lock";
            case 128:
                return "HeadSet";
            case 256:
            case 512:
                return "SecLnch";
            case 2048:
                return "Watch";
            case 4096:
                return "Car";
            case 8192:
                return "Calendar";
            case 16384:
                return "SpeechAst";
            case 32768:
                return "FullSearch";
            case 65536:
                return "UMS_AF";
            case 131072:
                return "PersistentContainer";
            case 262144:
                return "POI";
            case 1073741824:
                return "HostApp";
            default:
                return "unknown";
        }
    }

    public final boolean isAODorHeadset() {
        int i = this.entranceType;
        return i == 4 || i == 128;
    }

    public final boolean isWatch() {
        return this.entranceType == 2048;
    }

    public final boolean shouldShowInEntrance(int i) {
        int i2 = this.entranceType;
        if (i2 != 1 && i2 != 2) {
            switch (i2) {
                case 4:
                case 16:
                case 256:
                case 512:
                    return i >= 3;
                case 8:
                    return i >= 4;
                case 128:
                    return i >= 5;
                case 2048:
                case 4096:
                case 8192:
                case 16384:
                case 32768:
                case 65536:
                case 131072:
                case 262144:
                case 1073741824:
                    break;
                default:
                    return false;
            }
        }
        return i >= 1;
    }

    @Override // java.lang.Enum
    public String toString() {
        String entranceName = getEntranceName();
        int i = this.entranceType;
        return a.i(a.l(i, "[", entranceName, ",type=", ",hostId="), this.host, "]");
    }
}
