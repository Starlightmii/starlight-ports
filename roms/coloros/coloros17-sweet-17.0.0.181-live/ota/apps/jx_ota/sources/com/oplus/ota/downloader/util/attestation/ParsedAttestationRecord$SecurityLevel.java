package com.oplus.ota.downloader.util.attestation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ParsedAttestationRecord$SecurityLevel {
    public static final ParsedAttestationRecord$SecurityLevel SOFTWARE;
    public static final ParsedAttestationRecord$SecurityLevel STRONG_BOX;
    public static final ParsedAttestationRecord$SecurityLevel TRUSTED_ENVIRONMENT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ParsedAttestationRecord$SecurityLevel[] f7973a;

    static {
        ParsedAttestationRecord$SecurityLevel parsedAttestationRecord$SecurityLevel = new ParsedAttestationRecord$SecurityLevel("SOFTWARE", 0);
        SOFTWARE = parsedAttestationRecord$SecurityLevel;
        ParsedAttestationRecord$SecurityLevel parsedAttestationRecord$SecurityLevel2 = new ParsedAttestationRecord$SecurityLevel("TRUSTED_ENVIRONMENT", 1);
        TRUSTED_ENVIRONMENT = parsedAttestationRecord$SecurityLevel2;
        ParsedAttestationRecord$SecurityLevel parsedAttestationRecord$SecurityLevel3 = new ParsedAttestationRecord$SecurityLevel("STRONG_BOX", 2);
        STRONG_BOX = parsedAttestationRecord$SecurityLevel3;
        f7973a = new ParsedAttestationRecord$SecurityLevel[]{parsedAttestationRecord$SecurityLevel, parsedAttestationRecord$SecurityLevel2, parsedAttestationRecord$SecurityLevel3};
    }

    public static ParsedAttestationRecord$SecurityLevel valueOf(String str) {
        return (ParsedAttestationRecord$SecurityLevel) Enum.valueOf(ParsedAttestationRecord$SecurityLevel.class, str);
    }

    public static ParsedAttestationRecord$SecurityLevel[] values() {
        return (ParsedAttestationRecord$SecurityLevel[]) f7973a.clone();
    }
}
