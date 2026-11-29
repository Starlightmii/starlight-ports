package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class Instruction {

    public static abstract class Builder {
        public abstract Instruction build();

        public abstract Builder setApplyInstruction(InstructionType instructionType);

        public abstract Builder setDownloadInstruction(InstructionType instructionType);
    }

    public enum InstructionType {
        INSTRUCTION_TYPE_UNSPECIFIED,
        DEFAULT,
        FORCE,
        USER_PROMPT,
        BLOCK
    }

    public static Builder builder() {
        zzp zzpVar = new zzp();
        InstructionType instructionType = InstructionType.INSTRUCTION_TYPE_UNSPECIFIED;
        zzpVar.setDownloadInstruction(instructionType);
        zzpVar.setApplyInstruction(instructionType);
        return zzpVar;
    }

    public static Instruction getDefaultInstance() {
        return builder().build();
    }

    public abstract InstructionType getApplyInstruction();

    public abstract InstructionType getDownloadInstruction();

    public abstract Builder toBuilder();
}
