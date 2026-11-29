package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.Instruction;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdateView;
import com.google.android.managementapi.oemsystemupdate.model.UpdateControlState;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public final class zzacd {
    public static zzadm zza(SystemUpdate.SystemUpdateState.AbortReason abortReason) {
        int i9;
        zzadl zzadlVarZzb = zzadm.zzb();
        SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType = abortReason.getAbortReasonType();
        UpdateControlState.ControlState controlState = UpdateControlState.ControlState.CONTROL_STATE_UNSPECIFIED;
        SystemUpdateView systemUpdateView = SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
        Instruction.InstructionType instructionType = Instruction.InstructionType.INSTRUCTION_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.Stage stage = SystemUpdate.SystemUpdateState.Stage.STAGE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType2 = SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType.ABORT_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType = SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.PREVENTION_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType overrideReasonType = SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType.OVERRIDE_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.ReasonCase.Kind kind = SystemUpdate.SystemUpdateState.ReasonCase.Kind.NONE;
        SystemUpdate.ApiLevelChange apiLevelChange = SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_UNSPECIFIED;
        int iOrdinal = abortReasonType.ordinal();
        if (iOrdinal != 1) {
            i9 = 2;
            if (iOrdinal == 2) {
                i9 = 4;
            }
        } else {
            i9 = 3;
        }
        zzadlVarZzb.zzc(i9);
        zzadlVarZzb.zza(abortReason.getOemReasonCode().intValue());
        zzadlVarZzb.zzb(abortReason.getOemReasonDescription());
        return (zzadm) zzadlVarZzb.zzA();
    }

    public static zzadp zzb(SystemUpdate.SystemUpdateState.OverrideReason overrideReason) {
        zzado zzadoVarZzb = zzadp.zzb();
        SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType reasonType = overrideReason.getReasonType();
        UpdateControlState.ControlState controlState = UpdateControlState.ControlState.CONTROL_STATE_UNSPECIFIED;
        SystemUpdateView systemUpdateView = SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
        Instruction.InstructionType instructionType = Instruction.InstructionType.INSTRUCTION_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.Stage stage = SystemUpdate.SystemUpdateState.Stage.STAGE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType = SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType.ABORT_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType = SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.PREVENTION_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType overrideReasonType = SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType.OVERRIDE_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.ReasonCase.Kind kind = SystemUpdate.SystemUpdateState.ReasonCase.Kind.NONE;
        SystemUpdate.ApiLevelChange apiLevelChange = SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_UNSPECIFIED;
        int iOrdinal = reasonType.ordinal();
        int i9 = 3;
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                i9 = iOrdinal != 3 ? 2 : 5;
            } else {
                i9 = 4;
            }
        }
        zzadoVarZzb.zzc(i9);
        zzadoVarZzb.zza(overrideReason.getOemReasonCode().intValue());
        zzadoVarZzb.zzb(overrideReason.getOemReasonDescription());
        return (zzadp) zzadoVarZzb.zzA();
    }

    public static zzadr zzc(SystemUpdate.SystemUpdateState.PreventionReason preventionReason) {
        zzadq zzadqVarZzb = zzadr.zzb();
        SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType = preventionReason.getPreventionReasonType();
        UpdateControlState.ControlState controlState = UpdateControlState.ControlState.CONTROL_STATE_UNSPECIFIED;
        SystemUpdateView systemUpdateView = SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
        Instruction.InstructionType instructionType = Instruction.InstructionType.INSTRUCTION_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.Stage stage = SystemUpdate.SystemUpdateState.Stage.STAGE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType = SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType.ABORT_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType2 = SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.PREVENTION_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType overrideReasonType = SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType.OVERRIDE_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.ReasonCase.Kind kind = SystemUpdate.SystemUpdateState.ReasonCase.Kind.NONE;
        SystemUpdate.ApiLevelChange apiLevelChange = SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_UNSPECIFIED;
        int iOrdinal = preventionReasonType.ordinal();
        int i9 = 3;
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                i9 = 4;
            } else if (iOrdinal != 3) {
                i9 = iOrdinal != 4 ? 2 : 6;
            } else {
                i9 = 5;
            }
        }
        zzadqVarZzb.zzc(i9);
        zzadqVarZzb.zza(preventionReason.getOemReasonCode().intValue());
        zzadqVarZzb.zzb(preventionReason.getOemReasonDescription());
        return (zzadr) zzadqVarZzb.zzA();
    }

    public static zzadt zzd(SystemUpdate systemUpdate) {
        int i9;
        zzadk zzadkVarZzd = zzadt.zzd();
        zzadkVarZzd.zzc(systemUpdate.getName());
        SystemUpdate.ApiLevelChange apiLevelChange = systemUpdate.getApiLevelChange();
        UpdateControlState.ControlState controlState = UpdateControlState.ControlState.CONTROL_STATE_UNSPECIFIED;
        SystemUpdateView systemUpdateView = SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
        Instruction.InstructionType instructionType = Instruction.InstructionType.INSTRUCTION_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.Stage stage = SystemUpdate.SystemUpdateState.Stage.STAGE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType = SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType.ABORT_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType = SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.PREVENTION_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType overrideReasonType = SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType.OVERRIDE_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.ReasonCase.Kind kind = SystemUpdate.SystemUpdateState.ReasonCase.Kind.NONE;
        SystemUpdate.ApiLevelChange apiLevelChange2 = SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_UNSPECIFIED;
        int iOrdinal = apiLevelChange.ordinal();
        if (iOrdinal != 1) {
            i9 = iOrdinal != 2 ? 2 : 4;
        } else {
            i9 = 3;
        }
        zzadkVarZzd.zzh(i9);
        zzadkVarZzd.zza(systemUpdate.getApiLevel().intValue());
        Instant receivedTime = systemUpdate.getReceivedTime();
        zzato zzatoVarZze = zzatq.zze();
        zzatoVarZze.zzb(receivedTime.getEpochSecond());
        zzatoVarZze.zza(receivedTime.getNano());
        zzadkVarZzd.zzd((zzatq) zzatoVarZze.zzA());
        zzadkVarZzd.zzf(systemUpdate.getSizeBytes().longValue());
        zzadkVarZzd.zze(systemUpdate.getSecurityPatchLevel());
        if (systemUpdate.hasInstruction()) {
            Instruction instruction = systemUpdate.getInstruction();
            zzach zzachVarZza = zzacj.zza();
            zzachVarZza.zzb(zzf(instruction.getDownloadInstruction()));
            zzachVarZza.zza(zzf(instruction.getApplyInstruction()));
            zzadkVarZzd.zzb((zzacj) zzachVarZza.zzA());
        }
        if (systemUpdate.hasSystemUpdateState()) {
            SystemUpdate.SystemUpdateState systemUpdateState = systemUpdate.getSystemUpdateState();
            zzadn zzadnVarZzb = zzads.zzb();
            SystemUpdate.SystemUpdateState.ReasonCase reason = systemUpdateState.getReason();
            int iOrdinal2 = reason.getKind().ordinal();
            if (iOrdinal2 == 1) {
                zzadnVarZzb.zzb(zzb(reason.overrideReason()));
            } else if (iOrdinal2 == 2) {
                zzadnVarZzb.zzc(zzc(reason.preventionReason()));
            } else if (iOrdinal2 == 3) {
                zzadnVarZzb.zza(zza(reason.abortReason()));
            }
            zzadkVarZzd.zzg((zzads) zzadnVarZzb.zzA());
        }
        return (zzadt) zzadkVarZzd.zzA();
    }

    public static zzadw zze(UpdateControlState updateControlState) {
        zzadv zzadvVarZza = zzadw.zza();
        UpdateControlState.ControlState controlState = updateControlState.getControlState();
        UpdateControlState.ControlState controlState2 = UpdateControlState.ControlState.CONTROL_STATE_UNSPECIFIED;
        SystemUpdateView systemUpdateView = SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
        Instruction.InstructionType instructionType = Instruction.InstructionType.INSTRUCTION_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.Stage stage = SystemUpdate.SystemUpdateState.Stage.STAGE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType = SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType.ABORT_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType = SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.PREVENTION_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType overrideReasonType = SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType.OVERRIDE_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.ReasonCase.Kind kind = SystemUpdate.SystemUpdateState.ReasonCase.Kind.NONE;
        SystemUpdate.ApiLevelChange apiLevelChange = SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_UNSPECIFIED;
        int iOrdinal = controlState.ordinal();
        int i9 = 3;
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                i9 = iOrdinal != 3 ? 2 : 5;
            } else {
                i9 = 4;
            }
        }
        zzadvVarZza.zza(i9);
        return (zzadw) zzadvVarZza.zzA();
    }

    public static int zzf(Instruction.InstructionType instructionType) {
        UpdateControlState.ControlState controlState = UpdateControlState.ControlState.CONTROL_STATE_UNSPECIFIED;
        SystemUpdateView systemUpdateView = SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED;
        Instruction.InstructionType instructionType2 = Instruction.InstructionType.INSTRUCTION_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.Stage stage = SystemUpdate.SystemUpdateState.Stage.STAGE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType = SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType.ABORT_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType = SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.PREVENTION_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType overrideReasonType = SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType.OVERRIDE_REASON_TYPE_UNSPECIFIED;
        SystemUpdate.SystemUpdateState.ReasonCase.Kind kind = SystemUpdate.SystemUpdateState.ReasonCase.Kind.NONE;
        SystemUpdate.ApiLevelChange apiLevelChange = SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_UNSPECIFIED;
        int iOrdinal = instructionType.ordinal();
        if (iOrdinal == 1) {
            return 3;
        }
        if (iOrdinal == 2) {
            return 4;
        }
        if (iOrdinal != 3) {
            return iOrdinal != 4 ? 2 : 6;
        }
        return 5;
    }
}
