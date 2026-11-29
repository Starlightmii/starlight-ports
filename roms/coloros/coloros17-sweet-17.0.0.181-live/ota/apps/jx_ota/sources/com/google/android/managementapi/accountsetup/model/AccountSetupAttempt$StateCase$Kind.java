package com.google.android.managementapi.accountsetup.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AccountSetupAttempt$StateCase$Kind {
    public static final AccountSetupAttempt$StateCase$Kind ACCOUNT_SETUP_ERROR;
    public static final AccountSetupAttempt$StateCase$Kind ADDED_ACCOUNT;
    public static final AccountSetupAttempt$StateCase$Kind AUTHENTICATION_ACTIVITY_LAUNCH_REQUIRED_INFORMATION;
    public static final AccountSetupAttempt$StateCase$Kind IN_PROGRESS;
    public static final AccountSetupAttempt$StateCase$Kind NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AccountSetupAttempt$StateCase$Kind[] f5252a;

    static {
        AccountSetupAttempt$StateCase$Kind accountSetupAttempt$StateCase$Kind = new AccountSetupAttempt$StateCase$Kind("NONE", 0);
        NONE = accountSetupAttempt$StateCase$Kind;
        AccountSetupAttempt$StateCase$Kind accountSetupAttempt$StateCase$Kind2 = new AccountSetupAttempt$StateCase$Kind("IN_PROGRESS", 1);
        IN_PROGRESS = accountSetupAttempt$StateCase$Kind2;
        AccountSetupAttempt$StateCase$Kind accountSetupAttempt$StateCase$Kind3 = new AccountSetupAttempt$StateCase$Kind("ACCOUNT_SETUP_ERROR", 2);
        ACCOUNT_SETUP_ERROR = accountSetupAttempt$StateCase$Kind3;
        AccountSetupAttempt$StateCase$Kind accountSetupAttempt$StateCase$Kind4 = new AccountSetupAttempt$StateCase$Kind("ADDED_ACCOUNT", 3);
        ADDED_ACCOUNT = accountSetupAttempt$StateCase$Kind4;
        AccountSetupAttempt$StateCase$Kind accountSetupAttempt$StateCase$Kind5 = new AccountSetupAttempt$StateCase$Kind("AUTHENTICATION_ACTIVITY_LAUNCH_REQUIRED_INFORMATION", 4);
        AUTHENTICATION_ACTIVITY_LAUNCH_REQUIRED_INFORMATION = accountSetupAttempt$StateCase$Kind5;
        f5252a = new AccountSetupAttempt$StateCase$Kind[]{accountSetupAttempt$StateCase$Kind, accountSetupAttempt$StateCase$Kind2, accountSetupAttempt$StateCase$Kind3, accountSetupAttempt$StateCase$Kind4, accountSetupAttempt$StateCase$Kind5};
    }

    public static AccountSetupAttempt$StateCase$Kind valueOf(String str) {
        return (AccountSetupAttempt$StateCase$Kind) Enum.valueOf(AccountSetupAttempt$StateCase$Kind.class, str);
    }

    public static AccountSetupAttempt$StateCase$Kind[] values() {
        return (AccountSetupAttempt$StateCase$Kind[]) f5252a.clone();
    }
}
