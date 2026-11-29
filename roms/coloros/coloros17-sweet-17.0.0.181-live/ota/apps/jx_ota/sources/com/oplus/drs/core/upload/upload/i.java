package com.oplus.drs.core.upload.upload;

import com.allawn.cryptography.keymanager.KeyRegisterManager;
import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f7649b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f7650a;

    static {
        EnumMap enumMap = new EnumMap(ChannelType.class);
        ChannelType channelType = ChannelType.REALTIME;
        EnumMap enumMap2 = new EnumMap(FailureScenarioClassifier$FailureScenario.class);
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario = FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE;
        enumMap2.put(failureScenarioClassifier$FailureScenario, new int[]{0, 3, 10});
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario2 = FailureScenarioClassifier$FailureScenario.CONNECTION_REFUSED;
        enumMap2.put(failureScenarioClassifier$FailureScenario2, new int[]{3, 10, 20});
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario3 = FailureScenarioClassifier$FailureScenario.GATEWAY_FAILURE;
        enumMap2.put(failureScenarioClassifier$FailureScenario3, new int[]{0, 3, 10});
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario4 = FailureScenarioClassifier$FailureScenario.DNS_TEMPORARY_FAILURE;
        enumMap2.put(failureScenarioClassifier$FailureScenario4, new int[]{3, 10, 20});
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario5 = FailureScenarioClassifier$FailureScenario.HOST_UNRESOLVABLE;
        enumMap2.put(failureScenarioClassifier$FailureScenario5, new int[]{3, 10, 20});
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario6 = FailureScenarioClassifier$FailureScenario.CERTIFICATE_INVALID;
        enumMap2.put(failureScenarioClassifier$FailureScenario6, new int[]{3, 10, 20});
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario7 = FailureScenarioClassifier$FailureScenario.UNKNOWN;
        enumMap2.put(failureScenarioClassifier$FailureScenario7, new int[]{5, 15, 30});
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario8 = FailureScenarioClassifier$FailureScenario.NO_NETWORK;
        enumMap2.put(failureScenarioClassifier$FailureScenario8, new int[0]);
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario9 = FailureScenarioClassifier$FailureScenario.PRECHECK_GATE_BLOCKED;
        enumMap2.put(failureScenarioClassifier$FailureScenario9, new int[0]);
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario10 = FailureScenarioClassifier$FailureScenario.APP_RATE_LIMITED;
        enumMap2.put(failureScenarioClassifier$FailureScenario10, new int[]{5, 15, 45});
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario11 = FailureScenarioClassifier$FailureScenario.SERVER_BACKOFF;
        enumMap2.put(failureScenarioClassifier$FailureScenario11, new int[]{5, 15, 45});
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario12 = FailureScenarioClassifier$FailureScenario.REQUEST_BUILD_FAILED;
        enumMap2.put(failureScenarioClassifier$FailureScenario12, new int[0]);
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario13 = FailureScenarioClassifier$FailureScenario.APP_DATA_INVALID;
        enumMap2.put(failureScenarioClassifier$FailureScenario13, new int[0]);
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario14 = FailureScenarioClassifier$FailureScenario.APP_ID_REJECTED;
        enumMap2.put(failureScenarioClassifier$FailureScenario14, new int[0]);
        enumMap.put(channelType, enumMap2);
        ChannelType channelType2 = ChannelType.PSEUDO;
        EnumMap enumMap3 = new EnumMap(FailureScenarioClassifier$FailureScenario.class);
        enumMap3.put(failureScenarioClassifier$FailureScenario, new int[]{0, 60, 120});
        enumMap3.put(failureScenarioClassifier$FailureScenario2, new int[]{60, 120, 240});
        enumMap3.put(failureScenarioClassifier$FailureScenario3, new int[]{0, 60, 120});
        enumMap3.put(failureScenarioClassifier$FailureScenario4, new int[]{30, 60, 120});
        enumMap3.put(failureScenarioClassifier$FailureScenario5, new int[]{30, 60, 120});
        enumMap3.put(failureScenarioClassifier$FailureScenario6, new int[]{30, 60, 120});
        enumMap3.put(failureScenarioClassifier$FailureScenario7, new int[]{60, 120, 240});
        enumMap3.put(failureScenarioClassifier$FailureScenario8, new int[0]);
        enumMap3.put(failureScenarioClassifier$FailureScenario9, new int[0]);
        enumMap3.put(failureScenarioClassifier$FailureScenario10, new int[]{60, 120, 240});
        enumMap3.put(failureScenarioClassifier$FailureScenario11, new int[]{60, 120, 240});
        enumMap3.put(failureScenarioClassifier$FailureScenario12, new int[0]);
        enumMap3.put(failureScenarioClassifier$FailureScenario13, new int[0]);
        enumMap3.put(failureScenarioClassifier$FailureScenario14, new int[0]);
        enumMap.put(channelType2, enumMap3);
        ChannelType channelType3 = ChannelType.NON_REALTIME;
        EnumMap enumMap4 = new EnumMap(FailureScenarioClassifier$FailureScenario.class);
        enumMap4.put(failureScenarioClassifier$FailureScenario, new int[]{0, 60, 120});
        enumMap4.put(failureScenarioClassifier$FailureScenario2, new int[]{60, 120, 240});
        enumMap4.put(failureScenarioClassifier$FailureScenario3, new int[]{0, 60, 120});
        enumMap4.put(failureScenarioClassifier$FailureScenario4, new int[]{30, 60, 120});
        enumMap4.put(failureScenarioClassifier$FailureScenario5, new int[]{30, 60, 120});
        enumMap4.put(failureScenarioClassifier$FailureScenario6, new int[]{30, 60, 120});
        enumMap4.put(failureScenarioClassifier$FailureScenario7, new int[]{60, 120, 240});
        enumMap4.put(failureScenarioClassifier$FailureScenario8, new int[0]);
        enumMap4.put(failureScenarioClassifier$FailureScenario9, new int[0]);
        enumMap4.put(failureScenarioClassifier$FailureScenario10, new int[]{KeyRegisterManager.DEFAULT_VALID_DAYS, 360, 720});
        enumMap4.put(failureScenarioClassifier$FailureScenario11, new int[]{KeyRegisterManager.DEFAULT_VALID_DAYS, 360, 720});
        enumMap4.put(failureScenarioClassifier$FailureScenario12, new int[0]);
        enumMap4.put(failureScenarioClassifier$FailureScenario13, new int[0]);
        enumMap4.put(failureScenarioClassifier$FailureScenario14, new int[0]);
        enumMap.put(channelType3, enumMap4);
        f7649b = new i(enumMap);
    }

    public i(EnumMap enumMap) {
        this.f7650a = enumMap;
    }

    public final long a(ChannelType channelType, FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario, int i9, long j2) {
        if (j2 > 0) {
            return j2;
        }
        int[] iArrB = b(channelType, failureScenarioClassifier$FailureScenario);
        if (i9 < 0 || i9 >= iArrB.length) {
            return 0L;
        }
        return ((long) iArrB[i9]) * 1000;
    }

    public final int[] b(ChannelType channelType, FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario) {
        Map map = (Map) this.f7650a.get(channelType);
        if (map == null) {
            throw new IllegalStateException("No retry schedule config for channelType=" + channelType);
        }
        int[] iArr = (int[]) map.get(failureScenarioClassifier$FailureScenario);
        if (iArr == null) {
            iArr = (int[]) map.get(FailureScenarioClassifier$FailureScenario.UNKNOWN);
        }
        if (iArr != null) {
            return iArr;
        }
        throw new IllegalStateException("No UNKNOWN retry schedule for channelType=" + channelType);
    }
}
