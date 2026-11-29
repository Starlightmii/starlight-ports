package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzava implements zzaro {
    UNSPECIFIED_FLOW_TRIGGER(0),
    UPDATE_POLICY(2),
    ISSUE_COMMAND(3),
    PERIODIC_POLICY_UPDATE(4),
    STATUS_REPORT(5),
    HARMFUL_JOB(6),
    WIPE_DEVICE(7),
    DPC_MIGRATION(8),
    OEM_CONFIG_POLICY(9),
    OEM_CONFIG_COMMAND(10),
    GET_DEVICE(11),
    PREPARE_ENVIRONMENT(12),
    OEM_CONFIG_FEEDBACK(13),
    GET_ENVIRONMENT(14),
    CACHED_POLICY_APPLICATION(15),
    POLICY_UPDATE_SUW_FIRST_ATTEMPT(16),
    POLICY_UPDATE_SUW_RETRIED_ATTEMPTS(17),
    PLAY_MCM_TEMPLATE_UPDATE(18),
    UPDATE_DEVICE(19),
    MODIFY_POLICY_APPLICATIONS(20),
    REMOVE_POLICY_APPLICATIONS(21),
    REFRESH_POLICY(22),
    START_ACCOUNT_SETUP(23),
    LAUNCH_AUTHENTICATION_ACTIVITY(24),
    REGISTER_DEVICE(25),
    OEM_SYSTEM_UPDATE(30),
    UPDATE_CONTROL_STATE(31),
    LIST_ACCOUNT_SETUP_ATTEMPTS(26),
    CANCEL_ACCOUNT_SETUP_ATTEMPT(27),
    POST_DPC_MIGRATION(28),
    RECEIVED_KEYED_APP_STATES(29);

    private final int zzG;

    zzava(int i9) {
        this.zzG = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzG);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzG;
    }
}
