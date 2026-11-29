package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkInfo$NetworkParams$PrivateDnsState {
    public static final NetworkInfo$NetworkParams$PrivateDnsState ACTIVE;
    public static final NetworkInfo$NetworkParams$PrivateDnsState INACTIVE;
    public static final NetworkInfo$NetworkParams$PrivateDnsState PRIVATE_DNS_STATE_UNSPECIFIED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ NetworkInfo$NetworkParams$PrivateDnsState[] f5273a;

    static {
        NetworkInfo$NetworkParams$PrivateDnsState networkInfo$NetworkParams$PrivateDnsState = new NetworkInfo$NetworkParams$PrivateDnsState("PRIVATE_DNS_STATE_UNSPECIFIED", 0);
        PRIVATE_DNS_STATE_UNSPECIFIED = networkInfo$NetworkParams$PrivateDnsState;
        NetworkInfo$NetworkParams$PrivateDnsState networkInfo$NetworkParams$PrivateDnsState2 = new NetworkInfo$NetworkParams$PrivateDnsState("ACTIVE", 1);
        ACTIVE = networkInfo$NetworkParams$PrivateDnsState2;
        NetworkInfo$NetworkParams$PrivateDnsState networkInfo$NetworkParams$PrivateDnsState3 = new NetworkInfo$NetworkParams$PrivateDnsState("INACTIVE", 2);
        INACTIVE = networkInfo$NetworkParams$PrivateDnsState3;
        f5273a = new NetworkInfo$NetworkParams$PrivateDnsState[]{networkInfo$NetworkParams$PrivateDnsState, networkInfo$NetworkParams$PrivateDnsState2, networkInfo$NetworkParams$PrivateDnsState3};
    }

    public static NetworkInfo$NetworkParams$PrivateDnsState valueOf(String str) {
        return (NetworkInfo$NetworkParams$PrivateDnsState) Enum.valueOf(NetworkInfo$NetworkParams$PrivateDnsState.class, str);
    }

    public static NetworkInfo$NetworkParams$PrivateDnsState[] values() {
        return (NetworkInfo$NetworkParams$PrivateDnsState[]) f5273a.clone();
    }
}
