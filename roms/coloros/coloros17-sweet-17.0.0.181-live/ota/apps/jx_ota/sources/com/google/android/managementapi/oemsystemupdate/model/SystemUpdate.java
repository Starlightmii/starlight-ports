package com.google.android.managementapi.oemsystemupdate.model;

import java.time.Instant;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class SystemUpdate {

    public enum ApiLevelChange {
        API_LEVEL_CHANGE_UNSPECIFIED,
        API_LEVEL_CHANGE_WITH_API_LEVEL_CHANGE,
        API_LEVEL_CHANGE_WITHOUT_API_LEVEL_CHANGE
    }

    public static abstract class Builder {
        public abstract SystemUpdate build();

        public Builder clearInstruction() {
            zza(null);
            return this;
        }

        public Builder clearSystemUpdateState() {
            zzb(null);
            return this;
        }

        public abstract Builder setApiLevel(Integer num);

        public abstract Builder setApiLevelChange(ApiLevelChange apiLevelChange);

        public Builder setInstruction(Instruction instruction) {
            zza(instruction);
            return this;
        }

        public abstract Builder setName(String str);

        public abstract Builder setReceivedTime(Instant instant);

        public abstract Builder setSecurityPatchLevel(String str);

        public abstract Builder setSizeBytes(Long l4);

        public Builder setSystemUpdateState(SystemUpdateState systemUpdateState) {
            zzb(systemUpdateState);
            return this;
        }

        public abstract Builder zza(Instruction instruction);

        public abstract Builder zzb(SystemUpdateState systemUpdateState);
    }

    public static abstract class SystemUpdateState {

        public static abstract class AbortReason {

            public enum AbortReasonType {
                ABORT_REASON_TYPE_UNSPECIFIED,
                NEWER_UPDATE_AVAILABLE,
                OEM_ABORT
            }

            public static abstract class Builder {
                public abstract AbortReason build();

                public abstract Builder setAbortReasonType(AbortReasonType abortReasonType);

                public abstract Builder setOemReasonCode(Integer num);

                public abstract Builder setOemReasonDescription(String str);
            }

            public static Builder builder() {
                zzcs zzcsVar = new zzcs();
                zzcsVar.setAbortReasonType(AbortReasonType.ABORT_REASON_TYPE_UNSPECIFIED);
                zzcsVar.setOemReasonCode(0);
                zzcsVar.setOemReasonDescription("");
                return zzcsVar;
            }

            public static AbortReason getDefaultInstance() {
                return builder().build();
            }

            public abstract AbortReasonType getAbortReasonType();

            public abstract Integer getOemReasonCode();

            public abstract String getOemReasonDescription();

            public abstract Builder toBuilder();
        }

        public static abstract class Builder {
            public abstract SystemUpdateState build();

            public Builder clearReason() {
                zza(ReasonCase.ofNone());
                return this;
            }

            public Builder setAbortReason(AbortReason.Builder builder) {
                zza(ReasonCase.ofAbortReason(builder));
                return this;
            }

            public Builder setOverrideReason(OverrideReason.Builder builder) {
                zza(ReasonCase.ofOverrideReason(builder));
                return this;
            }

            public Builder setPreventionReason(PreventionReason.Builder builder) {
                zza(ReasonCase.ofPreventionReason(builder));
                return this;
            }

            public abstract Builder zza(ReasonCase reasonCase);

            public Builder setAbortReason(AbortReason abortReason) {
                zza(ReasonCase.ofAbortReason(abortReason));
                return this;
            }

            public Builder setOverrideReason(OverrideReason overrideReason) {
                zza(ReasonCase.ofOverrideReason(overrideReason));
                return this;
            }

            public Builder setPreventionReason(PreventionReason preventionReason) {
                zza(ReasonCase.ofPreventionReason(preventionReason));
                return this;
            }
        }

        public static abstract class OverrideReason {

            public static abstract class Builder {
                public abstract OverrideReason build();

                public abstract Builder setOemReasonCode(Integer num);

                public abstract Builder setOemReasonDescription(String str);

                public abstract Builder setReasonType(OverrideReasonType overrideReasonType);
            }

            public enum OverrideReasonType {
                OVERRIDE_REASON_TYPE_UNSPECIFIED,
                EMERGENCY_FIX,
                OEM_OVERRIDE,
                USER_INITIATED
            }

            public static Builder builder() {
                zzcv zzcvVar = new zzcv();
                zzcvVar.setReasonType(OverrideReasonType.OVERRIDE_REASON_TYPE_UNSPECIFIED);
                zzcvVar.setOemReasonCode(0);
                zzcvVar.setOemReasonDescription("");
                return zzcvVar;
            }

            public static OverrideReason getDefaultInstance() {
                return builder().build();
            }

            public abstract Integer getOemReasonCode();

            public abstract String getOemReasonDescription();

            public abstract OverrideReasonType getReasonType();

            public abstract Builder toBuilder();
        }

        public static abstract class PreventionReason {

            public static abstract class Builder {
                public abstract PreventionReason build();

                public abstract Builder setOemReasonCode(Integer num);

                public abstract Builder setOemReasonDescription(String str);

                public abstract Builder setPreventionReasonType(PreventionReasonType preventionReasonType);
            }

            public enum PreventionReasonType {
                PREVENTION_REASON_TYPE_UNSPECIFIED,
                INSUFFICIENT_STORAGE,
                INSUFFICIENT_BATTERY,
                NETWORK_DISCONNECTED,
                OEM_PREVENTION
            }

            public static Builder builder() {
                zzcy zzcyVar = new zzcy();
                zzcyVar.setPreventionReasonType(PreventionReasonType.PREVENTION_REASON_TYPE_UNSPECIFIED);
                zzcyVar.setOemReasonCode(0);
                zzcyVar.setOemReasonDescription("");
                return zzcyVar;
            }

            public static PreventionReason getDefaultInstance() {
                return builder().build();
            }

            public abstract Integer getOemReasonCode();

            public abstract String getOemReasonDescription();

            public abstract PreventionReasonType getPreventionReasonType();

            public abstract Builder toBuilder();
        }

        public static abstract class ReasonCase {

            public enum Kind {
                NONE,
                OVERRIDE_REASON,
                PREVENTION_REASON,
                ABORT_REASON
            }

            public static ReasonCase ofAbortReason(AbortReason.Builder builder) {
                return ofAbortReason(builder.build());
            }

            public static ReasonCase ofNone() {
                return zzb.zza;
            }

            public static ReasonCase ofOverrideReason(OverrideReason.Builder builder) {
                return ofOverrideReason(builder.build());
            }

            public static ReasonCase ofPreventionReason(PreventionReason.Builder builder) {
                return ofPreventionReason(builder.build());
            }

            public abstract AbortReason abortReason();

            public abstract Kind getKind();

            public abstract OverrideReason overrideReason();

            public abstract PreventionReason preventionReason();

            public static ReasonCase ofAbortReason(AbortReason abortReason) {
                Objects.requireNonNull(abortReason);
                return new zza(abortReason);
            }

            public static ReasonCase ofOverrideReason(OverrideReason overrideReason) {
                Objects.requireNonNull(overrideReason);
                return new zzc(overrideReason);
            }

            public static ReasonCase ofPreventionReason(PreventionReason preventionReason) {
                Objects.requireNonNull(preventionReason);
                return new zzd(preventionReason);
            }
        }

        public enum Stage {
            STAGE_UNSPECIFIED,
            AVAILABLE,
            DOWNLOADING,
            DOWNLOADED,
            APPLIED,
            ABORTED,
            DOWNLOAD_PREVENTED,
            APPLY_PREVENTED
        }

        public static Builder builder() {
            zzcp zzcpVar = new zzcp();
            zzcpVar.zza(ReasonCase.ofNone());
            return zzcpVar;
        }

        public static SystemUpdateState getDefaultInstance() {
            return builder().build();
        }

        public abstract ReasonCase getReason();

        public abstract Builder toBuilder();
    }

    public static Builder builder() {
        zzcm zzcmVar = new zzcm();
        zzcmVar.setName("");
        zzcmVar.setApiLevelChange(ApiLevelChange.API_LEVEL_CHANGE_UNSPECIFIED);
        zzcmVar.setApiLevel(0);
        zzcmVar.setReceivedTime(Instant.EPOCH);
        zzcmVar.setSizeBytes(0L);
        zzcmVar.setSecurityPatchLevel("");
        return zzcmVar;
    }

    public static SystemUpdate getDefaultInstance() {
        return builder().build();
    }

    public abstract Integer getApiLevel();

    public abstract ApiLevelChange getApiLevelChange();

    public Instruction getInstruction() {
        Instruction instructionZza = zza();
        return instructionZza == null ? Instruction.getDefaultInstance() : instructionZza;
    }

    public abstract String getName();

    public abstract Instant getReceivedTime();

    public abstract String getSecurityPatchLevel();

    public abstract Long getSizeBytes();

    public SystemUpdateState getSystemUpdateState() {
        SystemUpdateState systemUpdateStateZzb = zzb();
        return systemUpdateStateZzb == null ? SystemUpdateState.getDefaultInstance() : systemUpdateStateZzb;
    }

    public boolean hasInstruction() {
        return zza() != null;
    }

    public boolean hasSystemUpdateState() {
        return zzb() != null;
    }

    public abstract Builder toBuilder();

    public abstract Instruction zza();

    public abstract SystemUpdateState zzb();
}
