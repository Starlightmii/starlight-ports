package com.google.android.managementapi.oemsystemupdate.model;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
final class zzda extends SystemUpdate.SystemUpdateState.PreventionReason {
    private final SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType zza;
    private final Integer zzb;
    private final String zzc;

    public /* synthetic */ zzda(SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType, Integer num, String str, zzcz zzczVar) {
        this.zza = preventionReasonType;
        this.zzb = num;
        this.zzc = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SystemUpdate.SystemUpdateState.PreventionReason) {
            SystemUpdate.SystemUpdateState.PreventionReason preventionReason = (SystemUpdate.SystemUpdateState.PreventionReason) obj;
            if (this.zza.equals(preventionReason.getPreventionReasonType()) && this.zzb.equals(preventionReason.getOemReasonCode()) && this.zzc.equals(preventionReason.getOemReasonDescription())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.PreventionReason
    public Integer getOemReasonCode() {
        return this.zzb;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.PreventionReason
    public String getOemReasonDescription() {
        return this.zzc;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.PreventionReason
    public SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType getPreventionReasonType() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        return this.zzc.hashCode() ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.PreventionReason
    public final SystemUpdate.SystemUpdateState.PreventionReason.Builder toBuilder() {
        return new zzcy(this);
    }

    public final String toString() {
        StringBuilder sbV = e.v("PreventionReason{preventionReasonType=", this.zza.toString(), ", oemReasonCode=");
        sbV.append(this.zzb);
        sbV.append(", oemReasonDescription=");
        return e.p(sbV, this.zzc, "}");
    }
}
