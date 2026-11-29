package com.google.android.managementapi.oemsystemupdate.model;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
final class zzr extends Instruction {
    private final Instruction.InstructionType zza;
    private final Instruction.InstructionType zzb;

    public /* synthetic */ zzr(Instruction.InstructionType instructionType, Instruction.InstructionType instructionType2, zzq zzqVar) {
        this.zza = instructionType;
        this.zzb = instructionType2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Instruction) {
            Instruction instruction = (Instruction) obj;
            if (this.zza.equals(instruction.getDownloadInstruction()) && this.zzb.equals(instruction.getApplyInstruction())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.Instruction
    public Instruction.InstructionType getApplyInstruction() {
        return this.zzb;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.Instruction
    public Instruction.InstructionType getDownloadInstruction() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        return this.zzb.hashCode() ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.Instruction
    public final Instruction.Builder toBuilder() {
        return new zzp(this);
    }

    public final String toString() {
        return e.m("Instruction{downloadInstruction=", this.zza.toString(), ", applyInstruction=", this.zzb.toString(), "}");
    }
}
