package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbys implements zzaro {
    SECURITY_POLICY_UNSPECIFIED(0),
    INTERNAL_ONLY(1),
    DEVICE_OWNER(2),
    PROFILE_OWNER(3),
    PROFILE_OWNER_ON_ORGANIZATION_OWNED_DEVICE(4),
    SIGNATURE_CHECK(5),
    PERMISSION_CHECK(6),
    FIRST_PARTY_ONLY(7),
    FIRST_PARTY_ONLY_PACKAGE_NOT_ALLOWED(8),
    FIRST_PARTY_ONLY_NOT_GOOGLE_SIGNED(9);

    private final int zzl;

    zzbys(int i9) {
        this.zzl = i9;
    }

    public static zzbys zzb(int i9) {
        switch (i9) {
            case 0:
                return SECURITY_POLICY_UNSPECIFIED;
            case 1:
                return INTERNAL_ONLY;
            case 2:
                return DEVICE_OWNER;
            case 3:
                return PROFILE_OWNER;
            case 4:
                return PROFILE_OWNER_ON_ORGANIZATION_OWNED_DEVICE;
            case 5:
                return SIGNATURE_CHECK;
            case 6:
                return PERMISSION_CHECK;
            case 7:
                return FIRST_PARTY_ONLY;
            case 8:
                return FIRST_PARTY_ONLY_PACKAGE_NOT_ALLOWED;
            case 9:
                return FIRST_PARTY_ONLY_NOT_GOOGLE_SIGNED;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzl);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzl;
    }
}
