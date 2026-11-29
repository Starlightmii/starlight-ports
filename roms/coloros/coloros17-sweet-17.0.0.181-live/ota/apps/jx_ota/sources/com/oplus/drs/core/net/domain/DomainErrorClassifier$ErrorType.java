package com.oplus.drs.core.net.domain;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DomainErrorClassifier$ErrorType {
    public static final DomainErrorClassifier$ErrorType APP_ID_ERROR;
    public static final DomainErrorClassifier$ErrorType BUSINESS_ERROR;
    public static final DomainErrorClassifier$ErrorType DOMAIN_ERROR;
    public static final DomainErrorClassifier$ErrorType NETWORK_ERROR;
    public static final DomainErrorClassifier$ErrorType SERVER_ERROR;
    public static final DomainErrorClassifier$ErrorType UNKNOWN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DomainErrorClassifier$ErrorType[] f7491a;

    static {
        DomainErrorClassifier$ErrorType domainErrorClassifier$ErrorType = new DomainErrorClassifier$ErrorType("DOMAIN_ERROR", 0);
        DOMAIN_ERROR = domainErrorClassifier$ErrorType;
        DomainErrorClassifier$ErrorType domainErrorClassifier$ErrorType2 = new DomainErrorClassifier$ErrorType("SERVER_ERROR", 1);
        SERVER_ERROR = domainErrorClassifier$ErrorType2;
        DomainErrorClassifier$ErrorType domainErrorClassifier$ErrorType3 = new DomainErrorClassifier$ErrorType("APP_ID_ERROR", 2);
        APP_ID_ERROR = domainErrorClassifier$ErrorType3;
        DomainErrorClassifier$ErrorType domainErrorClassifier$ErrorType4 = new DomainErrorClassifier$ErrorType("NETWORK_ERROR", 3);
        NETWORK_ERROR = domainErrorClassifier$ErrorType4;
        DomainErrorClassifier$ErrorType domainErrorClassifier$ErrorType5 = new DomainErrorClassifier$ErrorType("BUSINESS_ERROR", 4);
        BUSINESS_ERROR = domainErrorClassifier$ErrorType5;
        DomainErrorClassifier$ErrorType domainErrorClassifier$ErrorType6 = new DomainErrorClassifier$ErrorType("UNKNOWN", 5);
        UNKNOWN = domainErrorClassifier$ErrorType6;
        f7491a = new DomainErrorClassifier$ErrorType[]{domainErrorClassifier$ErrorType, domainErrorClassifier$ErrorType2, domainErrorClassifier$ErrorType3, domainErrorClassifier$ErrorType4, domainErrorClassifier$ErrorType5, domainErrorClassifier$ErrorType6};
    }

    public static DomainErrorClassifier$ErrorType valueOf(String str) {
        return (DomainErrorClassifier$ErrorType) Enum.valueOf(DomainErrorClassifier$ErrorType.class, str);
    }

    public static DomainErrorClassifier$ErrorType[] values() {
        return (DomainErrorClassifier$ErrorType[]) f7491a.clone();
    }
}
