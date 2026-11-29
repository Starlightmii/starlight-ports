package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzp extends Instruction.Builder {
    private Instruction.InstructionType zza;
    private Instruction.InstructionType zzb;

    public zzp() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.Instruction.Builder
    public final Instruction build() {
        Instruction.InstructionType instructionType;
        Instruction.InstructionType instructionType2 = this.zza;
        if (instructionType2 != null && (instructionType = this.zzb) != null) {
            return new zzr(instructionType2, instructionType, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" downloadInstruction");
        }
        if (this.zzb == null) {
            sb2.append(" applyInstruction");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.Instruction.Builder
    public final Instruction.Builder setApplyInstruction(Instruction.InstructionType instructionType) {
        if (instructionType == null) {
            throw new NullPointerException("Null applyInstruction");
        }
        this.zzb = instructionType;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.Instruction.Builder
    public final Instruction.Builder setDownloadInstruction(Instruction.InstructionType instructionType) {
        if (instructionType == null) {
            throw new NullPointerException("Null downloadInstruction");
        }
        this.zza = instructionType;
        return this;
    }

    public zzp(Instruction instruction) {
        this.zza = instruction.getDownloadInstruction();
        this.zzb = instruction.getApplyInstruction();
    }
}
