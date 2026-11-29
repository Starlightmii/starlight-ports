package com.oplus.drs.core.upload.executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class FailureScenarioClassifier$FailureScenario {
    public static final FailureScenarioClassifier$FailureScenario APP_DATA_INVALID;
    public static final FailureScenarioClassifier$FailureScenario APP_ID_REJECTED;
    public static final FailureScenarioClassifier$FailureScenario APP_RATE_LIMITED;
    public static final FailureScenarioClassifier$FailureScenario CERTIFICATE_INVALID;
    public static final FailureScenarioClassifier$FailureScenario CONNECTION_REFUSED;
    public static final FailureScenarioClassifier$FailureScenario DNS_TEMPORARY_FAILURE;
    public static final FailureScenarioClassifier$FailureScenario GATEWAY_FAILURE;
    public static final FailureScenarioClassifier$FailureScenario HOST_UNRESOLVABLE;
    public static final FailureScenarioClassifier$FailureScenario NO_NETWORK;
    public static final FailureScenarioClassifier$FailureScenario PRECHECK_GATE_BLOCKED;
    public static final FailureScenarioClassifier$FailureScenario REQUEST_BUILD_FAILED;
    public static final FailureScenarioClassifier$FailureScenario SERVER_BACKOFF;
    public static final FailureScenarioClassifier$FailureScenario TRANSIENT_CONNECTION_FAILURE;
    public static final FailureScenarioClassifier$FailureScenario UNKNOWN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ FailureScenarioClassifier$FailureScenario[] f7557a;

    static {
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario = new FailureScenarioClassifier$FailureScenario("NO_NETWORK", 0);
        NO_NETWORK = failureScenarioClassifier$FailureScenario;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario2 = new FailureScenarioClassifier$FailureScenario("DNS_TEMPORARY_FAILURE", 1);
        DNS_TEMPORARY_FAILURE = failureScenarioClassifier$FailureScenario2;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario3 = new FailureScenarioClassifier$FailureScenario("HOST_UNRESOLVABLE", 2);
        HOST_UNRESOLVABLE = failureScenarioClassifier$FailureScenario3;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario4 = new FailureScenarioClassifier$FailureScenario("CERTIFICATE_INVALID", 3);
        CERTIFICATE_INVALID = failureScenarioClassifier$FailureScenario4;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario5 = new FailureScenarioClassifier$FailureScenario("CONNECTION_REFUSED", 4);
        CONNECTION_REFUSED = failureScenarioClassifier$FailureScenario5;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario6 = new FailureScenarioClassifier$FailureScenario("GATEWAY_FAILURE", 5);
        GATEWAY_FAILURE = failureScenarioClassifier$FailureScenario6;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario7 = new FailureScenarioClassifier$FailureScenario("TRANSIENT_CONNECTION_FAILURE", 6);
        TRANSIENT_CONNECTION_FAILURE = failureScenarioClassifier$FailureScenario7;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario8 = new FailureScenarioClassifier$FailureScenario("REQUEST_BUILD_FAILED", 7);
        REQUEST_BUILD_FAILED = failureScenarioClassifier$FailureScenario8;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario9 = new FailureScenarioClassifier$FailureScenario("APP_DATA_INVALID", 8);
        APP_DATA_INVALID = failureScenarioClassifier$FailureScenario9;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario10 = new FailureScenarioClassifier$FailureScenario("APP_ID_REJECTED", 9);
        APP_ID_REJECTED = failureScenarioClassifier$FailureScenario10;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario11 = new FailureScenarioClassifier$FailureScenario("APP_RATE_LIMITED", 10);
        APP_RATE_LIMITED = failureScenarioClassifier$FailureScenario11;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario12 = new FailureScenarioClassifier$FailureScenario("SERVER_BACKOFF", 11);
        SERVER_BACKOFF = failureScenarioClassifier$FailureScenario12;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario13 = new FailureScenarioClassifier$FailureScenario("PRECHECK_GATE_BLOCKED", 12);
        PRECHECK_GATE_BLOCKED = failureScenarioClassifier$FailureScenario13;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario14 = new FailureScenarioClassifier$FailureScenario("UNKNOWN", 13);
        UNKNOWN = failureScenarioClassifier$FailureScenario14;
        f7557a = new FailureScenarioClassifier$FailureScenario[]{failureScenarioClassifier$FailureScenario, failureScenarioClassifier$FailureScenario2, failureScenarioClassifier$FailureScenario3, failureScenarioClassifier$FailureScenario4, failureScenarioClassifier$FailureScenario5, failureScenarioClassifier$FailureScenario6, failureScenarioClassifier$FailureScenario7, failureScenarioClassifier$FailureScenario8, failureScenarioClassifier$FailureScenario9, failureScenarioClassifier$FailureScenario10, failureScenarioClassifier$FailureScenario11, failureScenarioClassifier$FailureScenario12, failureScenarioClassifier$FailureScenario13, failureScenarioClassifier$FailureScenario14};
    }

    public static FailureScenarioClassifier$FailureScenario valueOf(String str) {
        return (FailureScenarioClassifier$FailureScenario) Enum.valueOf(FailureScenarioClassifier$FailureScenario.class, str);
    }

    public static FailureScenarioClassifier$FailureScenario[] values() {
        return (FailureScenarioClassifier$FailureScenario[]) f7557a.clone();
    }
}
