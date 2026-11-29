package com.oplus.cota.util.networkmonitor.bean;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NetworkState f5289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NetworkState f5290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final NetworkState f5291c;
    public static final /* synthetic */ NetworkState[] d;

    static {
        NetworkState networkState = new NetworkState("WIFI", 0);
        f5289a = networkState;
        NetworkState networkState2 = new NetworkState("GPRS", 1);
        f5290b = networkState2;
        NetworkState networkState3 = new NetworkState("NONE", 2);
        f5291c = networkState3;
        d = new NetworkState[]{networkState, networkState2, networkState3};
    }

    public static NetworkState valueOf(String str) {
        return (NetworkState) Enum.valueOf(NetworkState.class, str);
    }

    public static NetworkState[] values() {
        return (NetworkState[]) d.clone();
    }
}
