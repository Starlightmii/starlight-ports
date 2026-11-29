package com.google.android.managementapi.oemsystemupdate.model;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
final class zzcu extends SystemUpdate.SystemUpdateState.AbortReason {
    private final SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType zza;
    private final Integer zzb;
    private final String zzc;

    public /* synthetic */ zzcu(SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType, Integer num, String str, zzct zzctVar) {
        this.zza = abortReasonType;
        this.zzb = num;
        this.zzc = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SystemUpdate.SystemUpdateState.AbortReason) {
            SystemUpdate.SystemUpdateState.AbortReason abortReason = (SystemUpdate.SystemUpdateState.AbortReason) obj;
            if (this.zza.equals(abortReason.getAbortReasonType()) && this.zzb.equals(abortReason.getOemReasonCode()) && this.zzc.equals(abortReason.getOemReasonDescription())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.AbortReason
    public SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType getAbortReasonType() {
        return this.zza;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.AbortReason
    public Integer getOemReasonCode() {
        return this.zzb;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.AbortReason
    public String getOemReasonDescription() {
        return this.zzc;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        return this.zzc.hashCode() ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.AbortReason
    public final SystemUpdate.SystemUpdateState.AbortReason.Builder toBuilder() {
        return new zzcs(this);
    }

    public final String toString() {
        StringBuilder sbV = e.v("AbortReason{abortReasonType=", this.zza.toString(), ", oemReasonCode=");
        sbV.append(this.zzb);
        sbV.append(", oemReasonDescription=");
        return e.p(sbV, this.zzc, "}");
    }
}
