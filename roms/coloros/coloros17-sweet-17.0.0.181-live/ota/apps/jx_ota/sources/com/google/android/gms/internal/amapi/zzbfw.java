package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.InputStream;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes.dex */
final class zzbfw implements zzbhy {
    private final zzbfd zza;
    private final zzbgd zzb;

    public zzbfw(zzbfd zzbfdVar, zzbgd zzbgdVar, zzavg zzavgVar) {
        this.zza = zzbfdVar;
        this.zzb = zzbgdVar;
    }

    public final String toString() {
        return e.m("MultiMessageClientStream[", this.zza.toString(), "/", this.zzb.toString(), "]");
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zza(zzbli zzbliVar) {
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzb(zzbcf zzbcfVar) {
        zzbfd zzbfdVar = this.zza;
        synchronized (zzbfdVar) {
            zzbfdVar.zzi(zzbcfVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzd() {
        try {
            zzbgd zzbgdVar = this.zzb;
            synchronized (zzbgdVar) {
                zzbgdVar.zzi();
                zzbgdVar.zzj();
            }
        } catch (zzbcg e3) {
            zzbfd zzbfdVar = this.zza;
            synchronized (zzbfdVar) {
                zzbfdVar.zzh(e3.zzb());
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzf(int i9) {
        zzbfd zzbfdVar = this.zza;
        synchronized (zzbfdVar) {
            zzbfdVar.zzo(i9);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzg(zzawe zzaweVar) {
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzh(@Nonnull zzawz zzawzVar) {
        zzbgd zzbgdVar = this.zzb;
        synchronized (zzbgdVar) {
            zzbgdVar.zzc(zzawzVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzi(zzaxc zzaxcVar) {
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzj(int i9) {
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzk(int i9) {
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzl(zzbia zzbiaVar) {
        zzbfd zzbfdVar = this.zza;
        synchronized (zzbfdVar) {
            zzbfdVar.zzl(this.zzb, zzbiaVar);
        }
        zzbgd zzbgdVar = this.zzb;
        if (zzbgdVar.zzl()) {
            zzbiaVar.zzg();
        }
        try {
            synchronized (zzbgdVar) {
                zzbgdVar.zzh();
                zzbgdVar.zzj();
            }
        } catch (zzbcg e3) {
            zzbfd zzbfdVar2 = this.zza;
            synchronized (zzbfdVar2) {
                zzbfdVar2.zzh(e3.zzb());
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzm(InputStream inputStream) {
        try {
            zzbgd zzbgdVar = this.zzb;
            synchronized (zzbgdVar) {
                zzbgdVar.zzg(inputStream);
                zzbgdVar.zzj();
            }
        } catch (zzbcg e3) {
            zzbfd zzbfdVar = this.zza;
            synchronized (zzbfdVar) {
                zzbfdVar.zzh(e3.zzb());
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final boolean zzn() {
        return this.zzb.zzl();
    }
}
