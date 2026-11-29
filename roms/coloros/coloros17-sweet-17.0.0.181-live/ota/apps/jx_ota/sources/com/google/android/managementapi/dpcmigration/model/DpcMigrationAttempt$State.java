package com.google.android.managementapi.dpcmigration.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DpcMigrationAttempt$State {
    public static final DpcMigrationAttempt$State CONFIGURED_NETWORK_REMOVAL_ERROR;
    public static final DpcMigrationAttempt$State MIGRATED;
    public static final DpcMigrationAttempt$State MIGRATING;
    public static final DpcMigrationAttempt$State MIGRATION_FEATURE_NOT_ENABLED;
    public static final DpcMigrationAttempt$State MIGRATION_TIMED_OUT;
    public static final DpcMigrationAttempt$State MIGRATION_TOKEN_EXPIRED;
    public static final DpcMigrationAttempt$State NETWORK_ERROR;
    public static final DpcMigrationAttempt$State POLICY_NOT_FOUND;
    public static final DpcMigrationAttempt$State PREPARING_FOR_MIGRATION;
    public static final DpcMigrationAttempt$State RECEIVED_SERVER_RESPONSE;
    public static final DpcMigrationAttempt$State SERVER_ERROR;
    public static final DpcMigrationAttempt$State STATE_UNSPECIFIED;
    public static final DpcMigrationAttempt$State UNKNOWN_ERROR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DpcMigrationAttempt$State[] f5278a;

    static {
        DpcMigrationAttempt$State dpcMigrationAttempt$State = new DpcMigrationAttempt$State("STATE_UNSPECIFIED", 0);
        STATE_UNSPECIFIED = dpcMigrationAttempt$State;
        DpcMigrationAttempt$State dpcMigrationAttempt$State2 = new DpcMigrationAttempt$State("PREPARING_FOR_MIGRATION", 1);
        PREPARING_FOR_MIGRATION = dpcMigrationAttempt$State2;
        DpcMigrationAttempt$State dpcMigrationAttempt$State3 = new DpcMigrationAttempt$State("RECEIVED_SERVER_RESPONSE", 2);
        RECEIVED_SERVER_RESPONSE = dpcMigrationAttempt$State3;
        DpcMigrationAttempt$State dpcMigrationAttempt$State4 = new DpcMigrationAttempt$State("MIGRATING", 3);
        MIGRATING = dpcMigrationAttempt$State4;
        DpcMigrationAttempt$State dpcMigrationAttempt$State5 = new DpcMigrationAttempt$State("MIGRATED", 4);
        MIGRATED = dpcMigrationAttempt$State5;
        DpcMigrationAttempt$State dpcMigrationAttempt$State6 = new DpcMigrationAttempt$State("MIGRATION_TIMED_OUT", 5);
        MIGRATION_TIMED_OUT = dpcMigrationAttempt$State6;
        DpcMigrationAttempt$State dpcMigrationAttempt$State7 = new DpcMigrationAttempt$State("MIGRATION_TOKEN_EXPIRED", 6);
        MIGRATION_TOKEN_EXPIRED = dpcMigrationAttempt$State7;
        DpcMigrationAttempt$State dpcMigrationAttempt$State8 = new DpcMigrationAttempt$State("POLICY_NOT_FOUND", 7);
        POLICY_NOT_FOUND = dpcMigrationAttempt$State8;
        DpcMigrationAttempt$State dpcMigrationAttempt$State9 = new DpcMigrationAttempt$State("SERVER_ERROR", 8);
        SERVER_ERROR = dpcMigrationAttempt$State9;
        DpcMigrationAttempt$State dpcMigrationAttempt$State10 = new DpcMigrationAttempt$State("NETWORK_ERROR", 9);
        NETWORK_ERROR = dpcMigrationAttempt$State10;
        DpcMigrationAttempt$State dpcMigrationAttempt$State11 = new DpcMigrationAttempt$State("UNKNOWN_ERROR", 10);
        UNKNOWN_ERROR = dpcMigrationAttempt$State11;
        DpcMigrationAttempt$State dpcMigrationAttempt$State12 = new DpcMigrationAttempt$State("CONFIGURED_NETWORK_REMOVAL_ERROR", 11);
        CONFIGURED_NETWORK_REMOVAL_ERROR = dpcMigrationAttempt$State12;
        DpcMigrationAttempt$State dpcMigrationAttempt$State13 = new DpcMigrationAttempt$State("MIGRATION_FEATURE_NOT_ENABLED", 12);
        MIGRATION_FEATURE_NOT_ENABLED = dpcMigrationAttempt$State13;
        f5278a = new DpcMigrationAttempt$State[]{dpcMigrationAttempt$State, dpcMigrationAttempt$State2, dpcMigrationAttempt$State3, dpcMigrationAttempt$State4, dpcMigrationAttempt$State5, dpcMigrationAttempt$State6, dpcMigrationAttempt$State7, dpcMigrationAttempt$State8, dpcMigrationAttempt$State9, dpcMigrationAttempt$State10, dpcMigrationAttempt$State11, dpcMigrationAttempt$State12, dpcMigrationAttempt$State13};
    }

    public static DpcMigrationAttempt$State valueOf(String str) {
        return (DpcMigrationAttempt$State) Enum.valueOf(DpcMigrationAttempt$State.class, str);
    }

    public static DpcMigrationAttempt$State[] values() {
        return (DpcMigrationAttempt$State[]) f5278a.clone();
    }
}
