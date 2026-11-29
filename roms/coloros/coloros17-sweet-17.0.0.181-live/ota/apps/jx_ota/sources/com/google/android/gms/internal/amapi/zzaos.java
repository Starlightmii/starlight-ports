package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
final class zzaos extends zzapa {
    private boolean zza;
    private int zzb;
    private float zzc;
    private float zzd;
    private double zze;
    private ImmutableList zzf;
    private byte zzg;

    @Override // com.google.android.gms.internal.amapi.zzapa
    public final zzapa zza(double d) {
        this.zze = 2.0d;
        this.zzg = (byte) (this.zzg | 16);
        return this;
    }

    public final zzapa zzb(boolean z10) {
        this.zza = true;
        this.zzg = (byte) (1 | this.zzg);
        return this;
    }

    @Override // com.google.android.gms.internal.amapi.zzapa
    public final zzapa zzc(float f3) {
        this.zzc = 0.25f;
        this.zzg = (byte) (this.zzg | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.amapi.zzapa
    public final zzapa zzd(int i9) {
        this.zzb = 3;
        this.zzg = (byte) (this.zzg | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.amapi.zzapa
    public final zzapa zze(float f3) {
        this.zzd = 1.0f;
        this.zzg = (byte) (this.zzg | 8);
        return this;
    }

    @Override // com.google.android.gms.internal.amapi.zzapa
    public final zzapa zzf(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null retryableStatusCodes");
        }
        this.zzf = immutableList;
        return this;
    }

    @Override // com.google.android.gms.internal.amapi.zzapa
    public final zzapb zzg() {
        ImmutableList immutableList;
        if (this.zzg == 31 && (immutableList = this.zzf) != null) {
            return new zzaou(this.zza, this.zzb, this.zzc, this.zzd, this.zze, immutableList, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.zzg & 1) == 0) {
            sb2.append(" enabled");
        }
        if ((this.zzg & 2) == 0) {
            sb2.append(" maxAttempts");
        }
        if ((this.zzg & 4) == 0) {
            sb2.append(" initialBackoffSeconds");
        }
        if ((this.zzg & 8) == 0) {
            sb2.append(" maxBackoffSeconds");
        }
        if ((this.zzg & 16) == 0) {
            sb2.append(" backoffMultiplier");
        }
        if (this.zzf == null) {
            sb2.append(" retryableStatusCodes");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
