package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.Instruction;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public final class zzace {
    public static SystemUpdate zza(zzadt zzadtVar) {
        SystemUpdate.ApiLevelChange apiLevelChange;
        SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType overrideReasonType;
        SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType;
        SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType;
        SystemUpdate.Builder builder = SystemUpdate.builder();
        builder.setName(zzadtVar.zzj());
        int iZzu = zzadtVar.zzu() - 2;
        if (iZzu != 1) {
            apiLevelChange = iZzu != 2 ? SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_UNSPECIFIED : SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_WITHOUT_API_LEVEL_CHANGE;
        } else {
            apiLevelChange = SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_WITH_API_LEVEL_CHANGE;
        }
        builder.setApiLevelChange(apiLevelChange);
        builder.setApiLevel(Integer.valueOf(zzadtVar.zza()));
        zzatq zzatqVarZzi = zzadtVar.zzi();
        builder.setReceivedTime(Instant.ofEpochSecond(zzatqVarZzi.zzd(), zzatqVarZzi.zzc()));
        builder.setSizeBytes(Long.valueOf(zzadtVar.zzb()));
        builder.setSecurityPatchLevel(zzadtVar.zzk());
        if (zzadtVar.zzs()) {
            zzacj zzacjVarZzc = zzadtVar.zzc();
            Instruction.Builder builder2 = Instruction.builder();
            builder2.setDownloadInstruction(zzb(zzacjVarZzc.zze()));
            builder2.setApplyInstruction(zzb(zzacjVarZzc.zzd()));
            builder.setInstruction(builder2.build());
        }
        if (zzadtVar.zzt()) {
            zzads zzadsVarZze = zzadtVar.zze();
            SystemUpdate.SystemUpdateState.Builder builder3 = SystemUpdate.SystemUpdateState.builder();
            int iZzk = zzadsVarZze.zzk();
            int i9 = iZzk - 1;
            if (iZzk == 0) {
                throw null;
            }
            if (i9 == 0) {
                zzadp zzadpVarZzc = zzadsVarZze.zzc();
                SystemUpdate.SystemUpdateState.OverrideReason.Builder builder4 = SystemUpdate.SystemUpdateState.OverrideReason.builder();
                int iZzi = zzadpVarZzc.zzi() - 2;
                if (iZzi == 1) {
                    overrideReasonType = SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType.EMERGENCY_FIX;
                } else if (iZzi != 2) {
                    overrideReasonType = iZzi != 3 ? SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType.OVERRIDE_REASON_TYPE_UNSPECIFIED : SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType.USER_INITIATED;
                } else {
                    overrideReasonType = SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType.OEM_OVERRIDE;
                }
                builder4.setReasonType(overrideReasonType);
                builder4.setOemReasonCode(Integer.valueOf(zzadpVarZzc.zza()));
                builder4.setOemReasonDescription(zzadpVarZzc.zze());
                builder3.setOverrideReason(builder4.build());
            } else if (i9 == 1) {
                zzadr zzadrVarZzd = zzadsVarZze.zzd();
                SystemUpdate.SystemUpdateState.PreventionReason.Builder builder5 = SystemUpdate.SystemUpdateState.PreventionReason.builder();
                int iZzi2 = zzadrVarZzd.zzi() - 2;
                if (iZzi2 == 1) {
                    preventionReasonType = SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.INSUFFICIENT_STORAGE;
                } else if (iZzi2 == 2) {
                    preventionReasonType = SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.INSUFFICIENT_BATTERY;
                } else if (iZzi2 != 3) {
                    preventionReasonType = iZzi2 != 4 ? SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.PREVENTION_REASON_TYPE_UNSPECIFIED : SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.OEM_PREVENTION;
                } else {
                    preventionReasonType = SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.NETWORK_DISCONNECTED;
                }
                builder5.setPreventionReasonType(preventionReasonType);
                builder5.setOemReasonCode(Integer.valueOf(zzadrVarZzd.zza()));
                builder5.setOemReasonDescription(zzadrVarZzd.zze());
                builder3.setPreventionReason(builder5.build());
            } else if (i9 != 2) {
                builder3.clearReason();
            } else {
                zzadm zzadmVarZza = zzadsVarZze.zza();
                SystemUpdate.SystemUpdateState.AbortReason.Builder builder6 = SystemUpdate.SystemUpdateState.AbortReason.builder();
                int iZzi3 = zzadmVarZza.zzi() - 2;
                if (iZzi3 != 1) {
                    abortReasonType = iZzi3 != 2 ? SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType.ABORT_REASON_TYPE_UNSPECIFIED : SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType.OEM_ABORT;
                } else {
                    abortReasonType = SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType.NEWER_UPDATE_AVAILABLE;
                }
                builder6.setAbortReasonType(abortReasonType);
                builder6.setOemReasonCode(Integer.valueOf(zzadmVarZza.zza()));
                builder6.setOemReasonDescription(zzadmVarZza.zze());
                builder3.setAbortReason(builder6.build());
            }
            builder.setSystemUpdateState(builder3.build());
        }
        return builder.build();
    }

    public static Instruction.InstructionType zzb(int i9) {
        int i10 = i9 - 2;
        if (i10 == 1) {
            return Instruction.InstructionType.DEFAULT;
        }
        if (i10 == 2) {
            return Instruction.InstructionType.FORCE;
        }
        if (i10 != 3) {
            return i10 != 4 ? Instruction.InstructionType.INSTRUCTION_TYPE_UNSPECIFIED : Instruction.InstructionType.BLOCK;
        }
        return Instruction.InstructionType.USER_PROMPT;
    }
}
