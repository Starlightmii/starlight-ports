package com.google.android.gms.internal.amapi;

import java.net.SocketAddress;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzbma {
    private List zza;
    private int zzb;
    private int zzc;

    public zzbma(List list) {
        this.zza = list;
    }

    public final zzavg zza() {
        return ((zzaxd) this.zza.get(this.zzb)).zza();
    }

    public final SocketAddress zzb() {
        return (SocketAddress) ((zzaxd) this.zza.get(this.zzb)).zzb().get(this.zzc);
    }

    public final void zzc() {
        zzaxd zzaxdVar = (zzaxd) this.zza.get(this.zzb);
        int i9 = this.zzc + 1;
        this.zzc = i9;
        if (i9 >= zzaxdVar.zzb().size()) {
            this.zzb++;
            this.zzc = 0;
        }
    }

    public final void zzd() {
        this.zzb = 0;
        this.zzc = 0;
    }

    public final void zze(List list) {
        this.zza = list;
        zzd();
    }

    public final boolean zzf() {
        return this.zzb == 0 && this.zzc == 0;
    }

    public final boolean zzg() {
        return this.zzb < this.zza.size();
    }

    public final boolean zzh(SocketAddress socketAddress) {
        for (int i9 = 0; i9 < this.zza.size(); i9++) {
            int iIndexOf = ((zzaxd) this.zza.get(i9)).zzb().indexOf(socketAddress);
            if (iIndexOf != -1) {
                this.zzb = i9;
                this.zzc = iIndexOf;
                return true;
            }
        }
        return false;
    }
}
