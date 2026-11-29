package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbfc {
    private long zza;
    private long zzb;
    private volatile boolean zzc;

    public zzbfc(int i9) {
    }

    public final synchronized boolean zza(long j2) {
        long j3 = this.zzb;
        if (j3 - j2 >= 0) {
            j2 = j3;
        }
        this.zzb = j2;
        if (this.zza - j2 >= 131072 || !this.zzc) {
            return false;
        }
        this.zzc = false;
        return true;
    }

    public final boolean zzb() {
        return this.zzc;
    }

    public final synchronized boolean zzc(long j2) {
        long j3 = this.zza + j2;
        this.zza = j3;
        if (j3 - this.zzb < 131072 || this.zzc) {
            return false;
        }
        this.zzc = true;
        return true;
    }
}
