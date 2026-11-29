package com.google.android.managementapi.accountsetup.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason {
    public static final AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason ACCOUNT_SETUP_FAILURE_ATTEMPT_CANCELLED;
    public static final AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason ACCOUNT_SETUP_FAILURE_NEW_ACCOUNT_NOT_IN_ENTERPRISE;
    public static final AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason ACCOUNT_SETUP_FAILURE_REASON_UNKNOWN;
    public static final AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason ACCOUNT_SETUP_FAILURE_REASON_UNSPECIFIED;
    public static final AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason ACCOUNT_SETUP_FAILURE_REQUIRED_ACCOUNT_NOT_IN_ENTERPRISE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason[] f5250a;

    static {
        AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason accountSetupAttempt$AccountSetupError$AccountSetupFailureReason = new AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason("ACCOUNT_SETUP_FAILURE_REASON_UNSPECIFIED", 0);
        ACCOUNT_SETUP_FAILURE_REASON_UNSPECIFIED = accountSetupAttempt$AccountSetupError$AccountSetupFailureReason;
        AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason accountSetupAttempt$AccountSetupError$AccountSetupFailureReason2 = new AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason("ACCOUNT_SETUP_FAILURE_REASON_UNKNOWN", 1);
        ACCOUNT_SETUP_FAILURE_REASON_UNKNOWN = accountSetupAttempt$AccountSetupError$AccountSetupFailureReason2;
        AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason accountSetupAttempt$AccountSetupError$AccountSetupFailureReason3 = new AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason("ACCOUNT_SETUP_FAILURE_ATTEMPT_CANCELLED", 2);
        ACCOUNT_SETUP_FAILURE_ATTEMPT_CANCELLED = accountSetupAttempt$AccountSetupError$AccountSetupFailureReason3;
        AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason accountSetupAttempt$AccountSetupError$AccountSetupFailureReason4 = new AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason("ACCOUNT_SETUP_FAILURE_REQUIRED_ACCOUNT_NOT_IN_ENTERPRISE", 3);
        ACCOUNT_SETUP_FAILURE_REQUIRED_ACCOUNT_NOT_IN_ENTERPRISE = accountSetupAttempt$AccountSetupError$AccountSetupFailureReason4;
        AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason accountSetupAttempt$AccountSetupError$AccountSetupFailureReason5 = new AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason("ACCOUNT_SETUP_FAILURE_NEW_ACCOUNT_NOT_IN_ENTERPRISE", 4);
        ACCOUNT_SETUP_FAILURE_NEW_ACCOUNT_NOT_IN_ENTERPRISE = accountSetupAttempt$AccountSetupError$AccountSetupFailureReason5;
        f5250a = new AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason[]{accountSetupAttempt$AccountSetupError$AccountSetupFailureReason, accountSetupAttempt$AccountSetupError$AccountSetupFailureReason2, accountSetupAttempt$AccountSetupError$AccountSetupFailureReason3, accountSetupAttempt$AccountSetupError$AccountSetupFailureReason4, accountSetupAttempt$AccountSetupError$AccountSetupFailureReason5};
    }

    public static AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason valueOf(String str) {
        return (AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason) Enum.valueOf(AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason.class, str);
    }

    public static AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason[] values() {
        return (AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason[]) f5250a.clone();
    }
}
