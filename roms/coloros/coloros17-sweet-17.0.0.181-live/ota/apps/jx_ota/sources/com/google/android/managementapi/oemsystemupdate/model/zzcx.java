package com.google.android.managementapi.oemsystemupdate.model;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
final class zzcx extends SystemUpdate.SystemUpdateState.OverrideReason {
    private final SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType zza;
    private final Integer zzb;
    private final String zzc;

    public /* synthetic */ zzcx(SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType overrideReasonType, Integer num, String str, zzcw zzcwVar) {
        this.zza = overrideReasonType;
        this.zzb = num;
        this.zzc = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SystemUpdate.SystemUpdateState.OverrideReason) {
            SystemUpdate.SystemUpdateState.OverrideReason overrideReason = (SystemUpdate.SystemUpdateState.OverrideReason) obj;
            if (this.zza.equals(overrideReason.getReasonType()) && this.zzb.equals(overrideReason.getOemReasonCode()) && this.zzc.equals(overrideReason.getOemReasonDescription())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.OverrideReason
    public Integer getOemReasonCode() {
        return this.zzb;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.OverrideReason
    public String getOemReasonDescription() {
        return this.zzc;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.OverrideReason
    public SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType getReasonType() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        return this.zzc.hashCode() ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.OverrideReason
    public final SystemUpdate.SystemUpdateState.OverrideReason.Builder toBuilder() {
        return new zzcv(this);
    }

    public final String toString() {
        StringBuilder sbV = e.v("OverrideReason{reasonType=", this.zza.toString(), ", oemReasonCode=");
        sbV.append(this.zzb);
        sbV.append(", oemReasonDescription=");
        return e.p(sbV, this.zzc, "}");
    }
}
