package com.google.android.managementapi.oemsystemupdate.model;

import androidx.view.e;
import dc.a;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
final class zzco extends SystemUpdate {
    private final String zza;
    private final SystemUpdate.ApiLevelChange zzb;
    private final Integer zzc;
    private final Instant zzd;
    private final Long zze;
    private final String zzf;
    private final Instruction zzg;
    private final SystemUpdate.SystemUpdateState zzh;

    public /* synthetic */ zzco(String str, SystemUpdate.ApiLevelChange apiLevelChange, Integer num, Instant instant, Long l4, String str2, Instruction instruction, SystemUpdate.SystemUpdateState systemUpdateState, zzcn zzcnVar) {
        this.zza = str;
        this.zzb = apiLevelChange;
        this.zzc = num;
        this.zzd = instant;
        this.zze = l4;
        this.zzf = str2;
        this.zzg = instruction;
        this.zzh = systemUpdateState;
    }

    public final boolean equals(Object obj) {
        Instruction instruction;
        SystemUpdate.SystemUpdateState systemUpdateState;
        if (obj == this) {
            return true;
        }
        if (obj instanceof SystemUpdate) {
            SystemUpdate systemUpdate = (SystemUpdate) obj;
            if (this.zza.equals(systemUpdate.getName()) && this.zzb.equals(systemUpdate.getApiLevelChange()) && this.zzc.equals(systemUpdate.getApiLevel()) && this.zzd.equals(systemUpdate.getReceivedTime()) && this.zze.equals(systemUpdate.getSizeBytes()) && this.zzf.equals(systemUpdate.getSecurityPatchLevel()) && ((instruction = this.zzg) != null ? instruction.equals(systemUpdate.zza()) : systemUpdate.zza() == null) && ((systemUpdateState = this.zzh) != null ? systemUpdateState.equals(systemUpdate.zzb()) : systemUpdate.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate
    public Integer getApiLevel() {
        return this.zzc;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate
    public SystemUpdate.ApiLevelChange getApiLevelChange() {
        return this.zzb;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate
    public String getName() {
        return this.zza;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate
    public Instant getReceivedTime() {
        return this.zzd;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate
    public String getSecurityPatchLevel() {
        return this.zzf;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate
    public Long getSizeBytes() {
        return this.zze;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode()) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ this.zzf.hashCode();
        Instruction instruction = this.zzg;
        int iHashCode2 = ((iHashCode * 1000003) ^ (instruction == null ? 0 : instruction.hashCode())) * 1000003;
        SystemUpdate.SystemUpdateState systemUpdateState = this.zzh;
        return iHashCode2 ^ (systemUpdateState != null ? systemUpdateState.hashCode() : 0);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate
    public final SystemUpdate.Builder toBuilder() {
        return new zzcm(this);
    }

    public final String toString() {
        SystemUpdate.SystemUpdateState systemUpdateState = this.zzh;
        Instruction instruction = this.zzg;
        Instant instant = this.zzd;
        String string = this.zzb.toString();
        String string2 = instant.toString();
        String strValueOf = String.valueOf(instruction);
        String strValueOf2 = String.valueOf(systemUpdateState);
        StringBuilder sb2 = new StringBuilder("SystemUpdate{name=");
        a.s(sb2, this.zza, ", apiLevelChange=", string, ", apiLevel=");
        sb2.append(this.zzc);
        sb2.append(", receivedTime=");
        sb2.append(string2);
        sb2.append(", sizeBytes=");
        sb2.append(this.zze);
        sb2.append(", securityPatchLevel=");
        a.s(sb2, this.zzf, ", internalInstruction=", strValueOf, ", internalSystemUpdateState=");
        return e.p(sb2, strValueOf2, "}");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate
    public final Instruction zza() {
        return this.zzg;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate
    public final SystemUpdate.SystemUpdateState zzb() {
        return this.zzh;
    }
}
