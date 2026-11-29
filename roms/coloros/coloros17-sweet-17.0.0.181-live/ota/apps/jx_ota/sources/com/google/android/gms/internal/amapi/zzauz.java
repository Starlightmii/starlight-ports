package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzauz implements zzarp {
    static final zzarp zza = new zzauz();

    private zzauz() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzava zzavaVar;
        if (i9 != 0) {
            switch (i9) {
                case 2:
                    zzavaVar = zzava.UPDATE_POLICY;
                    break;
                case 3:
                    zzavaVar = zzava.ISSUE_COMMAND;
                    break;
                case 4:
                    zzavaVar = zzava.PERIODIC_POLICY_UPDATE;
                    break;
                case 5:
                    zzavaVar = zzava.STATUS_REPORT;
                    break;
                case 6:
                    zzavaVar = zzava.HARMFUL_JOB;
                    break;
                case 7:
                    zzavaVar = zzava.WIPE_DEVICE;
                    break;
                case 8:
                    zzavaVar = zzava.DPC_MIGRATION;
                    break;
                case 9:
                    zzavaVar = zzava.OEM_CONFIG_POLICY;
                    break;
                case 10:
                    zzavaVar = zzava.OEM_CONFIG_COMMAND;
                    break;
                case 11:
                    zzavaVar = zzava.GET_DEVICE;
                    break;
                case 12:
                    zzavaVar = zzava.PREPARE_ENVIRONMENT;
                    break;
                case 13:
                    zzavaVar = zzava.OEM_CONFIG_FEEDBACK;
                    break;
                case 14:
                    zzavaVar = zzava.GET_ENVIRONMENT;
                    break;
                case 15:
                    zzavaVar = zzava.CACHED_POLICY_APPLICATION;
                    break;
                case 16:
                    zzavaVar = zzava.POLICY_UPDATE_SUW_FIRST_ATTEMPT;
                    break;
                case 17:
                    zzavaVar = zzava.POLICY_UPDATE_SUW_RETRIED_ATTEMPTS;
                    break;
                case 18:
                    zzavaVar = zzava.PLAY_MCM_TEMPLATE_UPDATE;
                    break;
                case 19:
                    zzavaVar = zzava.UPDATE_DEVICE;
                    break;
                case 20:
                    zzavaVar = zzava.MODIFY_POLICY_APPLICATIONS;
                    break;
                case 21:
                    zzavaVar = zzava.REMOVE_POLICY_APPLICATIONS;
                    break;
                case 22:
                    zzavaVar = zzava.REFRESH_POLICY;
                    break;
                case 23:
                    zzavaVar = zzava.START_ACCOUNT_SETUP;
                    break;
                case 24:
                    zzavaVar = zzava.LAUNCH_AUTHENTICATION_ACTIVITY;
                    break;
                case 25:
                    zzavaVar = zzava.REGISTER_DEVICE;
                    break;
                case 26:
                    zzavaVar = zzava.LIST_ACCOUNT_SETUP_ATTEMPTS;
                    break;
                case 27:
                    zzavaVar = zzava.CANCEL_ACCOUNT_SETUP_ATTEMPT;
                    break;
                case 28:
                    zzavaVar = zzava.POST_DPC_MIGRATION;
                    break;
                case 29:
                    zzavaVar = zzava.RECEIVED_KEYED_APP_STATES;
                    break;
                case 30:
                    zzavaVar = zzava.OEM_SYSTEM_UPDATE;
                    break;
                case 31:
                    zzavaVar = zzava.UPDATE_CONTROL_STATE;
                    break;
                default:
                    zzavaVar = null;
                    break;
            }
        } else {
            zzavaVar = zzava.UNSPECIFIED_FLOW_TRIGGER;
        }
        return zzavaVar != null;
    }
}
