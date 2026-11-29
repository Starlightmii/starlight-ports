package com.oplus.drs.core.net.domain;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DomainSelector$DomainLevel {
    public static final DomainSelector$DomainLevel APP_SPECIFIC;
    public static final DomainSelector$DomainLevel FALLBACK;
    public static final DomainSelector$DomainLevel GLOBAL;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DomainSelector$DomainLevel[] f7492a;

    static {
        DomainSelector$DomainLevel domainSelector$DomainLevel = new DomainSelector$DomainLevel("APP_SPECIFIC", 0);
        APP_SPECIFIC = domainSelector$DomainLevel;
        DomainSelector$DomainLevel domainSelector$DomainLevel2 = new DomainSelector$DomainLevel("GLOBAL", 1);
        GLOBAL = domainSelector$DomainLevel2;
        DomainSelector$DomainLevel domainSelector$DomainLevel3 = new DomainSelector$DomainLevel("FALLBACK", 2);
        FALLBACK = domainSelector$DomainLevel3;
        f7492a = new DomainSelector$DomainLevel[]{domainSelector$DomainLevel, domainSelector$DomainLevel2, domainSelector$DomainLevel3};
    }

    public static DomainSelector$DomainLevel valueOf(String str) {
        return (DomainSelector$DomainLevel) Enum.valueOf(DomainSelector$DomainLevel.class, str);
    }

    public static DomainSelector$DomainLevel[] values() {
        return (DomainSelector$DomainLevel[]) f7492a.clone();
    }
}
