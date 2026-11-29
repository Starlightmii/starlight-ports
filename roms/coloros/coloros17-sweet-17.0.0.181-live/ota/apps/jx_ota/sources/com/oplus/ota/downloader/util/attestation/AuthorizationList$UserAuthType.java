package com.oplus.ota.downloader.util.attestation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class AuthorizationList$UserAuthType {
    public static final AuthorizationList$UserAuthType FINGERPRINT;
    public static final AuthorizationList$UserAuthType PASSWORD;
    public static final AuthorizationList$UserAuthType USER_AUTH_TYPE_ANY;
    public static final AuthorizationList$UserAuthType USER_AUTH_TYPE_NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AuthorizationList$UserAuthType[] f7972a;

    static {
        AuthorizationList$UserAuthType authorizationList$UserAuthType = new AuthorizationList$UserAuthType("USER_AUTH_TYPE_NONE", 0);
        USER_AUTH_TYPE_NONE = authorizationList$UserAuthType;
        AuthorizationList$UserAuthType authorizationList$UserAuthType2 = new AuthorizationList$UserAuthType("PASSWORD", 1);
        PASSWORD = authorizationList$UserAuthType2;
        AuthorizationList$UserAuthType authorizationList$UserAuthType3 = new AuthorizationList$UserAuthType("FINGERPRINT", 2);
        FINGERPRINT = authorizationList$UserAuthType3;
        AuthorizationList$UserAuthType authorizationList$UserAuthType4 = new AuthorizationList$UserAuthType("USER_AUTH_TYPE_ANY", 3);
        USER_AUTH_TYPE_ANY = authorizationList$UserAuthType4;
        f7972a = new AuthorizationList$UserAuthType[]{authorizationList$UserAuthType, authorizationList$UserAuthType2, authorizationList$UserAuthType3, authorizationList$UserAuthType4};
    }

    public static AuthorizationList$UserAuthType valueOf(String str) {
        return (AuthorizationList$UserAuthType) Enum.valueOf(AuthorizationList$UserAuthType.class, str);
    }

    public static AuthorizationList$UserAuthType[] values() {
        return (AuthorizationList$UserAuthType[]) f7972a.clone();
    }
}
