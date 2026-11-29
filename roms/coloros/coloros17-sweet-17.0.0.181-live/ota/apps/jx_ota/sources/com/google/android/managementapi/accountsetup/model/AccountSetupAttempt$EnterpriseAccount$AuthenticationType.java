package com.google.android.managementapi.accountsetup.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AccountSetupAttempt$EnterpriseAccount$AuthenticationType {
    public static final AccountSetupAttempt$EnterpriseAccount$AuthenticationType ANONYMOUS;
    public static final AccountSetupAttempt$EnterpriseAccount$AuthenticationType AUTHENTICATION_TYPE_UNSPECIFIED;
    public static final AccountSetupAttempt$EnterpriseAccount$AuthenticationType USER_AUTHENTICATED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AccountSetupAttempt$EnterpriseAccount$AuthenticationType[] f5251a;

    static {
        AccountSetupAttempt$EnterpriseAccount$AuthenticationType accountSetupAttempt$EnterpriseAccount$AuthenticationType = new AccountSetupAttempt$EnterpriseAccount$AuthenticationType("AUTHENTICATION_TYPE_UNSPECIFIED", 0);
        AUTHENTICATION_TYPE_UNSPECIFIED = accountSetupAttempt$EnterpriseAccount$AuthenticationType;
        AccountSetupAttempt$EnterpriseAccount$AuthenticationType accountSetupAttempt$EnterpriseAccount$AuthenticationType2 = new AccountSetupAttempt$EnterpriseAccount$AuthenticationType("USER_AUTHENTICATED", 1);
        USER_AUTHENTICATED = accountSetupAttempt$EnterpriseAccount$AuthenticationType2;
        AccountSetupAttempt$EnterpriseAccount$AuthenticationType accountSetupAttempt$EnterpriseAccount$AuthenticationType3 = new AccountSetupAttempt$EnterpriseAccount$AuthenticationType("ANONYMOUS", 2);
        ANONYMOUS = accountSetupAttempt$EnterpriseAccount$AuthenticationType3;
        f5251a = new AccountSetupAttempt$EnterpriseAccount$AuthenticationType[]{accountSetupAttempt$EnterpriseAccount$AuthenticationType, accountSetupAttempt$EnterpriseAccount$AuthenticationType2, accountSetupAttempt$EnterpriseAccount$AuthenticationType3};
    }

    public static AccountSetupAttempt$EnterpriseAccount$AuthenticationType valueOf(String str) {
        return (AccountSetupAttempt$EnterpriseAccount$AuthenticationType) Enum.valueOf(AccountSetupAttempt$EnterpriseAccount$AuthenticationType.class, str);
    }

    public static AccountSetupAttempt$EnterpriseAccount$AuthenticationType[] values() {
        return (AccountSetupAttempt$EnterpriseAccount$AuthenticationType[]) f5251a.clone();
    }
}
