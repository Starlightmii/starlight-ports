package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkInfo$NetworkParams$NetworkTransport {
    public static final NetworkInfo$NetworkParams$NetworkTransport BLUETOOTH;
    public static final NetworkInfo$NetworkParams$NetworkTransport CELLULAR;
    public static final NetworkInfo$NetworkParams$NetworkTransport ETHERNET;
    public static final NetworkInfo$NetworkParams$NetworkTransport LOWPAN;
    public static final NetworkInfo$NetworkParams$NetworkTransport NETWORK_TRANSPORT_UNSPECIFIED;
    public static final NetworkInfo$NetworkParams$NetworkTransport THREAD;
    public static final NetworkInfo$NetworkParams$NetworkTransport USB;
    public static final NetworkInfo$NetworkParams$NetworkTransport VPN;
    public static final NetworkInfo$NetworkParams$NetworkTransport WIFI;
    public static final NetworkInfo$NetworkParams$NetworkTransport WIFI_AWARE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ NetworkInfo$NetworkParams$NetworkTransport[] f5272a;

    static {
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport = new NetworkInfo$NetworkParams$NetworkTransport("NETWORK_TRANSPORT_UNSPECIFIED", 0);
        NETWORK_TRANSPORT_UNSPECIFIED = networkInfo$NetworkParams$NetworkTransport;
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport2 = new NetworkInfo$NetworkParams$NetworkTransport("WIFI", 1);
        WIFI = networkInfo$NetworkParams$NetworkTransport2;
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport3 = new NetworkInfo$NetworkParams$NetworkTransport("CELLULAR", 2);
        CELLULAR = networkInfo$NetworkParams$NetworkTransport3;
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport4 = new NetworkInfo$NetworkParams$NetworkTransport("USB", 3);
        USB = networkInfo$NetworkParams$NetworkTransport4;
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport5 = new NetworkInfo$NetworkParams$NetworkTransport("BLUETOOTH", 4);
        BLUETOOTH = networkInfo$NetworkParams$NetworkTransport5;
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport6 = new NetworkInfo$NetworkParams$NetworkTransport("ETHERNET", 5);
        ETHERNET = networkInfo$NetworkParams$NetworkTransport6;
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport7 = new NetworkInfo$NetworkParams$NetworkTransport("LOWPAN", 6);
        LOWPAN = networkInfo$NetworkParams$NetworkTransport7;
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport8 = new NetworkInfo$NetworkParams$NetworkTransport("THREAD", 7);
        THREAD = networkInfo$NetworkParams$NetworkTransport8;
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport9 = new NetworkInfo$NetworkParams$NetworkTransport("WIFI_AWARE", 8);
        WIFI_AWARE = networkInfo$NetworkParams$NetworkTransport9;
        NetworkInfo$NetworkParams$NetworkTransport networkInfo$NetworkParams$NetworkTransport10 = new NetworkInfo$NetworkParams$NetworkTransport("VPN", 9);
        VPN = networkInfo$NetworkParams$NetworkTransport10;
        f5272a = new NetworkInfo$NetworkParams$NetworkTransport[]{networkInfo$NetworkParams$NetworkTransport, networkInfo$NetworkParams$NetworkTransport2, networkInfo$NetworkParams$NetworkTransport3, networkInfo$NetworkParams$NetworkTransport4, networkInfo$NetworkParams$NetworkTransport5, networkInfo$NetworkParams$NetworkTransport6, networkInfo$NetworkParams$NetworkTransport7, networkInfo$NetworkParams$NetworkTransport8, networkInfo$NetworkParams$NetworkTransport9, networkInfo$NetworkParams$NetworkTransport10};
    }

    public static NetworkInfo$NetworkParams$NetworkTransport valueOf(String str) {
        return (NetworkInfo$NetworkParams$NetworkTransport) Enum.valueOf(NetworkInfo$NetworkParams$NetworkTransport.class, str);
    }

    public static NetworkInfo$NetworkParams$NetworkTransport[] values() {
        return (NetworkInfo$NetworkParams$NetworkTransport[]) f5272a.clone();
    }
}
