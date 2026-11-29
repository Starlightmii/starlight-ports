package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.InputStream;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbgw implements zzbhy {
    private final zzbfd zza;
    private final zzbgd zzb;

    @Nullable
    private InputStream zzc;

    @Nullable
    private zzawz zzd;

    public zzbgw(zzbfd zzbfdVar, zzbgd zzbgdVar, zzavg zzavgVar) {
        this.zza = zzbfdVar;
        this.zzb = zzbgdVar;
    }

    public final String toString() {
        return e.m("SingleMessageClientStream[", this.zza.toString(), "/", this.zzb.toString(), "]");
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
                try {
                    zzawz zzawzVar = this.zzd;
                    if (zzawzVar != null) {
                        zzbgdVar.zzc(zzawzVar);
                    }
                    zzbgdVar.zzh();
                    InputStream inputStream = this.zzc;
                    if (inputStream != null) {
                        zzbgdVar.zzg(inputStream);
                    }
                    zzbgdVar.zzi();
                    zzbgdVar.zzj();
                } catch (Throwable th) {
                    throw th;
                }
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
        this.zzd = zzawzVar;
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
        if (this.zzb.zzl()) {
            zzbiaVar.zzg();
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzm(InputStream inputStream) {
        if (this.zzc == null) {
            this.zzc = inputStream;
            return;
        }
        zzbfd zzbfdVar = this.zza;
        synchronized (zzbfdVar) {
            zzbfdVar.zzh(zzbcf.zzi.zzh("too many messages"));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final boolean zzn() {
        return this.zzb.zzl();
    }
}
