package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkInfo$NetworkParams$WifiSecurityLevel {
    public static final NetworkInfo$NetworkParams$WifiSecurityLevel ENTERPRISE_192;
    public static final NetworkInfo$NetworkParams$WifiSecurityLevel ENTERPRISE_EAP;
    public static final NetworkInfo$NetworkParams$WifiSecurityLevel OPEN;
    public static final NetworkInfo$NetworkParams$WifiSecurityLevel PERSONAL;
    public static final NetworkInfo$NetworkParams$WifiSecurityLevel WIFI_SECURITY_UNSPECIFIED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ NetworkInfo$NetworkParams$WifiSecurityLevel[] f5274a;

    static {
        NetworkInfo$NetworkParams$WifiSecurityLevel networkInfo$NetworkParams$WifiSecurityLevel = new NetworkInfo$NetworkParams$WifiSecurityLevel("WIFI_SECURITY_UNSPECIFIED", 0);
        WIFI_SECURITY_UNSPECIFIED = networkInfo$NetworkParams$WifiSecurityLevel;
        NetworkInfo$NetworkParams$WifiSecurityLevel networkInfo$NetworkParams$WifiSecurityLevel2 = new NetworkInfo$NetworkParams$WifiSecurityLevel("OPEN", 1);
        OPEN = networkInfo$NetworkParams$WifiSecurityLevel2;
        NetworkInfo$NetworkParams$WifiSecurityLevel networkInfo$NetworkParams$WifiSecurityLevel3 = new NetworkInfo$NetworkParams$WifiSecurityLevel("PERSONAL", 2);
        PERSONAL = networkInfo$NetworkParams$WifiSecurityLevel3;
        NetworkInfo$NetworkParams$WifiSecurityLevel networkInfo$NetworkParams$WifiSecurityLevel4 = new NetworkInfo$NetworkParams$WifiSecurityLevel("ENTERPRISE_EAP", 3);
        ENTERPRISE_EAP = networkInfo$NetworkParams$WifiSecurityLevel4;
        NetworkInfo$NetworkParams$WifiSecurityLevel networkInfo$NetworkParams$WifiSecurityLevel5 = new NetworkInfo$NetworkParams$WifiSecurityLevel("ENTERPRISE_192", 4);
        ENTERPRISE_192 = networkInfo$NetworkParams$WifiSecurityLevel5;
        f5274a = new NetworkInfo$NetworkParams$WifiSecurityLevel[]{networkInfo$NetworkParams$WifiSecurityLevel, networkInfo$NetworkParams$WifiSecurityLevel2, networkInfo$NetworkParams$WifiSecurityLevel3, networkInfo$NetworkParams$WifiSecurityLevel4, networkInfo$NetworkParams$WifiSecurityLevel5};
    }

    public static NetworkInfo$NetworkParams$WifiSecurityLevel valueOf(String str) {
        return (NetworkInfo$NetworkParams$WifiSecurityLevel) Enum.valueOf(NetworkInfo$NetworkParams$WifiSecurityLevel.class, str);
    }

    public static NetworkInfo$NetworkParams$WifiSecurityLevel[] values() {
        return (NetworkInfo$NetworkParams$WifiSecurityLevel[]) f5274a.clone();
    }
}
