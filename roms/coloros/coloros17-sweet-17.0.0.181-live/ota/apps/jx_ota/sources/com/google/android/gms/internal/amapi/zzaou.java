package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
final class zzaou extends zzapb {
    private final boolean zza;
    private final int zzb;
    private final float zzc;
    private final float zzd;
    private final double zze;
    private final ImmutableList zzf;

    public /* synthetic */ zzaou(boolean z10, int i9, float f3, float f10, double d, ImmutableList immutableList, zzaot zzaotVar) {
        this.zza = z10;
        this.zzb = i9;
        this.zzc = f3;
        this.zzd = f10;
        this.zze = d;
        this.zzf = immutableList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzapb) {
            zzapb zzapbVar = (zzapb) obj;
            if (this.zza == zzapbVar.zzf() && this.zzb == zzapbVar.zzd() && Float.floatToIntBits(this.zzc) == Float.floatToIntBits(zzapbVar.zzb()) && Float.floatToIntBits(this.zzd) == Float.floatToIntBits(zzapbVar.zzc()) && Double.doubleToLongBits(this.zze) == Double.doubleToLongBits(zzapbVar.zza()) && this.zzf.equals(zzapbVar.zze())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iFloatToIntBits = (((((((true != this.zza ? 1237 : 1231) ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ Float.floatToIntBits(this.zzc)) * 1000003) ^ Float.floatToIntBits(this.zzd);
        double d = this.zze;
        return this.zzf.hashCode() ^ (((iFloatToIntBits * 1000003) ^ ((int) (Double.doubleToLongBits(d) ^ (Double.doubleToLongBits(d) >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "GrpcRetryConfig{enabled=" + this.zza + ", maxAttempts=" + this.zzb + ", initialBackoffSeconds=" + this.zzc + ", maxBackoffSeconds=" + this.zzd + ", backoffMultiplier=" + this.zze + ", retryableStatusCodes=" + this.zzf.toString() + "}";
    }

    @Override // com.google.android.gms.internal.amapi.zzapb
    public final double zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.amapi.zzapb
    public final float zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzapb
    public final float zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.amapi.zzapb
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzapb
    public final ImmutableList zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzapb
    public final boolean zzf() {
        return this.zza;
    }
}
