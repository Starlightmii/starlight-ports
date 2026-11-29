package com.google.crypto.tink.subtle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Enums$HashType {
    public static final Enums$HashType SHA1;
    public static final Enums$HashType SHA256;
    public static final Enums$HashType SHA384;
    public static final Enums$HashType SHA512;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Enums$HashType[] f6921a;

    static {
        Enums$HashType enums$HashType = new Enums$HashType("SHA1", 0);
        SHA1 = enums$HashType;
        Enums$HashType enums$HashType2 = new Enums$HashType("SHA256", 1);
        SHA256 = enums$HashType2;
        Enums$HashType enums$HashType3 = new Enums$HashType("SHA384", 2);
        SHA384 = enums$HashType3;
        Enums$HashType enums$HashType4 = new Enums$HashType("SHA512", 3);
        SHA512 = enums$HashType4;
        f6921a = new Enums$HashType[]{enums$HashType, enums$HashType2, enums$HashType3, enums$HashType4};
    }

    public static Enums$HashType valueOf(String str) {
        return (Enums$HashType) Enum.valueOf(Enums$HashType.class, str);
    }

    public static Enums$HashType[] values() {
        return (Enums$HashType[]) f6921a.clone();
    }
}
